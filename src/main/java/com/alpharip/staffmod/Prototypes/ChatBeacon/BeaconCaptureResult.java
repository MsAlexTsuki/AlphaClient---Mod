package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable report of one chat-message capture attempt. */
public final class BeaconCaptureResult {
    private final BeaconCaptureStatus status;
    private final String message;
    private final List<BeaconWaypoint> captured;

    public BeaconCaptureResult(BeaconCaptureStatus status, String message,
                               List<BeaconWaypoint> captured) {
        if (status == null || message == null || captured == null) {
            throw new IllegalArgumentException("Capture result fields must not be null.");
        }
        this.status = status;
        this.message = message;
        this.captured = Collections.unmodifiableList(
            new ArrayList<BeaconWaypoint>(captured)
        );
    }

    public BeaconCaptureStatus getStatus() { return status; }
    public String getMessage() { return message; }
    public List<BeaconWaypoint> getCaptured() { return captured; }
    public boolean isSuccessful() { return status == BeaconCaptureStatus.SUCCESS; }
}
