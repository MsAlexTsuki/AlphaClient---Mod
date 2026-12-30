package com.alpharip.staffmod.staffops.ideas;

/** Validates and summarizes immutable timing snapshots. */
public final class InteractionTimingAnalysisService {
    private final InteractionTimingValidator validator;
    private final InteractionTimingAnalysisEngine engine;

    public InteractionTimingAnalysisService() {
        this(new InteractionTimingValidator(), new InteractionTimingAnalysisEngine());
    }

    public InteractionTimingAnalysisService(InteractionTimingValidator validator,
            InteractionTimingAnalysisEngine engine) {
        this.validator = validator == null ? new InteractionTimingValidator() : validator;
        this.engine = engine == null ? new InteractionTimingAnalysisEngine() : engine;
    }

    public InteractionTimingAnalysisResult analyze(InteractionTimingSnapshot snapshot) {
        return analyze(snapshot, new InteractionTimingAnalysisSettings());
    }

    public InteractionTimingAnalysisResult analyze(InteractionTimingSnapshot snapshot,
            InteractionTimingAnalysisSettings settings) {
        InteractionTimingAnalysisSettings effective = settings == null
                ? new InteractionTimingAnalysisSettings(0, 0) : settings;
        InteractionTimingValidation validation = validator.validate(snapshot, effective);
        InteractionTimingStatistics statistics = validation.isValid()
                && snapshot.size() > 0 ? engine.analyze(snapshot, effective) : null;
        return new InteractionTimingAnalysisResult(validation, statistics);
    }
}
