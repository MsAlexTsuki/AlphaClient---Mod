package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view model; callers cannot mutate the manager's record list. */
public final class CoachingBoardSnapshot {
    private final List<CoachingRecord> records;
    private final CoachingRecordSummary summary;

    public CoachingBoardSnapshot(List<CoachingRecord> records, CoachingRecordSummary summary) {
        this.records = Collections.unmodifiableList(new ArrayList<CoachingRecord>(records));
        this.summary = summary;
    }

    public List<CoachingRecord> getRecords() { return records; }
    public CoachingRecordSummary getSummary() { return summary; }
}
