package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation result. */
public final class BeaconBeamSettingsValidation {
 private final List<BeaconBeamSettingsIssue> issues;
 public BeaconBeamSettingsValidation(List<BeaconBeamSettingsIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<BeaconBeamSettingsIssue>(issues==null?Collections.<BeaconBeamSettingsIssue>emptyList():issues));}
 public boolean isValid(){return issues.isEmpty();}public List<BeaconBeamSettingsIssue> getIssues(){return issues;}
}