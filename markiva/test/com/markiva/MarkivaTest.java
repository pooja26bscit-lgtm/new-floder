package com.markiva;

import com.markiva.data.CurriculumRepository;
import com.markiva.model.HeritageCategory;
import com.markiva.model.HeritageRegion;
import com.markiva.model.LearnerProgress;
import com.markiva.model.LearningClass;
import com.markiva.model.Lesson;
import com.markiva.model.QuizQuestion;
import com.markiva.model.SchoolSubject;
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
        require(lessons.size() == 8, "Expected 8 lessons, found " + lessons.size());
        List<QuizQuestion> allQuestions = service.getAllQuestions();
        require(allQuestions.size() == 16, "Expected 16 quiz questions, found " + allQuestions.size());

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
        require(mathLessons.size() == 2, "Expected 2 Math & Geometry lessons, found " + mathLessons.size());

        List<Lesson> textbookMatch = service.searchLessons("wallpaper symmetry", HeritageRegion.ALL, HeritageCategory.ALL, SchoolSubject.ALL, false, false);
        require(textbookMatch.size() == 1 && "alhambra-geometry".equals(textbookMatch.get(0).getId()),
                "Textbook explanation search failed for 'wallpaper symmetry'");

        // 2. Search & filter
        List<Lesson> asiaArch = service.searchLessons("", HeritageRegion.ASIA, HeritageCategory.ARCHITECTURE, false);
        require(asiaArch.size() == 1 && "indus-stepwells".equals(asiaArch.get(0).getId()),
                "Asia + Architecture filter failed");

        List<Lesson> kintsugiQuery = service.searchLessons("imperfection", HeritageRegion.ALL, HeritageCategory.ALL, false);
        require(kintsugiQuery.size() == 1 && "japanese-kintsugi".equals(kintsugiQuery.get(0).getId()),
                "Keyword search failed for 'imperfection'");
        // Wait: check if 'kintsugi' matches
        List<Lesson> kintsugiTitle = service.searchLessons("Kintsugi", HeritageRegion.ALL, HeritageCategory.ALL, false);
        require(kintsugiTitle.size() == 1, "Keyword search failed for 'Kintsugi'");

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
