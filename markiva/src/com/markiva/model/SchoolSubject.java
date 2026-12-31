package com.markiva.model;

/**
 * School curriculum subjects connected to Markiva's culture and heritage lessons.
 */
public enum SchoolSubject {
    ALL("All School Subjects"),
    HISTORY_CIVICS("History & Civics"),
    GEOGRAPHY("Geography & Environment"),
    MATH_GEOMETRY("Math & Geometry"),
    SCIENCE_MATERIALS("Science & Materials"),
    ART_LITERATURE("Art & Literature");

    private final String displayName;

    SchoolSubject(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
