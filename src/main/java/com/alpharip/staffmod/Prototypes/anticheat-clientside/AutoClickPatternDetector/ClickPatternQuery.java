package com.alpharip.staffmod.autoclickpatterndetector;
/** Optional history filters. */
public final class ClickPatternQuery{
 private final ClickPatternClassification classification;private final Integer minimumSamples;
 public ClickPatternQuery(ClickPatternClassification c,Integer n){classification=c;minimumSamples=n;}
 public ClickPatternClassification getClassification(){return classification;}public Integer getMinimumSamples(){return minimumSamples;}
}