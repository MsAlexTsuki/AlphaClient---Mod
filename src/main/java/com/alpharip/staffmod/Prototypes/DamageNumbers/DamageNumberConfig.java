package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumberConfig {
    private long lifetimeMillis = 1100L;
    private float scale = 1.0F;
    private float riseBlocks = 0.9F;
    private int maximumHistory = 100;
    private boolean combineRapidHits = false;
    public long getLifetimeMillis() { return lifetimeMillis; }
    public void setLifetimeMillis(long value) { lifetimeMillis = Math.max(200L, Math.min(5000L, value)); }
    public float getScale() { return scale; }
    public void setScale(float value) { scale = Math.max(0.5F, Math.min(3.0F, value)); }
    public float getRiseBlocks() { return riseBlocks; }
    public void setRiseBlocks(float value) { riseBlocks = Math.max(0.0F, Math.min(3.0F, value)); }
    public int getMaximumHistory() { return maximumHistory; }
    public void setMaximumHistory(int value) { maximumHistory = Math.max(10, Math.min(1000, value)); }
    public boolean isCombineRapidHits() { return combineRapidHits; }
    public void setCombineRapidHits(boolean value) { combineRapidHits = value; }
}