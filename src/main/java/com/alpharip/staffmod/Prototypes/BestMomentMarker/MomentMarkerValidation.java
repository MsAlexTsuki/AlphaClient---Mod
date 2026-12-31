package com.alpharip.staffmod.Prototypes.BestMomentMarker;
import java.util.*;
public final class MomentMarkerValidation {
    private final List<MomentMarkerIssue> issues;
    public MomentMarkerValidation(List<MomentMarkerIssue> values) {
        issues=Collections.unmodifiableList(new ArrayList<MomentMarkerIssue>(values));
    }
    public boolean isValid() {
        return issues.isEmpty();
    }
    public List<MomentMarkerIssue> getIssues() {
        return issues;
    }
}
