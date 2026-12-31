package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import com.alpharip.staffmod.staffops.ideas.BreadcrumbPathRecorder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validates and adapts the original mutable idea fields. */
public final class BreadcrumbSettingsValidator {
    public List<String> validate(BreadcrumbPathRecorder legacy) {
        List<String> issues = new ArrayList<String>();
        if (legacy == null) {
            issues.add("Legacy recorder settings are missing.");
            return Collections.unmodifiableList(issues);
        }
        if (legacy.maximumPoints < 2) issues.add("maximumPoints must be at least 2.");
        if (Double.isNaN(legacy.minimumPointDistance) || Double.isInfinite(legacy.minimumPointDistance)
                || legacy.minimumPointDistance < 0.0D) {
            issues.add("minimumPointDistance must be finite and non-negative.");
        }
        return Collections.unmodifiableList(issues);
    }
    public BreadcrumbRecorderSettings toSettings(BreadcrumbPathRecorder legacy) {
        List<String> issues = validate(legacy);
        if (!issues.isEmpty()) throw new IllegalArgumentException(issues.toString());
        return new BreadcrumbRecorderSettings(legacy.enabled, legacy.maximumPoints, legacy.minimumPointDistance, 0L);
    }
}
