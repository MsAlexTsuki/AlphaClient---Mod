package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Origin of an observation. Automatic sources require a separately approved adapter. */
public enum BurnoutSignalSource {
    SELF_REPORT,
    MANUAL_STAFF_ENTRY,
    SCHEDULE_ADAPTER,
    WORKLOAD_ADAPTER
}
