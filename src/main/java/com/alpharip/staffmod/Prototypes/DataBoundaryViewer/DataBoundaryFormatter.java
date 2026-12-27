package com.alpharip.staffmod.prototypes.databoundaryviewer;

public final class DataBoundaryFormatter {
    private DataBoundaryFormatter() { }

    public static String formatShort(DataBoundaryEntry entry) {
        if (entry == null) return "No record selected";
        return entry.getFeatureName() + " | " + entry.getStorageType().getLabel()
                + " | " + entry.getSyncDirection().getLabel();
    }

    public static String formatDetails(DataBoundaryEntry entry) {
        if (entry == null) return "No record selected";
        return entry.getFeatureName()
                + "\nCategory: " + entry.getCategory().getLabel()
                + "\nStorage: " + entry.getStorageType().getLabel()
                + "\nSync: " + entry.getSyncDirection().getLabel()
                + "\nSensitivity: " + entry.getSensitivity().getLabel()
                + "\nRetention: " + entry.getRetentionPolicy().getLabel()
                + "\nAccess: " + entry.getAccessScope().getLabel()
                + "\nEvidence: " + entry.getEvidence().getLabel()
                + "\nSource: " + entry.getSourceNote();
    }
}
