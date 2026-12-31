package com.markiva.model;

import java.util.Collections;
import java.util.List;

/**
 * Represents a single structured learning module in Markiva.
 */
public class Lesson {
    private final String id;
    private final String title;
    private final String subtitle;
    private final HeritageRegion region;
    private final HeritageCategory category;
    private final LearningClass recommendedClass;
    private final SchoolSubject schoolSubject;
    private final String schoolTopicTitle;
    private final String textbookChapter;
    private final String textbookExplanation;
    private final List<String> examTakeaways;
    private final String era;
    private final String origin;
    private final int estimatedMinutes;
    private final String summary;
    private final List<LessonSection> sections;
    private final List<String> keyFacts;
    private final List<Flashcard> flashcards;

    public Lesson(
            String id,
            String title,
            String subtitle,
            HeritageRegion region,
            HeritageCategory category,
            LearningClass recommendedClass,
            SchoolSubject schoolSubject,
            String schoolTopicTitle,
            String textbookChapter,
            String textbookExplanation,
            List<String> examTakeaways,
            String era,
            String origin,
            int estimatedMinutes,
            String summary,
            List<LessonSection> sections,
            List<String> keyFacts,
            List<Flashcard> flashcards) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.region = region;
        this.category = category;
        this.recommendedClass = recommendedClass;
        this.schoolSubject = schoolSubject;
        this.schoolTopicTitle = schoolTopicTitle;
        this.textbookChapter = textbookChapter;
        this.textbookExplanation = textbookExplanation;
        this.examTakeaways = Collections.unmodifiableList(examTakeaways);
        this.era = era;
        this.origin = origin;
        this.estimatedMinutes = estimatedMinutes;
        this.summary = summary;
        this.sections = Collections.unmodifiableList(sections);
        this.keyFacts = Collections.unmodifiableList(keyFacts);
        this.flashcards = Collections.unmodifiableList(flashcards);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public HeritageRegion getRegion() {
        return region;
    }

    public HeritageCategory getCategory() {
        return category;
    }

    public LearningClass getRecommendedClass() {
        return recommendedClass;
    }

    public SchoolSubject getSchoolSubject() {
        return schoolSubject;
    }

    public String getSchoolTopicTitle() {
        return schoolTopicTitle;
    }

    public String getTextbookChapter() {
        return textbookChapter;
    }

    public String getTextbookExplanation() {
        return textbookExplanation;
    }

    public List<String> getExamTakeaways() {
        return examTakeaways;
    }

    public List<Flashcard> getFlashcards() {
        return flashcards;
    }

    public String getEra() {
        return era;
    }

    public String getOrigin() {
        return origin;
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public String getSummary() {
        return summary;
    }

    public List<LessonSection> getSections() {
        return sections;
    }

    public List<String> getKeyFacts() {
        return keyFacts;
    }

    /**
     * A titled reading section inside a lesson.
     */
    public static class LessonSection {
        private final String heading;
        private final String body;

        public LessonSection(String heading, String body) {
            this.heading = heading;
            this.body = body;
        }

        public String getHeading() {
            return heading;
        }

        public String getBody() {
            return body;
        }
    }

    /**
     * Interactive study flashcard pairing a school/heritage term with its visual/conceptual explanation.
     */
    public static class Flashcard {
        private final String front;
        private final String back;

        public Flashcard(String front, String back) {
            this.front = front;
            this.back = back;
        }

        public String getFront() {
            return front;
        }

        public String getBack() {
            return back;
        }
    }
}
