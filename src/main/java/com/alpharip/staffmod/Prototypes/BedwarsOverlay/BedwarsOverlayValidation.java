package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
import java.util.*;
public final class BedwarsOverlayValidation {
    private final List<BedwarsOverlayIssue> issues;
    public BedwarsOverlayValidation(List<BedwarsOverlayIssue> v) {
        issues=Collections.unmodifiableList(new ArrayList<BedwarsOverlayIssue>(v));
    }
    public boolean isValid() {
        return issues.isEmpty();
    }
    public List<BedwarsOverlayIssue> getIssues() {
        return issues;
    }
}
