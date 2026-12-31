package com.alpharip.staffmod.prototypes.anticheat.containerinteraction;
import java.util.*;
public final class ContainerInteractionValidationResult {private final List<String> issues;
 public ContainerInteractionValidationResult(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}
}