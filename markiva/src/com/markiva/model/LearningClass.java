package com.markiva.model;

/**
 * Learner's class or academic level used to tailor culture and heritage content.
 */
public enum LearningClass {
    PRIMARY("Primary (Classes 1–5)", "Storytelling, festivals, and hands-on cultural traditions."),
    MIDDLE("Middle School (Classes 6–8)", "Civilizations, crafts, culinary roots, and oral histories."),
    HIGH("High School (Classes 9–12)", "Architecture, mathematics, scripts, and historical analysis."),
    COLLEGE("College & Adult Learner", "In-depth cultural preservation, historiography, and global heritage.");

    private final String displayName;
    private final String focusNote;

    LearningClass(String displayName, String focusNote) {
        this.displayName = displayName;
        this.focusNote = focusNote;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getFocusNote() {
        return focusNote;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
