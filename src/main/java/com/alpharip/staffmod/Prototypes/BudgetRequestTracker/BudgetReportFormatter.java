package com.alpharip.staffmod.prototypes.budget;

/** Produces a concise plain-text budget summary. */
public final class BudgetReportFormatter {
    public String format(BudgetAllocation allocation) {
        if (allocation == null) return "No budget allocation found.";
        return allocation.getName() + " [" + allocation.getKey() + "]\n"
                + "Limit: " + allocation.getLimit() + "\n"
                + "Reserved: " + allocation.getReserved() + "\n"
                + "Spent: " + allocation.getSpent() + "\n"
                + "Available: " + allocation.available();
    }
}
