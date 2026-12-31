package com.alpharip.staffmod.alphadetectioncore;

public final class DetectionRegistrySettings { private boolean enabled=true; private int maxEvents=500; public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;} public synchronized int getMaxEvents(){return maxEvents;} public synchronized void setMaxEvents(int v){maxEvents=Math.max(50,Math.min(10000,v));} }
