package com.alpharip.staffmod.prototypes.datedisplayhud;

/** Date-only presentation variants. */
public enum DateDisplayStyle {
    DATE("Date"),
    WEEKDAY_DATE("Weekday + date"),
    COMPACT("Compact");
    private final String label;
    DateDisplayStyle(String label){this.label=label;}
    public String getLabel(){return label;}
}
