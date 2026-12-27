package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

public final class AnonymousFeedbackSettings {
 private boolean enabled=true;
 public synchronized boolean isEnabled(){return enabled;}
 public synchronized void setEnabled(boolean enabled){this.enabled=enabled;}
}
