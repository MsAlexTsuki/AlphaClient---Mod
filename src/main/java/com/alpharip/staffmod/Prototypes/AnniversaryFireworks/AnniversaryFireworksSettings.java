package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

public final class AnniversaryFireworksSettings {
 private boolean enabled=true; private int particlesPerBurst=48; private FireworkPattern pattern=FireworkPattern.STARBURST;
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized int getParticlesPerBurst(){return particlesPerBurst;}
 public synchronized void setParticlesPerBurst(int n){if(n<8||n>256)throw new IllegalArgumentException("Particle count must be 8..256");particlesPerBurst=n;}
 public synchronized FireworkPattern getPattern(){return pattern;}
 public synchronized void setPattern(FireworkPattern p){if(p==null)throw new IllegalArgumentException("pattern required");pattern=p;}
}
