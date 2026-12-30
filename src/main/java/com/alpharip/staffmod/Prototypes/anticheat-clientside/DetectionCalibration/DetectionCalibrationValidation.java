package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Immutable validation diagnostics for a calibration request. */
public final class DetectionCalibrationValidation {
 private final List<String> issues;
 public DetectionCalibrationValidation(List<String> issues){this.issues=Collections.unmodifiableList(new ArrayList<String>(issues==null?Collections.<String>emptyList():issues));}
 public List<String> getIssues(){return issues;} public boolean isValid(){return issues.isEmpty();}
}
