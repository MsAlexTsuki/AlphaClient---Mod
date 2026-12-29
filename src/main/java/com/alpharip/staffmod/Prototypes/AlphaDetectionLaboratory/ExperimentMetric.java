package com.alpharip.staffmod.alphadetectionlaboratory;

public final class ExperimentMetric { private final String name,unit; private final double value; public ExperimentMetric(String name,double value,String unit){this.name=name;this.value=value;this.unit=unit;} public String getName(){return name;} public double getValue(){return value;} public String getUnit(){return unit;} }
