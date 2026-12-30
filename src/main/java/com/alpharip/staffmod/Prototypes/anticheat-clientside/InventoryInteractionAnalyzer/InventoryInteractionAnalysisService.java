package com.alpharip.staffmod.staffops.ideas;

/** Validates and analyzes one immutable snapshot. */
public final class InventoryInteractionAnalysisService {
    private final InventoryInteractionValidator validator;
    private final InventoryInteractionAnalysisEngine engine;
    private final InventoryInteractionSettings settings;
    public InventoryInteractionAnalysisService() {
        this(new InventoryInteractionValidator(),new InventoryInteractionAnalysisEngine(),
                InventoryInteractionSettings.defaults());
    }
    public InventoryInteractionAnalysisService(InventoryInteractionValidator validator,
            InventoryInteractionAnalysisEngine engine, InventoryInteractionSettings settings) {
        this.validator=validator; this.engine=engine; this.settings=settings;
    }
    public InventoryInteractionAnalysisResult analyze(InventoryInteractionSnapshot snapshot) {
        InventoryInteractionValidation validation=validator.validate(snapshot,settings);
        if (!validation.isValid()) return new InventoryInteractionAnalysisResult(validation,null);
        return new InventoryInteractionAnalysisResult(validation,engine.analyze(snapshot));
    }
}
