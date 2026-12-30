package com.alpharip.staffmod.clickconsistencianalyzer;

/** A bounded descriptive regularity index derived from interval coefficient of variation. */
public final class ClickConsistencyScore {
 private final double value;private final ClickConsistencyBand band;
 public ClickConsistencyScore(double value,ClickConsistencyBand band){this.value=Math.max(0.0D,Math.min(100.0D,value));this.band=band;}
 public double getValue(){return value;}public ClickConsistencyBand getBand(){return band;}
}
