package com.markiva.service;

import com.markiva.model.LearnerProgress;
import com.markiva.model.Lesson;
import com.markiva.model.SchoolSubject;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Processes learner activity into mastery percentages, rank targets, subject breakdowns,
 * and next recommended lessons.
 */
public final class LearnerProcessor {
    private LearnerProcessor() {
    }

    public static Summary summarize(LearnerProgress progress, List<Lesson> allLessons) {
        int total = allLessons.size();
        int completed = progress.getCompletedLessonIds().size();
        int overallPercent = total == 0 ? 0 : (int) Math.round((completed * 100.0) / total);

        int xp = progress.getTotalXp();
        String nextRank;
        int xpToNext;
        if (xp < 150) {
            nextRank = "Heritage Explorer";
            xpToNext = 150 - xp;
        } else if (xp < 350) {
            nextRank = "Cultural Archivist";
            xpToNext = 350 - xp;
        } else if (xp < 600) {
            nextRank = "Master Heritage Curator";
            xpToNext = 600 - xp;
        } else {
            nextRank = "Max Rank Reached";
            xpToNext = 0;
        }

        Map<SchoolSubject, Integer> completedBySubject = new EnumMap<>(SchoolSubject.class);
        Map<SchoolSubject, Integer> totalBySubject = new EnumMap<>(SchoolSubject.class);
        for (Lesson lesson : allLessons) {
            SchoolSubject s = lesson.getSchoolSubject();
            totalBySubject.merge(s, 1, Integer::sum);
            if (progress.isCompleted(lesson.getId())) {
                completedBySubject.merge(s, 1, Integer::sum);
            }
        }

        Optional<Lesson> nextRecommended = allLessons.stream()
                .filter(l -> !progress.isCompleted(l.getId()))
                .filter(l -> l.getRecommendedClass() == progress.getLearningClass())
                .findFirst()
                .or(() -> allLessons.stream().filter(l -> !progress.isCompleted(l.getId())).findFirst());

        return new Summary(
                overallPercent,
                nextRank,
                xpToNext,
                completedBySubject,
                totalBySubject,
                nextRecommended.orElse(null)
        );
    }

    public static final class Summary {
        private final int overallPercent;
        private final String nextRank;
        private final int xpToNextRank;
        private final Map<SchoolSubject, Integer> completedBySubject;
        private final Map<SchoolSubject, Integer> totalBySubject;
        private final Lesson nextRecommendedLesson;

        public Summary(
                int overallPercent,
                String nextRank,
                int xpToNextRank,
                Map<SchoolSubject, Integer> completedBySubject,
                Map<SchoolSubject, Integer> totalBySubject,
                Lesson nextRecommendedLesson) {
            this.overallPercent = overallPercent;
            this.nextRank = nextRank;
            this.xpToNextRank = xpToNextRank;
            this.completedBySubject = completedBySubject;
            this.totalBySubject = totalBySubject;
            this.nextRecommendedLesson = nextRecommendedLesson;
        }

        public int getOverallPercent() {
            return overallPercent;
        }

        public String getNextRank() {
            return nextRank;
        }

        public int getXpToNextRank() {
            return xpToNextRank;
        }

        public Map<SchoolSubject, Integer> getCompletedBySubject() {
            return completedBySubject;
        }

        public Map<SchoolSubject, Integer> getTotalBySubject() {
            return totalBySubject;
        }

        public Lesson getNextRecommendedLesson() {
            return nextRecommendedLesson;
        }
    }
}
