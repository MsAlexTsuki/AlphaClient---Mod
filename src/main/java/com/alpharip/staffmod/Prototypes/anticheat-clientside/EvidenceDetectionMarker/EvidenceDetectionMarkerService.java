package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

/** Service facade for reviewing immutable detection marker snapshots. */
public final class EvidenceDetectionMarkerService {
    private final EvidenceDetectionMarkerAnalyzer analyzer = new EvidenceDetectionMarkerAnalyzer();

    public EvidenceDetectionMarkerResult analyze(EvidenceDetectionMarkerSnapshot snapshot) {
        return analyzer.analyze(snapshot);
    }
}
