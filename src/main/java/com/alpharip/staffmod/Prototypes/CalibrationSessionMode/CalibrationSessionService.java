package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.List;

/** Coordinates session lifecycle, participant submissions, and reports. */
public final class CalibrationSessionService {
    private final CalibrationSessionRepository repository;
    private final CalibrationSessionSettings settings;
    private final CalibrationSessionValidator validator = new CalibrationSessionValidator();
    private final CalibrationScoreCalculator scorer = new CalibrationScoreCalculator();
    private final CalibrationAgreementAnalyzer analyzer = new CalibrationAgreementAnalyzer();

    public CalibrationSessionService(CalibrationSessionRepository repository, CalibrationSessionSettings settings) {
        if (repository == null || settings == null) throw new IllegalArgumentException("repository and settings required");
        this.repository = repository;
        this.settings = settings;
    }
    public synchronized CalibrationSessionResult createSession(String id, String title, CalibrationRubric rubric, long time) {
        CalibrationSessionValidation v = validator.validateSession(id, title, rubric, time);
        if (!v.isValid()) return CalibrationSessionResult.invalid(v);
        if (repository.find(id.trim()) != null) return CalibrationSessionResult.failure("Session ID already exists.");
        CalibrationSession session = new CalibrationSession(id, title, rubric, time);
        repository.save(session);
        return CalibrationSessionResult.success("Session created.", session);
    }
    public synchronized CalibrationSessionResult addSample(String id, CalibrationSample sample) {
        CalibrationSession s = repository.find(id);
        if (s == null) return CalibrationSessionResult.failure("Session not found.");
        if (s.getStatus() != CalibrationSessionStatus.DRAFT) return CalibrationSessionResult.failure("Samples can only be added to draft sessions.");
        if (sample == null) return CalibrationSessionResult.failure("Sample is required.");
        if (s.getSamples().size() >= settings.getMaximumSamples()) return CalibrationSessionResult.failure("Sample limit reached.");
        if (s.containsSample(sample.getSampleId())) return CalibrationSessionResult.failure("Sample ID already exists.");
        s.addSample(sample); repository.save(s);
        return CalibrationSessionResult.success("Sample added.", s);
    }
    public synchronized CalibrationSessionResult publish(String id) {
        CalibrationSession s = repository.find(id);
        if (s == null) return CalibrationSessionResult.failure("Session not found.");
        if (s.getSamples().isEmpty()) return CalibrationSessionResult.failure("At least one sample is required.");
        if (!s.transitionTo(CalibrationSessionStatus.OPEN)) return CalibrationSessionResult.failure("Invalid session transition.");
        repository.save(s); return CalibrationSessionResult.success("Session opened.", s);
    }
    public synchronized CalibrationSessionResult join(String id, CalibrationParticipant p) {
        CalibrationSession s = repository.find(id);
        if (s == null) return CalibrationSessionResult.failure("Session not found.");
        if (s.getStatus() != CalibrationSessionStatus.OPEN) return CalibrationSessionResult.failure("Session is not open.");
        if (p == null) return CalibrationSessionResult.failure("Participant is required.");
        if (s.getParticipants().size() >= settings.getMaximumParticipants()) return CalibrationSessionResult.failure("Participant limit reached.");
        if (!s.addParticipant(p)) return CalibrationSessionResult.failure("Participant already joined.");
        repository.save(s); return CalibrationSessionResult.success("Participant joined.", s);
    }
    public synchronized CalibrationSessionResult submit(String id, CalibrationSubmission submission) {
        CalibrationSession s = repository.find(id);
        if (s == null) return CalibrationSessionResult.failure("Session not found.");
        CalibrationSessionValidation v = validator.validateSubmission(s, submission);
        if (!v.isValid()) return CalibrationSessionResult.invalid(v);
        if (!s.addSubmission(submission)) return CalibrationSessionResult.failure("Duplicate submission or session closed.");
        repository.save(s); return CalibrationSessionResult.success("Submission recorded.", s);
    }
    public synchronized CalibrationSessionResult close(String id) {
        CalibrationSession s = repository.find(id);
        if (s == null) return CalibrationSessionResult.failure("Session not found.");
        if (!s.transitionTo(CalibrationSessionStatus.CLOSED)) return CalibrationSessionResult.failure("Invalid session transition.");
        repository.save(s); return CalibrationSessionResult.success("Session closed.", s);
    }
    public synchronized CalibrationSessionReport report(String id) {
        CalibrationSession s = repository.find(id);
        if (s == null) throw new IllegalArgumentException("Session not found.");
        List<CalibrationAssessment> results = new ArrayList<CalibrationAssessment>();
        for (CalibrationSubmission submission : s.getSubmissions())
            results.add(scorer.assess(submission, s.getReferenceAnswer(submission.getSampleId()), s.getRubric()));
        return new CalibrationSessionReport(s.getSessionId(), s.getTitle(), s.getStatus(), results, analyzer.analyze(results));
    }
    public synchronized CalibrationSession getSession(String id) { return repository.find(id); }
    public synchronized List<CalibrationSession> getSessions() { return repository.findAll(); }
}