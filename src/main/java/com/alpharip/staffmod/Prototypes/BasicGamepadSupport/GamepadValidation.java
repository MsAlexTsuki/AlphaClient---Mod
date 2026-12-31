package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable validation output. */
public final class GamepadValidation {
 private final List<GamepadIssue> issues;
 public GamepadValidation(List<GamepadIssue> issues){this.issues=Collections.unmodifiableList(new ArrayList<GamepadIssue>(issues));}
 public List<GamepadIssue> getIssues(){return issues;} public boolean isValid(){return issues.isEmpty();}
}
