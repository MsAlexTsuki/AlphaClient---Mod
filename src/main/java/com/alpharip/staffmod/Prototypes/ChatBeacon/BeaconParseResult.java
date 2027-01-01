package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable result of scanning a message for coordinate occurrences. */
public final class BeaconParseResult {
    private final BeaconParseStatus status;
    private final String message;
    private final List<BeaconCoordinateMatch> matches;

    public BeaconParseResult(BeaconParseStatus status, String message,
                             List<BeaconCoordinateMatch> matches) {
        if (status == null || message == null || matches == null) {
            throw new IllegalArgumentException("Parse result fields must not be null.");
        }
        this.status = status;
        this.message = message;
        this.matches = Collections.unmodifiableList(
            new ArrayList<BeaconCoordinateMatch>(matches)
        );
    }

    public BeaconParseStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public List<BeaconCoordinateMatch> getMatches() { return matches; }
    public boolean hasMatches() { return !matches.isEmpty(); }
}
