package com.alpharip.staffmod.chatbeacon;

/** One coordinate occurrence and its character range inside a chat message. */
public final class BeaconCoordinateMatch {
    private final BeaconCoordinate coordinate;
    private final int startIndex;
    private final int endIndex;

    public BeaconCoordinateMatch(BeaconCoordinate coordinate, int startIndex,
                                 int endIndex) {
        if (coordinate == null || startIndex < 0 || endIndex <= startIndex) {
            throw new IllegalArgumentException("Invalid coordinate match.");
        }
        this.coordinate = coordinate;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    public BeaconCoordinate getCoordinate() { return coordinate; }
    public int getStartIndex() { return startIndex; }
    public int getEndIndex() { return endIndex; }
}
