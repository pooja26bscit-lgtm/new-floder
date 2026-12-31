package com.markiva;

import com.markiva.data.CurriculumRepository;
import com.markiva.model.HeritageCategory;
import com.markiva.model.HeritageRegion;
import com.markiva.model.LearnerProgress;
import com.markiva.model.LearningClass;
import com.markiva.model.Lesson;
import com.markiva.model.QuizQuestion;
import com.markiva.model.SchoolSubject;
import com.markiva.service.LearnerProcessor;
import com.markiva.service.LearningService;
import com.markiva.service.LearningService.QuizResult;
import com.markiva.service.ProgressStorage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Standalone verification suite for Markiva's curriculum, search, quiz, and persistence.
 */
public final class MarkivaTest {
    private MarkivaTest() {
    }

    public static void main(String[] args) throws Exception {
        Path tempDir = Files.createTempDirectory("markiva-test");
        Path storageFile = tempDir.resolve("progress.properties");

        CurriculumRepository repo = new CurriculumRepository();
        ProgressStorage storage = new ProgressStorage(storageFile);
        LearningService service = new LearningService(repo, storage);

        // 1. Curriculum integrity
        List<Lesson> lessons = service.getAllLessons();
        require(lessons.size() == 10, "Expected 10 Indian heritage lessons, found " + lessons.size());
        List<QuizQuestion> allQuestions = service.getAllQuestions();
        require(allQuestions.size() == 20, "Expected 20 quiz questions, found " + allQuestions.size());

        for (Lesson lesson : lessons) {
            require(!lesson.getSections().isEmpty(), "Lesson missing sections: " + lesson.getId());
            require(!lesson.getKeyFacts().isEmpty(), "Lesson missing key facts: " + lesson.getId());
            require(!lesson.getFlashcards().isEmpty(), "Lesson missing flashcards: " + lesson.getId());
            require(lesson.getTextbookChapter() != null && !lesson.getTextbookChapter().isBlank(),
                    "Lesson missing textbook chapter: " + lesson.getId());
            require(!lesson.getExamTakeaways().isEmpty(), "Lesson missing exam takeaways: " + lesson.getId());
            require(lesson.getSchoolSubject() != null && lesson.getSchoolSubject() != SchoolSubject.ALL,
                    "Lesson missing school subject: " + lesson.getId());
            List<QuizQuestion> lessonQuestions = service.getQuestionsForLesson(lesson.getId());
            require(lessonQuestions.size() == 2, "Expected 2 questions for " + lesson.getId());
        }

        List<Lesson> mathLessons = service.searchLessons("", HeritageRegion.ALL, HeritageCategory.ALL, SchoolSubject.MATH_GEOMETRY, false, false);
        require(mathLessons.size() == 1 && "india-zero-decimal".equals(mathLessons.get(0).getId()),
                "Expected 1 Math & Geometry lesson (Zero & Decimal System), found " + mathLessons.size());

        List<Lesson> textbookMatch = service.searchLessons("Aryabhata", HeritageRegion.ALL, HeritageCategory.ALL, SchoolSubject.ALL, false, false);
        require(textbookMatch.size() == 1 && "india-zero-decimal".equals(textbookMatch.get(0).getId()),
                "Textbook explanation search failed for 'Aryabhata'");

        // 2. Search & filter
        List<Lesson> westArch = service.searchLessons("", HeritageRegion.WEST_INDIA, HeritageCategory.ARCHITECTURE, false);
        require(westArch.size() == 1 && "indus-stepwells".equals(westArch.get(0).getId()),
                "West India + Architecture filter failed");

        List<Lesson> madhubaniQuery = service.searchLessons("turmeric", HeritageRegion.ALL, HeritageCategory.ALL, false);
        require(madhubaniQuery.size() >= 1,
                "Keyword search failed for 'turmeric'");

        // 3. Bookmarks & Completion XP
        boolean bookmarked = service.toggleBookmark("indus-stepwells");
        require(bookmarked, "Expected bookmark to be enabled");
        require(service.searchLessons("", HeritageRegion.ALL, HeritageCategory.ALL, true).size() == 1,
                "Bookmarked filter should return 1 lesson");

        boolean newlyCompleted = service.markLessonCompleted("indus-stepwells");
        require(newlyCompleted, "Expected lesson completion to succeed");
        require(service.getProgress().getTotalXp() == LearningService.XP_PER_LESSON,
                "Expected 50 XP after completing 1 lesson");
        require(!service.markLessonCompleted("indus-stepwells"),
                "Completing same lesson twice should not award duplicate XP");
        require(service.getProgress().getTotalXp() == LearningService.XP_PER_LESSON,
                "XP should remain 50 after duplicate completion");

        // 4. Quiz grading
        List<QuizQuestion> stepwellQuiz = service.getQuestionsForLesson("indus-stepwells");
        QuizResult result = service.submitQuiz(
                "indus-stepwells",
                stepwellQuiz,
                List.of(stepwellQuiz.get(0).getCorrectIndex(), 0)); // 1 right, 1 wrong (unless correctIndex is 0)
        int expectedCorrect = stepwellQuiz.get(1).getCorrectIndex() == 0 ? 2 : 1;
        require(result.getCorrectCount() == expectedCorrect, "Unexpected quiz correct count");
        require(result.getXpEarned() == expectedCorrect * LearningService.XP_PER_CORRECT_ANSWER,
                "Unexpected quiz XP");

        // 5. Mandatory Login & LearningClass validation
        require(!service.login("", "a@b.com", "secret123", LearningClass.HIGH).isValid(), "Blank name should fail login");
        require(!service.login("Aarav", "not-an-email", "secret123", LearningClass.HIGH).isValid(), "Invalid email should fail login");
        require(!service.login("Aarav", "aarav@example.com", "123", LearningClass.HIGH).isValid(), "Short password should fail login");
        require(!service.login("Aarav", "aarav@example.com", "secret123", null).isValid(), "Null class should fail login");
        require(service.login("Aarav", "aarav@example.com", "secret123", LearningClass.HIGH).isValid(), "Valid login should succeed");
        require(service.getProgress().isLoggedIn(), "Learner should be logged in");
        require("aarav@example.com".equals(service.getProgress().getLearnerEmail()), "Email should be saved");
        require(service.getProgress().getLearningClass() == LearningClass.HIGH, "Learning class should be saved");

        List<Lesson> highClassOnly = service.searchLessons("", HeritageRegion.ALL, HeritageCategory.ALL, false, true);
        require(highClassOnly.size() == 2, "Expected 2 tailored lessons for High School class, found " + highClassOnly.size());

        // 6. Persistence round-trip
        ProgressStorage reloadedStorage = new ProgressStorage(storageFile);
        LearnerProgress reloaded = reloadedStorage.load();
        require("Aarav".equals(reloaded.getLearnerName()), "Learner name did not persist");
        require("aarav@example.com".equals(reloaded.getLearnerEmail()), "Learner email did not persist");
        require(reloaded.getLearningClass() == LearningClass.HIGH, "Learning class did not persist");
        require(reloaded.isLoggedIn(), "Login state did not persist");
        require(reloaded.isCompleted("indus-stepwells"), "Completed lesson did not persist");
        require(reloaded.isBookmarked("indus-stepwells"), "Bookmarked lesson did not persist");
        require(reloaded.getTotalXp() == service.getProgress().getTotalXp(), "Total XP did not persist");

        LearnerProcessor.Summary summary = LearnerProcessor.summarize(service.getProgress(), lessons);
        require(summary.getOverallPercent() == 10, "Expected 10% mastery after 1 of 10 lessons");
        require("Heritage Explorer".equals(summary.getNextRank()), "Expected Heritage Explorer as next rank");
        require(summary.getNextRecommendedLesson() != null, "Expected next recommended lesson");

        // Offline check: verify all lessons are bundled locally with no external URLs
        for (Lesson lesson : lessons) {
            require(!lesson.getSummary().contains("http://") && !lesson.getSummary().contains("https://"),
                    "Lesson summary must not depend on external URLs: " + lesson.getId());
        }

        service.logout();
        require(!service.getProgress().isLoggedIn(), "Logout should clear loggedIn flag");

        System.out.println("ALL MARKIVA TESTS PASSED (" + lessons.size() + " lessons, "
                + allQuestions.size() + " questions, persistence verified).");
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
