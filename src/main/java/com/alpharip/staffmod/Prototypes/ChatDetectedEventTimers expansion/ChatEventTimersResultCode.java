package com.alpharip.staffmod.chateventtimersexpansion;

/** Stable outcomes returned by timer-management operations. */
public enum ChatEventTimersResultCode {
    SUCCESS,
    NOT_FOUND,
    INVALID_INPUT,
    CAPACITY_REACHED,
    ALREADY_PAUSED,
    ALREADY_RUNNING,
    EXPIRED
}
