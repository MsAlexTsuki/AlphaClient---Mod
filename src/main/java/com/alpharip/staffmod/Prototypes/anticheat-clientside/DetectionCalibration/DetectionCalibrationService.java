package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
import java.util.List;
/** Service facade for calibration validation and evaluation. */
public final class DetectionCalibrationService {
 private final DetectionCalibrationEngine engine=new DetectionCalibrationEngine();
 public DetectionCalibrationResult analyze(List<Double> samples,DetectionCalibrationSettings settings){return engine.analyze(samples,settings);}
}
