package com.alpharip.staffmod.prototypes.bountyboard;
import java.math.BigDecimal;
/** Raw amount text with optional conservative decimal interpretation. */
public final class BountyAmount {
 private final String raw;private final BigDecimal numeric;
 public BountyAmount(String value){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException("Amount required.");raw=value.trim();BigDecimal n=null;try{n=new BigDecimal(raw.replace(",","").replace("_",""));}catch(NumberFormatException ignored){}numeric=n;}
 public String getRaw(){return raw;}public BigDecimal getNumeric(){return numeric;}
}