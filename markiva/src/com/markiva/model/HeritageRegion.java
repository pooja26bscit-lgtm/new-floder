package com.markiva.model;

/**
 * Geographic regions of India represented in Markiva's Indian culture and heritage curriculum.
 */
public enum HeritageRegion {
    ALL("All Regions of India"),
    NORTH_INDIA("North India"),
    SOUTH_INDIA("South India"),
    EAST_INDIA("East India"),
    WEST_INDIA("West India"),
    NORTHEAST_INDIA("Northeast India"),
    PAN_INDIA("Pan-India");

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
