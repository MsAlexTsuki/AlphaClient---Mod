package com.alpharip.staffmod.prototypes.datedisplayhud;

public enum DateDisplayPosition {
    TOP_LEFT("Top left"), TOP_RIGHT("Top right"),
    BOTTOM_LEFT("Bottom left"), BOTTOM_RIGHT("Bottom right");
    private final String label;
    DateDisplayPosition(String label){this.label=label;}
    public String getLabel(){return label;}
}
