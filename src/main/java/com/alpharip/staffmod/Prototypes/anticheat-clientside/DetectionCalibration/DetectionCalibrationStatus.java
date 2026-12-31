package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
/** Result state; STABLE is available only when an explicit deviation limit is configured. */
public enum DetectionCalibrationStatus { INVALID_INPUT, INSUFFICIENT_SAMPLES, CALIBRATED, STABLE, UNSTABLE }
