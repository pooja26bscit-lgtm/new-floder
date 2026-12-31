package com.markiva.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Tracks a learner's progress, bookmarks, quiz scores, and XP in Markiva.
 */
public class LearnerProgress {
    private String learnerName;
    private String learnerEmail;
    private LearningClass learningClass;
    private boolean loggedIn;
    private final Set<String> completedLessonIds;
    private final Set<String> bookmarkedLessonIds;
    private final Map<String, Integer> bestQuizScoresPercent;
    private int totalXp;

    public LearnerProgress(String learnerName) {
        this.learnerName = learnerName;
        this.learnerEmail = "";
        this.learningClass = LearningClass.MIDDLE;
        this.loggedIn = false;
        this.completedLessonIds = new HashSet<>();
        this.bookmarkedLessonIds = new HashSet<>();
        this.bestQuizScoresPercent = new HashMap<>();
        this.totalXp = 0;
    }

    public String getLearnerName() {
        return learnerName;
    }

    public void setLearnerName(String learnerName) {
        if (learnerName != null && !learnerName.isBlank()) {
            this.learnerName = learnerName.trim();
        }
    }

    public String getLearnerEmail() {
        return learnerEmail;
    }

    public void setLearnerEmail(String learnerEmail) {
        this.learnerEmail = learnerEmail == null ? "" : learnerEmail.trim();
    }

    public LearningClass getLearningClass() {
        return learningClass;
    }

    public void setLearningClass(LearningClass learningClass) {
        if (learningClass != null) {
            this.learningClass = learningClass;
        }
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    public Set<String> getCompletedLessonIds() {
        return Collections.unmodifiableSet(completedLessonIds);
    }

    public Set<String> getBookmarkedLessonIds() {
        return Collections.unmodifiableSet(bookmarkedLessonIds);
    }

    public Map<String, Integer> getBestQuizScoresPercent() {
        return Collections.unmodifiableMap(bestQuizScoresPercent);
    }

    public int getTotalXp() {
        return totalXp;
    }

    public void setTotalXp(int totalXp) {
        this.totalXp = Math.max(0, totalXp);
    }

    public boolean isCompleted(String lessonId) {
        return completedLessonIds.contains(lessonId);
    }

    public boolean isBookmarked(String lessonId) {
        return bookmarkedLessonIds.contains(lessonId);
    }

    public boolean markCompleted(String lessonId) {
        return completedLessonIds.add(lessonId);
    }

    public boolean toggleBookmark(String lessonId) {
        if (bookmarkedLessonIds.contains(lessonId)) {
            bookmarkedLessonIds.remove(lessonId);
            return false;
        }
        bookmarkedLessonIds.add(lessonId);
        return true;
    }

    public void addBookmark(String lessonId) {
        bookmarkedLessonIds.add(lessonId);
    }

    public void recordQuizScore(String lessonId, int scorePercent) {
        int clamped = Math.max(0, Math.min(100, scorePercent));
        Integer prev = bestQuizScoresPercent.get(lessonId);
        if (prev == null || clamped > prev) {
            bestQuizScoresPercent.put(lessonId, clamped);
        }
    }

    public void addXp(int delta) {
        if (delta > 0) {
            this.totalXp += delta;
        }
    }

    public String getRankTitle() {
        if (totalXp >= 600) {
            return "Master Heritage Curator";
        }
        if (totalXp >= 350) {
            return "Cultural Archivist";
        }
        if (totalXp >= 150) {
            return "Heritage Explorer";
        }
        return "Apprentice Traveler";
    }
}
