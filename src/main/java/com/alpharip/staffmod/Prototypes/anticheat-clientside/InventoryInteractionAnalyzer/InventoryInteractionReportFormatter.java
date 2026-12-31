package com.alpharip.staffmod.staffops.ideas;

/** Formats descriptive output; it does not produce a cheat verdict. */
public final class InventoryInteractionReportFormatter {
    public String format(InventoryInteractionAnalysisResult result) {
        StringBuilder out=new StringBuilder("Inventory Interaction Analysis\n");
        if (result==null) return out.append("Result: unavailable (null result).\n").toString();
        if (!result.isValid()) {
            out.append("Result: invalid input\n");
            for (String message:result.getValidation().getMessages()) out.append("- ").append(message).append('\n');
            return out.toString();
        }
        InventoryInteractionStatistics s=result.getStatistics();
        if (s==null) return out.append("Result: valid, no actions supplied.\n").toString();
        out.append("Actions: ").append(s.getTotalActions()).append('\n');
        out.append("Distinct action types: ").append(s.getDistinctActionTypes()).append('\n');
        out.append("Distinct slots: ").append(s.getDistinctSlots()).append('\n');
        out.append("Blank action types: ").append(s.getBlankActionTypes()).append('\n');
        out.append("Blank item descriptions: ").append(s.getBlankDescriptions()).append('\n');
        out.append("Out-of-order timestamp transitions: ").append(s.getOutOfOrderTransitions()).append('\n');
        out.append("Repeated adjacent records: ").append(s.getRepeatedAdjacentActions()).append('\n');
        out.append("First/last timestamps (ms): ").append(s.getFirstTimestampMillis()).append(" / ")
                .append(s.getLastTimestampMillis()).append('\n');
        out.append("Timestamp range (ms): ").append(s.getMinimumTimestampMillis()).append(" - ")
                .append(s.getMaximumTimestampMillis()).append('\n');
        out.append("Action type counts: ").append(s.getActionTypeCounts()).append('\n');
        out.append("Slot counts: ").append(s.getSlotCounts()).append('\n');
        out.append("Interpretation: descriptive caller-supplied records only; no suspiciousness threshold or cheat verdict is defined.\n");
        return out.toString();
    }
}
