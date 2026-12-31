package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
/** Formats calibration status and descriptive statistics without creating detection thresholds. */
public final class DetectionCalibrationReportFormatter {
 public String format(DetectionCalibrationResult result){
  if(result==null)return "Detection calibration: unavailable";
  StringBuilder report=new StringBuilder("Detection calibration report\nStatus: ").append(result.getStatus()).append('\n').append("Calibrated: ").append(result.isCalibrated()).append('\n').append("Stable: ").append(result.isStable()).append('\n').append("Required samples: ").append(result.getRequiredSamples()).append('\n');
  if(result.getValidation()!=null&&!result.getValidation().isValid())for(String issue:result.getValidation().getIssues())report.append("- Validation: ").append(issue).append('\n');
  DetectionCalibrationStatistics s=result.getStatistics();
  if(s!=null)report.append("Samples: ").append(s.getCount()).append('\n').append("Minimum / maximum: ").append(s.getMinimum()).append(" / ").append(s.getMaximum()).append('\n').append("Mean / median: ").append(s.getMean()).append(" / ").append(s.getMedian()).append('\n').append("Sample variance / standard deviation: ").append(s.getVariance()).append(" / ").append(s.getSampleStandardDeviation()).append('\n');
  return report.append("Interpretation: calibration status reflects only the supplied samples and configured sample-count/deviation requirements. It does not validate cheat detection accuracy or establish a production detection threshold.").toString();
 }
}
