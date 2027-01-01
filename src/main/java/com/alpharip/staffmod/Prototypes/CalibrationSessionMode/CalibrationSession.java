package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Session aggregate. Mutations are intended to be coordinated by the service. */
public final class CalibrationSession {
    private final String id, title;
    private final CalibrationRubric rubric;
    private final long createdAt;
    private CalibrationSessionStatus status = CalibrationSessionStatus.DRAFT;
    private final Map<String, CalibrationSample> samples = new LinkedHashMap<String, CalibrationSample>();
    private final Map<String, CalibrationParticipant> participants = new LinkedHashMap<String, CalibrationParticipant>();
    private final Map<String, CalibrationSubmission> submissions = new LinkedHashMap<String, CalibrationSubmission>();
    public CalibrationSession(String id, String title, CalibrationRubric rubric, long createdAt) {
        this.id = required(id, "id"); this.title = required(title, "title");
        if (rubric == null || createdAt < 0L) throw new IllegalArgumentException("rubric and valid timestamp required");
        this.rubric = rubric; this.createdAt = createdAt;
    }
    public String getSessionId() { return id; }
    public String getTitle() { return title; }
    public CalibrationRubric getRubric() { return rubric; }
    public long getCreatedAt() { return createdAt; }
    public synchronized CalibrationSessionStatus getStatus() { return status; }
    public synchronized List<CalibrationSample> getSamples() { return Collections.unmodifiableList(new ArrayList<CalibrationSample>(samples.values())); }
    public synchronized List<CalibrationParticipant> getParticipants() { return Collections.unmodifiableList(new ArrayList<CalibrationParticipant>(participants.values())); }
    public synchronized List<CalibrationSubmission> getSubmissions() { return Collections.unmodifiableList(new ArrayList<CalibrationSubmission>(submissions.values())); }
    public synchronized boolean containsSample(String sampleId) { return samples.containsKey(sampleId); }
    public synchronized void addSample(CalibrationSample sample) { samples.put(sample.getSampleId(), sample); }
    public synchronized boolean addParticipant(CalibrationParticipant p) {
        if (participants.containsKey(p.getParticipantId())) return false;
        participants.put(p.getParticipantId(), p); return true;
    }
    public synchronized boolean addSubmission(CalibrationSubmission sub) {
        if (status != CalibrationSessionStatus.OPEN || !participants.containsKey(sub.getParticipantId())) return false;
        String key = sub.getParticipantId() + "::" + sub.getSampleId();
        if (submissions.containsKey(key)) return false;
        submissions.put(key, sub); return true;
    }
    public synchronized CalibrationReferenceAnswer getReferenceAnswer(String sampleId) {
        CalibrationSample sample = samples.get(sampleId);
        return sample == null ? null : sample.getReferenceAnswer();
    }
    public synchronized boolean transitionTo(CalibrationSessionStatus next) {
        if (status == CalibrationSessionStatus.DRAFT && next == CalibrationSessionStatus.OPEN) { status = next; return true; }
        if (status == CalibrationSessionStatus.OPEN && next == CalibrationSessionStatus.CLOSED) { status = next; return true; }
        return false;
    }
    private static String required(String value, String name) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(name + " is required");
        return value.trim();
    }
}