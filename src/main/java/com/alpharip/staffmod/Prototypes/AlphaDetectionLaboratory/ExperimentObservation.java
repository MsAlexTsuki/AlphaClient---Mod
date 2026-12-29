package com.alpharip.staffmod.alphadetectionlaboratory;

public final class ExperimentObservation { private final String name,label; private final double value; private final long timestamp;
 public ExperimentObservation(String name,double value,String label,long timestamp){this.name=name;this.value=value;this.label=label;this.timestamp=timestamp;} public String getName(){return name;} public double getValue(){return value;} public String getLabel(){return label;} public long getTimestamp(){return timestamp;} }
