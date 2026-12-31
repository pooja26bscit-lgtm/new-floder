package com.markiva.service;

import com.markiva.data.CurriculumRepository;
import com.markiva.model.HeritageCategory;
import com.markiva.model.HeritageRegion;
import com.markiva.model.LearnerProgress;
import com.markiva.model.LearningClass;
import com.markiva.model.Lesson;
import com.markiva.model.QuizQuestion;
import com.markiva.model.SchoolSubject;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Core application service managing lesson discovery, bookmarks, completion, and quiz grading.
 */
public class LearningService {
    public static final int XP_PER_LESSON = 50;
    public static final int XP_PER_CORRECT_ANSWER = 25;

    private final CurriculumRepository repository;
    private final ProgressStorage storage;
    private final LearnerProgress progress;

    public LearningService(CurriculumRepository repository, ProgressStorage storage) {
        this.repository = repository;
        this.storage = storage;
        this.progress = storage.load();
    }

    public LearnerProgress getProgress() {
        return progress;
    }

    public List<Lesson> getAllLessons() {
        return repository.getLessons();
    }

    public Optional<Lesson> findLessonById(String lessonId) {
        return repository.getLessons().stream()
                .filter(l -> l.getId().equals(lessonId))
                .findFirst();
    }

    public List<Lesson> searchLessons(
            String query,
            HeritageRegion region,
            HeritageCategory category,
            boolean bookmarkedOnly) {
        return searchLessons(query, region, category, bookmarkedOnly, false);
    }

    public List<Lesson> searchLessons(
            String query,
            HeritageRegion region,
            HeritageCategory category,
            boolean bookmarkedOnly,
            boolean myClassOnly) {
        return searchLessons(query, region, category, SchoolSubject.ALL, bookmarkedOnly, myClassOnly);
    }

    public List<Lesson> searchLessons(
            String query,
            HeritageRegion region,
            HeritageCategory category,
            SchoolSubject schoolSubject,
            boolean bookmarkedOnly,
            boolean myClassOnly) {
        String normalized = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        HeritageRegion targetRegion = region == null ? HeritageRegion.ALL : region;
        HeritageCategory targetCategory = category == null ? HeritageCategory.ALL : category;
        SchoolSubject targetSubject = schoolSubject == null ? SchoolSubject.ALL : schoolSubject;
        LearningClass activeClass = progress.getLearningClass();

        return repository.getLessons().stream()
                .filter(lesson -> targetRegion == HeritageRegion.ALL || lesson.getRegion() == targetRegion)
                .filter(lesson -> targetCategory == HeritageCategory.ALL || lesson.getCategory() == targetCategory)
                .filter(lesson -> targetSubject == SchoolSubject.ALL || lesson.getSchoolSubject() == targetSubject)
                .filter(lesson -> !bookmarkedOnly || progress.isBookmarked(lesson.getId()))
                .filter(lesson -> !myClassOnly || lesson.getRecommendedClass() == activeClass)
                .filter(lesson -> matchesQuery(lesson, normalized))
                .sorted((a, b) -> Boolean.compare(b.getRecommendedClass() == activeClass, a.getRecommendedClass() == activeClass))
                .collect(Collectors.toList());
    }

    private boolean matchesQuery(Lesson lesson, String normalizedQuery) {
        if (normalizedQuery.isEmpty()) {
            return true;
        }
        return lesson.getTitle().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getSubtitle().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getOrigin().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getSummary().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getRegion().getDisplayName().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getCategory().getDisplayName().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getSchoolSubject().getDisplayName().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getSchoolTopicTitle().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getTextbookChapter().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getTextbookExplanation().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                || lesson.getKeyFacts().stream().anyMatch(f -> f.toLowerCase(Locale.ROOT).contains(normalizedQuery))
                || lesson.getSections().stream().anyMatch(s ->
                        s.getHeading().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                                || s.getBody().toLowerCase(Locale.ROOT).contains(normalizedQuery));
    }

    public List<QuizQuestion> getQuestionsForLesson(String lessonId) {
        if (lessonId == null || lessonId.isBlank()) {
            return repository.getQuizQuestions();
        }
        return repository.getQuizQuestions().stream()
                .filter(q -> q.getLessonId().equals(lessonId))
                .collect(Collectors.toList());
    }

    public List<QuizQuestion> getAllQuestions() {
        return repository.getQuizQuestions();
    }

    public boolean markLessonCompleted(String lessonId) {
        boolean newlyCompleted = progress.markCompleted(lessonId);
        if (newlyCompleted) {
            progress.addXp(XP_PER_LESSON);
        }
        storage.save(progress);
        return newlyCompleted;
    }

    public boolean toggleBookmark(String lessonId) {
        boolean bookmarked = progress.toggleBookmark(lessonId);
        storage.save(progress);
        return bookmarked;
    }

    public QuizResult submitQuiz(String lessonId, List<QuizQuestion> questions, List<Integer> selectedIndices) {
        if (questions.size() != selectedIndices.size()) {
            throw new IllegalArgumentException("Answer count must match question count.");
        }
        int correctCount = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (selectedIndices.get(i) == questions.get(i).getCorrectIndex()) {
                correctCount++;
            }
        }
        int total = questions.size();
        int percent = total == 0 ? 0 : (int) Math.round((correctCount * 100.0) / total);
        int earnedXp = correctCount * XP_PER_CORRECT_ANSWER;

        if (lessonId != null && !lessonId.isBlank()) {
            progress.recordQuizScore(lessonId, percent);
        }
        progress.addXp(earnedXp);
        storage.save(progress);

        return new QuizResult(correctCount, total, percent, earnedXp);
    }

    public void updateLearnerName(String name) {
        progress.setLearnerName(name);
        storage.save(progress);
    }

    public AuthService.ValidationResult login(String name, String email, String password, LearningClass learningClass) {
        AuthService.ValidationResult result = AuthService.validateLogin(name, email, password, learningClass);
        if (!result.isValid()) {
            return result;
        }
        progress.setLearnerName(name.trim());
        progress.setLearnerEmail(email.trim());
        progress.setLearningClass(learningClass);
        progress.setLoggedIn(true);
        storage.save(progress);
        return result;
    }

    public void logout() {
        progress.setLoggedIn(false);
        storage.save(progress);
    }

    public int getCompletionPercentage() {
        int total = repository.getLessons().size();
        if (total == 0) {
            return 0;
        }
        return (int) Math.round((progress.getCompletedLessonIds().size() * 100.0) / total);
    }

    public static class QuizResult {
        private final int correctCount;
        private final int totalQuestions;
        private final int scorePercent;
        private final int xpEarned;

        public QuizResult(int correctCount, int totalQuestions, int scorePercent, int xpEarned) {
            this.correctCount = correctCount;
            this.totalQuestions = totalQuestions;
            this.scorePercent = scorePercent;
            this.xpEarned = xpEarned;
        }

        public int getCorrectCount() {
            return correctCount;
        }

        public int getTotalQuestions() {
            return totalQuestions;
        }

        public int getScorePercent() {
            return scorePercent;
        }

        public int getXpEarned() {
            return xpEarned;
        }
    }
}
