package com.alpharip.staffmod.buttonhoversounds;

/** Stable identity and category for one interactive GUI control. */
public final class ButtonHoverTarget {
 private final String screenId, controlId; private final ButtonHoverCategory category;
 public ButtonHoverTarget(String screenId,String controlId,ButtonHoverCategory category){this.screenId=req(screenId);this.controlId=req(controlId);if(category==null)throw new IllegalArgumentException("Category required");this.category=category;}
 public String getScreenId(){return screenId;} public String getControlId(){return controlId;} public ButtonHoverCategory getCategory(){return category;} public String getIdentity(){return screenId+"/"+controlId;}
 private static String req(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("Identity must not be blank");return s.trim();}
 @Override public boolean equals(Object o){if(this==o)return true;if(!(o instanceof ButtonHoverTarget))return false;ButtonHoverTarget t=(ButtonHoverTarget)o;return screenId.equals(t.screenId)&&controlId.equals(t.controlId);}
 @Override public int hashCode(){return 31*screenId.hashCode()+controlId.hashCode();}
}
