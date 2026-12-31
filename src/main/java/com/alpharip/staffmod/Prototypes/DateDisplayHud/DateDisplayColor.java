package com.alpharip.staffmod.prototypes.datedisplayhud;

public enum DateDisplayColor {
    WHITE(0xFFFFFFFF), GOLD(0xFFFFC83D), GRAY(0xFFCCCCCC);
    private final int argb;
    DateDisplayColor(int argb){this.argb=argb;}
    public int getArgb(){return argb;}
}
