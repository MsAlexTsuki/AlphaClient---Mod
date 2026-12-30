package com.alpharip.staffmod.staffops.ideas;

/** Validates and analyzes immutable interaction snapshots. */
public final class InteractionAnalysisService {
    private final InteractionValidator validator;
    private final InteractionAnalysisEngine engine;

    public InteractionAnalysisService() {
        this(new InteractionValidator(), new InteractionAnalysisEngine());
    }

    public InteractionAnalysisService(InteractionValidator validator,
            InteractionAnalysisEngine engine) {
        this.validator = validator == null ? new InteractionValidator() : validator;
        this.engine = engine == null ? new InteractionAnalysisEngine() : engine;
    }

    public InteractionAnalysisResult analyze(InteractionSnapshot snapshot) {
        return analyze(snapshot, new InteractionAnalysisSettings());
    }

    public InteractionAnalysisResult analyze(InteractionSnapshot snapshot,
            InteractionAnalysisSettings settings) {
        InteractionAnalysisSettings effective = settings == null
                ? new InteractionAnalysisSettings(0) : settings;
        InteractionValidation validation = validator.validate(snapshot, effective);
        InteractionStatistics statistics = validation.isValid()
                ? engine.analyze(snapshot) : null;
        return new InteractionAnalysisResult(validation, statistics);
    }
}
