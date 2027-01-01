package com.alpharip.staffmod.chatbeacon;

/** Optional filters for listing stored waypoints. */
public final class BeaconWaypointQuery {
    private final String nameContains;
    private final BeaconPlayerPosition origin;
    private final int maximumResults;

    public BeaconWaypointQuery(String nameContains, BeaconPlayerPosition origin,
                               int maximumResults) {
        if (maximumResults < 1 || maximumResults > 10000) {
            throw new IllegalArgumentException("Result limit must be between 1 and 10000.");
        }
        this.nameContains = nameContains == null ? "" : nameContains.trim();
        this.origin = origin;
        this.maximumResults = maximumResults;
    }

    public String getNameContains() { return nameContains; }
    public BeaconPlayerPosition getOrigin() { return origin; }
    public int getMaximumResults() { return maximumResults; }
}
