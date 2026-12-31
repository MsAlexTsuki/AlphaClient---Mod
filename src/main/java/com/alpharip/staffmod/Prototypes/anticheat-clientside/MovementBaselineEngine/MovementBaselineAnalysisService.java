package com.alpharip.staffmod.staffops.ideas;

/** Coordinates validation and descriptive analysis. */
public final class MovementBaselineAnalysisService {
    private final MovementBaselineValidator validator;
    private final MovementBaselineAnalysisEngine engine;
    private final MovementBaselineSettings settings;

    public MovementBaselineAnalysisService() {
        this(new MovementBaselineValidator(), new MovementBaselineAnalysisEngine(),
                new MovementBaselineSettings());
    }

    public MovementBaselineAnalysisService(MovementBaselineValidator validator,
            MovementBaselineAnalysisEngine engine, MovementBaselineSettings settings) {
        this.validator = validator == null ? new MovementBaselineValidator() : validator;
        this.engine = engine == null ? new MovementBaselineAnalysisEngine() : engine;
        this.settings = settings == null ? new MovementBaselineSettings() : settings;
    }

    public MovementBaselineAnalysisResult analyze(MovementBaselineSnapshot snapshot) {
        MovementBaselineValidation validation = validator.validate(snapshot, settings);
        MovementBaselineStatistics statistics = validation.isValid()
                ? engine.analyze(snapshot) : null;
        return new MovementBaselineAnalysisResult(validation, statistics);
    }
}
