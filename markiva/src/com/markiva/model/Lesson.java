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
    private final String era;
    private final String origin;
    private final int estimatedMinutes;
    private final String summary;
    private final List<LessonSection> sections;
    private final List<String> keyFacts;

    public Lesson(
            String id,
            String title,
            String subtitle,
            HeritageRegion region,
            HeritageCategory category,
            LearningClass recommendedClass,
            String era,
            String origin,
            int estimatedMinutes,
            String summary,
            List<LessonSection> sections,
            List<String> keyFacts) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.region = region;
        this.category = category;
        this.recommendedClass = recommendedClass;
        this.era = era;
        this.origin = origin;
        this.estimatedMinutes = estimatedMinutes;
        this.summary = summary;
        this.sections = Collections.unmodifiableList(sections);
        this.keyFacts = Collections.unmodifiableList(keyFacts);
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
}
