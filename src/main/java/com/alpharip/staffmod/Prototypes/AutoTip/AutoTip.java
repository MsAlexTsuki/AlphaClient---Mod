package com.alpharip.staffmod.autotip;

/** Local AutoTip configuration facade. */
public class AutoTip {
 public boolean enabled=false; public String category="Server utility/automation"; public String style="default";
 private final AutoTipService service;
 public AutoTip(){this(new AutoTipService());}
 public AutoTip(AutoTipService service){if(service==null)throw new IllegalArgumentException("service");this.service=service;}
 public AutoTipService getService(){return service;} public AutoTipSnapshot snapshot(){return service.snapshot(enabled);}
}
