package com.alpharip.staffmod.Prototypes.BanManager;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable collection of request validation diagnostics. */
public final class BanManagerValidation {
    private final List<BanManagerIssue> issues;
    public BanManagerValidation(List<BanManagerIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<BanManagerIssue>(issues));}
    public List<BanManagerIssue> getIssues(){return issues;} public boolean isValid(){return issues.isEmpty();}
}
