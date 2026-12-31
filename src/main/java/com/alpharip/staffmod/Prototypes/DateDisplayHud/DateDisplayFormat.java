package com.alpharip.staffmod.prototypes.datedisplayhud;

/** Date pattern presets; CUSTOM uses the configured Java date-time pattern. */
public enum DateDisplayFormat {
    ISO("ISO", "yyyy-MM-dd"),
    NUMERIC("Numeric", "dd/MM/yyyy"),
    LONG("Long", "MMMM d, uuuu"),
    CUSTOM("Custom", "");

    private final String label;
    private final String pattern;
    DateDisplayFormat(String label,String pattern){this.label=label;this.pattern=pattern;}
    public String getLabel(){return label;}
    public String getPattern(){return pattern;}
}
