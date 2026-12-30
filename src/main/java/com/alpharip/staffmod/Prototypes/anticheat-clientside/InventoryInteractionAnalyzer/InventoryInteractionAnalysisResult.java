package com.alpharip.staffmod.staffops.ideas;

/** Combines validation with optional descriptive statistics. */
public final class InventoryInteractionAnalysisResult {
    private final InventoryInteractionValidation validation;
    private final InventoryInteractionStatistics statistics;
    InventoryInteractionAnalysisResult(InventoryInteractionValidation validation, InventoryInteractionStatistics statistics) {
        this.validation=validation; this.statistics=statistics;
    }
    public InventoryInteractionValidation getValidation(){return validation;}
    public InventoryInteractionStatistics getStatistics(){return statistics;}
    public boolean hasStatistics(){return statistics!=null;}
    public boolean isValid(){return validation!=null && validation.isValid();}
}
