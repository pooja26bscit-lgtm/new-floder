package com.markiva.model;

/**
 * Thematic categories for cultural and heritage learning modules.
 */
public enum HeritageCategory {
    ALL("All Categories"),
    ARCHITECTURE("Architecture & Monuments"),
    PERFORMING_ARTS("Performing Arts & Music"),
    CULINARY_TRADITIONS("Culinary Traditions"),
    FESTIVALS_RITUALS("Festivals & Rituals"),
    LITERATURE_SCRIPTS("Scripts & Oral Traditions"),
    CRAFTS_TEXTILES("Crafts & Textiles");

    private final String displayName;

    HeritageCategory(String displayName) {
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
