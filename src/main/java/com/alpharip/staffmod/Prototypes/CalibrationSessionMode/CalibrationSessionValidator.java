package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Validates session setup and each submission against the active rubric. */
public final class CalibrationSessionValidator {
    public CalibrationSessionValidation validateSession(String id, String title, CalibrationRubric rubric, long time) {
        List<String> issues = new ArrayList<String>();
        if (blank(id)) issues.add("Session ID is required.");
        if (blank(title)) issues.add("Session title is required.");
        if (rubric == null) issues.add("A rubric is required.");
        if (time < 0L) issues.add("Creation timestamp must not be negative.");
        return new CalibrationSessionValidation(issues);
    }
    public CalibrationSessionValidation validateSubmission(CalibrationSession session, CalibrationSubmission submission) {
        List<String> issues = new ArrayList<String>();
        if (session == null) issues.add("Session is required.");
        if (submission == null) issues.add("Submission is required.");
        if (!issues.isEmpty()) return new CalibrationSessionValidation(issues);
        if (session.getStatus() != CalibrationSessionStatus.OPEN) issues.add("Session is not open.");
        boolean sampleFound = false, participantFound = false;
        for (CalibrationSample sample : session.getSamples()) if (sample.getSampleId().equals(submission.getSampleId())) sampleFound = true;
        for (CalibrationParticipant p : session.getParticipants()) if (p.getParticipantId().equals(submission.getParticipantId())) participantFound = true;
        if (!sampleFound) issues.add("Unknown sample ID.");
        if (!participantFound) issues.add("Participant has not joined.");
        for (CalibrationCriterion criterion : session.getRubric().getCriteria()) {
            Integer score = submission.getCriterionScores().get(criterion.getCriterionId());
            if (score == null) issues.add("Missing score for " + criterion.getCriterionId() + ".");
            else if (!criterion.accepts(score)) issues.add("Out-of-range score for " + criterion.getCriterionId() + ".");
        }
        for (Map.Entry<String, Integer> score : submission.getCriterionScores().entrySet())
            if (session.getRubric().getCriterion(score.getKey()) == null) issues.add("Unknown criterion " + score.getKey() + ".");
        return new CalibrationSessionValidation(issues);
    }
    private static boolean blank(String s) { return s == null || s.trim().isEmpty(); }
}