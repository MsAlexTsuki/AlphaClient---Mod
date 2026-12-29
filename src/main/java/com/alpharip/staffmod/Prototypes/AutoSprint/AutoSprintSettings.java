package com.alpharip.staffmod.autosprint;
public final class AutoSprintSettings { private int foodThreshold=6; public int getFoodThreshold(){return foodThreshold;} public void setFoodThreshold(int v){if(v<0||v>20)throw new IllegalArgumentException("threshold");foodThreshold=v;} }
