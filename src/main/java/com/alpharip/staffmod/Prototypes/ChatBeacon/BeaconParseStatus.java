package com.alpharip.staffmod.chatbeacon;

/** Stable outcomes for coordinate extraction. */
public enum BeaconParseStatus {
    SUCCESS,
    NO_COORDINATES,
    INVALID_MESSAGE,
    INVALID_PLAYER_POSITION,
    TOO_MANY_COORDINATES
}
