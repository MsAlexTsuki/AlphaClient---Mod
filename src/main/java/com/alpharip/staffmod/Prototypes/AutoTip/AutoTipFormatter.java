package com.alpharip.staffmod.autotip;

public final class AutoTipFormatter {
 public String format(AutoTipExecutionReport r){if(r==null)return "No AutoTip report.";
  return "AutoTip attempts: "+r.getExecutions().size()+" | accepted: "+r.getAcceptedCount()+" | rejected/failed: "+r.getRejectedCount();}
}
