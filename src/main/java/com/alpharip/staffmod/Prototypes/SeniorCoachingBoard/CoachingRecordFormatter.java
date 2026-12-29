package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

/** Centralized, bounded text formatting for the board list. */
public final class CoachingRecordFormatter {
    public String listLine(CoachingRecord record) {
        String date = record.getFollowUpDate().isEmpty() ? "" : " | " + record.getFollowUpDate();
        return record.getStaffMember() + " | " + record.getTopic().getLabel()
                + " | " + record.getStatus().getLabel() + date;
    }
}
