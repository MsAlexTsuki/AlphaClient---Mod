package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
/** Immutable calibration decision and supporting statistics. */
public final class DetectionCalibrationResult {
 private final DetectionCalibrationValidation validation; private final DetectionCalibrationStatistics statistics; private final DetectionCalibrationStatus status; private final long requiredSamples;
 public DetectionCalibrationResult(DetectionCalibrationValidation validation,DetectionCalibrationStatistics statistics,DetectionCalibrationStatus status,long requiredSamples){this.validation=validation;this.statistics=statistics;this.status=status;this.requiredSamples=requiredSamples;}
 public DetectionCalibrationValidation getValidation(){return validation;} public DetectionCalibrationStatistics getStatistics(){return statistics;} public DetectionCalibrationStatus getStatus(){return status;} public long getRequiredSamples(){return requiredSamples;}
 public boolean isCalibrated(){return status==DetectionCalibrationStatus.CALIBRATED||status==DetectionCalibrationStatus.STABLE;}
 public boolean isStable(){return status==DetectionCalibrationStatus.STABLE;}
}
