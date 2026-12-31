package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import java.time.LocalDate;
import java.util.List;

/** Counts for the current filtered board snapshot. */
public final class CoachingRecordSummary {
    private final int open, followUp, completed, overdue;

    public CoachingRecordSummary(List<CoachingRecord> records, LocalDate today) {
        int o = 0, f = 0, c = 0, late = 0;
        if (records != null) for (CoachingRecord record : records) {
            if (record.getStatus() == CoachingRecord.Status.OPEN) o++;
            else if (record.getStatus() == CoachingRecord.Status.FOLLOW_UP) f++;
            else if (record.getStatus() == CoachingRecord.Status.COMPLETED) c++;
            if (record.isOverdue(today)) late++;
        }
        open = o; followUp = f; completed = c; overdue = late;
    }

    public int getOpen() { return open; }
    public int getFollowUp() { return followUp; }
    public int getCompleted() { return completed; }
    public int getOverdue() { return overdue; }
    public int getTotal() { return open + followUp + completed; }
}
