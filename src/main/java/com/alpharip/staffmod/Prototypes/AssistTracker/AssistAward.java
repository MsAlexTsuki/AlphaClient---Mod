package com.alpharip.staffmod.prototypes.assisttracker;

public final class AssistAward {
    private final AssistRecord record;

    public AssistAward(AssistRecord record) {
        if (record == null) throw new IllegalArgumentException("record must not be null");
        this.record = record;
    }

    public AssistRecord getRecord() { return record; }
}
