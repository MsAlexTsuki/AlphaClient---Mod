package com.alpharip.staffmod.Prototypes.PlayerPingViewer.model;
public enum PingSortMode {
    HIGHEST("Highest ping"),LOWEST("Lowest ping"),NAME("Name");
    private final String label; PingSortMode(String label){this.label=label;}
    public String getLabel(){return label;}
    public PingSortMode next(){return values()[(ordinal()+1)%values().length];}
}
