package com.alpharip.staffmod.staffops.ideas;

/** Coordinates validation and descriptive statistics. */
public final class MovementConsistencyAnalysisService {
    private final MovementConsistencyValidator validator;
    private final MovementConsistencyAnalysisEngine engine;
    private final MovementConsistencySettings settings;
    public MovementConsistencyAnalysisService(){
        this(new MovementConsistencyValidator(),new MovementConsistencyAnalysisEngine(),new MovementConsistencySettings());
    }
    public MovementConsistencyAnalysisService(MovementConsistencyValidator validator,
            MovementConsistencyAnalysisEngine engine,MovementConsistencySettings settings){
        this.validator=validator==null?new MovementConsistencyValidator():validator;
        this.engine=engine==null?new MovementConsistencyAnalysisEngine():engine;
        this.settings=settings==null?new MovementConsistencySettings():settings;
    }
    public MovementConsistencyAnalysisResult analyze(MovementConsistencySnapshot snapshot){
        MovementConsistencyValidation validation=validator.validate(snapshot,settings);
        MovementConsistencyStatistics statistics=validation.isValid()?engine.analyze(snapshot):null;
        return new MovementConsistencyAnalysisResult(validation,statistics);
    }
}
