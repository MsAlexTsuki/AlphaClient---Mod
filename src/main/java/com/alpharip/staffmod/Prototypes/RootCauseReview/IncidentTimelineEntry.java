package com.alpharip.staffmod.prototypes.rootcausereview;

public final class IncidentTimelineEntry {
    private final long timestamp;
    private final String author, event;
    public IncidentTimelineEntry(long timestamp, String author, String event) {
        this.timestamp = timestamp;
        this.author = author == null || author.trim().isEmpty() ? "Unknown" : author.trim();
        this.event = IncidentReviewValidator.requireText(event, "event");
    }
    public long getTimestamp() { return timestamp; }
    public String getAuthor() { return author; }
    public String getEvent() { return event; }
}
