package com.alpharip.staffmod.prototypes.anticheatclientside.detectionconfidencecalibration;
import java.util.List;public final class DetectionConfidenceCalibrationService {public DetectionConfidenceCalibrationResult analyze(List<Double> v,DetectionConfidenceCalibrationSettings s){return new DetectionConfidenceCalibrationEngine().analyze(v,s);}}
