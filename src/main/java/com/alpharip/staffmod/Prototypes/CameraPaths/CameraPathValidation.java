package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class CameraPathValidation {
 private final List<String> issues;
 public CameraPathValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}
}