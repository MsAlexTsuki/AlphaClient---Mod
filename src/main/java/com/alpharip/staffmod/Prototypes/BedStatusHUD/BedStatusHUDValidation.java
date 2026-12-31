package com.alpharip.staffmod.Prototypes.BedStatusHUD;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable collection of validation issues. */
public final class BedStatusHUDValidation {
 private final List<BedStatusHUDIssue> issues;
 public BedStatusHUDValidation(List<BedStatusHUDIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<BedStatusHUDIssue>(issues==null?Collections.<BedStatusHUDIssue>emptyList():issues));}
 public boolean isValid(){return issues.isEmpty();}public List<BedStatusHUDIssue> getIssues(){return issues;}
}