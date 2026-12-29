package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

/** Creates and updates records while preserving identity and creation time. */
public final class CoachingRecordFactory {
    public CoachingRecord create(String staffMember, String coach, CoachingRecord.Topic topic,
            String observation, String actionPlan, String followUpDate, String outcome,
            CoachingRecord.Status status, long now) {
        return new CoachingRecord(CoachingRecord.newId(), staffMember, coach, topic,
                observation, actionPlan, followUpDate, outcome, status, now, now);
    }

    public CoachingRecord update(CoachingRecord original, String staffMember, String coach,
            CoachingRecord.Topic topic, String observation, String actionPlan,
            String followUpDate, String outcome, CoachingRecord.Status status, long now) {
        if (original == null) throw new IllegalArgumentException("Original record is required");
        return new CoachingRecord(original.getId(), staffMember, coach, topic, observation,
                actionPlan, followUpDate, outcome, status, original.getCreatedAt(), now);
    }
}
