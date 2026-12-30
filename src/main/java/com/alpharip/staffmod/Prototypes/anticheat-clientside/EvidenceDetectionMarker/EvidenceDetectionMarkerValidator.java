package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

import java.util.ArrayList;
import java.util.List;

/**
 * Performs structural checks only. A NaN confidence is reported because the
 * source's Math.min/Math.max normalization intentionally leaves NaN as NaN.
 */
public final class EvidenceDetectionMarkerValidator {
    public EvidenceDetectionMarkerValidation validate(EvidenceDetectionMarkerSnapshot snapshot) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) {
            issues.add("Marker snapshot is missing.");
        } else {
            if (snapshot.getDetector() == null) {
                issues.add("Detector label is null.");
            }
            if (snapshot.getDescription() == null) {
                issues.add("Description is null.");
            }
            if (Double.isNaN(snapshot.getConfidence())) {
                issues.add("Confidence is NaN; the original marker normalization preserves this value.");
            }
        }
        return new EvidenceDetectionMarkerValidation(issues);
    }
}
