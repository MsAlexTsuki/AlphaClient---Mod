package com.alpharip.staffmod.chatbeacon;

/** Stable outcomes for a waypoint capture request. */
public enum BeaconCaptureStatus {
    SUCCESS,
    DISABLED,
    INVALID_MESSAGE,
    NO_COORDINATES,
    TOO_MANY_COORDINATES,
    INVALID_NAME,
    WAYPOINT_LIMIT_REACHED,
    DUPLICATE_ID
}
