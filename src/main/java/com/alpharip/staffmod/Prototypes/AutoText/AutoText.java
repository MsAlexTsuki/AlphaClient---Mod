package com.alpharip.staffmod.autotext;

/** Compatibility facade preserving the original AutoText defaults. */
public final class AutoText {
 private boolean enabled=false; private String category="Chat/automation"; private String style="default";
 private final AutoTextService service;
 public AutoText(){this(new AutoTextService(new InMemoryAutoTextRepository()));}
 public AutoText(AutoTextService service){if(service==null)throw new IllegalArgumentException("service");this.service=service;}
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized String getCategory(){return category;} public synchronized void setCategory(String v){category=require(v,"category");}
 public synchronized String getStyle(){return style;} public synchronized void setStyle(String v){style=require(v,"style");}
 public AutoTextService getService(){return service;}
 private static String require(String v,String n){if(v==null||v.trim().isEmpty())throw new IllegalArgumentException(n);return v.trim();}
}