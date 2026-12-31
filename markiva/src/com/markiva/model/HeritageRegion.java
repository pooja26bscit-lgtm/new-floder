package com.markiva.model;

/**
 * Geographic regions represented in Markiva's global culture and heritage curriculum.
 */
public enum HeritageRegion {
    ALL("All Regions"),
    ASIA("Asia"),
    EUROPE("Europe"),
    AFRICA("Africa"),
    AMERICAS("Americas"),
    MIDDLE_EAST("Middle East"),
    OCEANIA("Oceania");

    private final String displayName;

    HeritageRegion(String displayName) {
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
