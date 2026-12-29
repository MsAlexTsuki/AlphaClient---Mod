package com.alpharip.staffmod.Prototypes.PlayerPingViewer.model;
public enum PingQuality {
    EXCELLENT("Excellent",0x55FF55), GOOD("Good",0xAAFF55), FAIR("Fair",0xFFFF55),
    POOR("Poor",0xFFAA00), BAD("Bad",0xFF5555), UNKNOWN("Unknown",0xAAAAAA);
    private final String label; private final int color;
    PingQuality(String label,int color){this.label=label;this.color=color;}
    public static PingQuality of(int ping) {
        if(ping<0)return UNKNOWN; if(ping<150)return EXCELLENT; if(ping<300)return GOOD;
        if(ping<600)return FAIR; if(ping<1000)return POOR; return BAD;
    }
    public String getLabel(){return label;} public int getColor(){return color;}
}
