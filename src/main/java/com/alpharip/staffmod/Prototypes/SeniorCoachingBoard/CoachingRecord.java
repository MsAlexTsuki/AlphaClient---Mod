package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.UUID;

/** Immutable validated coaching entry. */
public final class CoachingRecord {
    public static final int MAX_NAME = 32;
    public static final int MAX_TEXT = 500;

    public enum Topic {
        MODERATION("Moderation"), COMMUNICATION("Communication"),
        PROCEDURE("Procedure"), ACTIVITY("Activity"),
        DEVELOPMENT("Development"), OTHER("Other");

        private final String label;
        Topic(String label) { this.label = label; }
        public String getLabel() { return label; }
        public Topic next() { return values()[(ordinal() + 1) % values().length]; }
    }

    public enum Status {
        OPEN("Open"), FOLLOW_UP("Follow-up"), COMPLETED("Completed");

        private final String label;
        Status(String label) { this.label = label; }
        public String getLabel() { return label; }
        public Status next() { return values()[(ordinal() + 1) % values().length]; }
    }

    private final String id, staffMember, coach, observation, actionPlan, followUpDate, outcome;
    private final Topic topic;
    private final Status status;
    private final long createdAt, updatedAt;

    public CoachingRecord(String id, String staffMember, String coach, Topic topic,
            String observation, String actionPlan, String followUpDate, String outcome,
            Status status, long createdAt, long updatedAt) {
        this.id = required("ID", id, 64);
        this.staffMember = required("Staff member", staffMember, MAX_NAME);
        this.coach = required("Coach", coach, MAX_NAME);
        if (topic == null || status == null) throw new IllegalArgumentException("Topic and status are required");
        this.topic = topic;
        this.observation = required("Observation", observation, MAX_TEXT);
        this.actionPlan = optional("Action plan", actionPlan, MAX_TEXT);
        this.followUpDate = date(followUpDate);
        this.outcome = optional("Outcome", outcome, MAX_TEXT);
        this.status = status;
        if (status == Status.FOLLOW_UP && this.followUpDate.isEmpty())
            throw new IllegalArgumentException("Follow-up status needs a date");
        if (status == Status.COMPLETED && this.outcome.isEmpty())
            throw new IllegalArgumentException("Completed records need an outcome");
        if (createdAt < 0L || updatedAt < createdAt)
            throw new IllegalArgumentException("Invalid record timestamps");
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static String newId() { return UUID.randomUUID().toString(); }

    private static String optional(String field, String value, int max) {
        String result = value == null ? "" : value.trim();
        if (result.length() > max) throw new IllegalArgumentException(field + " is too long");
        return result;
    }

    private static String required(String field, String value, int max) {
        String result = optional(field, value, max);
        if (result.isEmpty()) throw new IllegalArgumentException(field + " is required");
        return result;
    }

    private static String date(String value) {
        String result = value == null ? "" : value.trim();
        if (result.isEmpty()) return result;
        try { LocalDate.parse(result); }
        catch (DateTimeParseException ex) { throw new IllegalArgumentException("Date must be YYYY-MM-DD"); }
        return result;
    }

    public boolean isOverdue(LocalDate today) {
        return today != null && status != Status.COMPLETED && !followUpDate.isEmpty()
                && LocalDate.parse(followUpDate).isBefore(today);
    }

    public String getId() { return id; }
    public String getStaffMember() { return staffMember; }
    public String getCoach() { return coach; }
    public Topic getTopic() { return topic; }
    public String getObservation() { return observation; }
    public String getActionPlan() { return actionPlan; }
    public String getFollowUpDate() { return followUpDate; }
    public String getOutcome() { return outcome; }
    public Status getStatus() { return status; }
    public long getCreatedAt() { return createdAt; }
    public long getUpdatedAt() { return updatedAt; }
}
