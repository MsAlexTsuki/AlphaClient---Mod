package com.alpharip.staffmod.Prototypes.BestMomentMarker;

import java.util.ArrayList;
import java.util.List;

/** Validates marker identity and label without inventing timestamp rules. */
public final class MomentMarkerValidator {
    public MomentMarkerValidation validate(MomentMarkerEntry entry) {
        List<MomentMarkerIssue> issues = new ArrayList<MomentMarkerIssue>();
        if (entry == null) {
            issues.add(new MomentMarkerIssue(
                    "MARKER_REQUIRED",
                    "A marker entry is required."));
            return new MomentMarkerValidation(issues);
        }

        if (entry.getId() < 1L) {
            issues.add(new MomentMarkerIssue(
                    "INVALID_ID",
                    "Marker identifier must be positive."));
        }
        if (entry.getSequence() < 1L) {
            issues.add(new MomentMarkerIssue(
                    "INVALID_SEQUENCE",
                    "Marker sequence must be positive."));
        }
        if (entry.getLabel() == null || entry.getLabel().trim().isEmpty()) {
            issues.add(new MomentMarkerIssue(
                    "EMPTY_LABEL",
                    "Marker label must not be empty."));
        }

        return new MomentMarkerValidation(issues);
    }
}
