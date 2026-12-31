package com.alpharip.staffmod.prototypes.databoundaryviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DataBoundaryValidator {
    private DataBoundaryValidator() { }

    public static List<String> validate(DataBoundaryEntry entry) {
        List<String> errors = new ArrayList<String>();
        if (entry == null) {
            errors.add("Entry is required");
            return Collections.unmodifiableList(errors);
        }
        if (isBlank(entry.getId())) errors.add("ID is required");
        if (isBlank(entry.getFeatureName())) errors.add("Feature name is required");
        if (entry.getDescription() == null) errors.add("Description must not be null");
        if (entry.getCategory() == null) errors.add("Category is required");
        if (entry.getStorageType() == null) errors.add("Storage type is required");
        if (entry.getSyncDirection() == null) errors.add("Sync direction is required");
        if (entry.getSensitivity() == null) errors.add("Sensitivity is required");
        if (entry.getRetentionPolicy() == null) errors.add("Retention policy is required");
        if (entry.getAccessScope() == null) errors.add("Access scope is required");
        if (entry.getEvidence() == null) errors.add("Evidence status is required");
        if (entry.getSourceNote() == null) errors.add("Source note must not be null");
        return Collections.unmodifiableList(errors);
    }

    public static void requireValid(DataBoundaryEntry entry) {
        List<String> errors = validate(entry);
        if (!errors.isEmpty()) throw new IllegalArgumentException(join(errors));
    }

    private static boolean isBlank(String value) { return value == null || value.trim().isEmpty(); }
    private static String join(List<String> values) {
        StringBuilder result = new StringBuilder();
        for (String value : values) {
            if (result.length() > 0) result.append("; ");
            result.append(value);
        }
        return result.toString();
    }
}
