package com.alpharip.staffmod.prototypes.reactiontimetest;

/** Lifecycle states for one reaction-time trial. */
public enum ReactionTimePhase {
    IDLE,
    WAITING,
    READY,
    RESULT,
    FALSE_START,
    FINISHED,
    CANCELLED
}
