package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.text.DecimalFormat;
public final class AppealReversalFormatter {
 public String format(AppealReversalStatistics s){if(s==null)return "No analysis available.";if(!s.hasData())return "No finalized appeal outcomes recorded.";
 return "Reversal rate: "+new DecimalFormat("0.00").format(s.getRatePercent())+"% ("+s.getReversed()+" reversed / "+s.getTotal()+" recorded outcomes; "+s.getNotReversed()+" not marked reversed).";}
}