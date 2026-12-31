package com.alpharip.staffmod.prototypes.anticheat.clicksequence;
public final class ClickSequenceService {private final ClickSequenceSettings settings;
 public ClickSequenceService(){this(ClickSequenceSettings.defaults());}public ClickSequenceService(ClickSequenceSettings s){settings=s==null?ClickSequenceSettings.defaults():s;}
 public ClickSequenceResult analyze(ClickSequenceInput in){java.util.List<String> issues=new ClickSequenceValidator().validate(in,settings);if(!issues.isEmpty())return new ClickSequenceResult(issues,null);
 return new ClickSequenceResult(issues,new ClickSequenceAnalyzerEngine().calculate(in.getTimestamps()));}}