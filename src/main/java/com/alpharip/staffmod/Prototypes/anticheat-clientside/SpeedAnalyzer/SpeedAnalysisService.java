package com.alpharip.staffmod.Prototypes.anticheat_clientside.SpeedAnalyzer;
import java.util.ArrayList;import java.util.List;
/** Validation-gated speed calculation over consecutive caller-supplied samples. */
public final class SpeedAnalysisService {
 private final SpeedAnalyzer calculator;
 public SpeedAnalysisService(){this(new SpeedAnalyzer());}
 public SpeedAnalysisService(SpeedAnalyzer calculator){if(calculator==null)throw new IllegalArgumentException("calculator is required");this.calculator=calculator;}
 public SpeedAnalysisResult analyze(SpeedPositionSnapshot snapshot,SpeedAnalysisSettings settings){
  SpeedValidation v=new SpeedPositionValidator().validate(snapshot,settings);List<SpeedMeasurement> out=new ArrayList<SpeedMeasurement>();
  if(v.isValid())for(int i=1;i<snapshot.size();i++){SpeedPositionSample a=snapshot.getSamples().get(i-1),b=snapshot.getSamples().get(i);long elapsed=b.getTimestampMillis()-a.getTimestampMillis();double dx=b.getX()-a.getX(),dy=b.getY()-a.getY(),dz=b.getZ()-a.getZ();double distance=Math.sqrt(dx*dx+dy*dy+dz*dz);double speed=calculator.blocksPerSecond(a.getX(),a.getY(),a.getZ(),b.getX(),b.getY(),b.getZ(),elapsed);out.add(new SpeedMeasurement(i-1,i,elapsed,distance,speed));}
  return new SpeedAnalysisResult(v,out);
 }
 public String format(SpeedAnalysisResult r){SpeedStatistics s=r.getStatistics();StringBuilder b=new StringBuilder("Position-derived speed analysis");b.append("\nValid: ").append(r.getValidation().isValid()).append("\nIntervals: ").append(s.getCount()).append("\nMinimum blocks/second: ").append(s.getMin()).append("\nMaximum blocks/second: ").append(s.getMax()).append("\nMean blocks/second: ").append(s.getMean()).append("\nMedian blocks/second: ").append(s.getMedian()).append("\nRange: ").append(s.getRange());for(SpeedValidation.Issue i:r.getValidation().getIssues())b.append("\n").append(i.code).append(" [").append(i.index).append("]: ").append(i.message);return b.append("\nDescriptive measurements only; no movement or cheat verdict is inferred.").toString();}
}