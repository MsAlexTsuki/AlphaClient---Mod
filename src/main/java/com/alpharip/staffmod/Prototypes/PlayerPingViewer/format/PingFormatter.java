package com.alpharip.staffmod.Prototypes.PlayerPingViewer.format;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.*;
public final class PingFormatter {
    private PingFormatter(){}
    public static String value(PlayerPing p){return p.isKnown()?p.getPing()+" ms ("+p.getQuality().getLabel()+")":"Unknown";}
    public static String summary(PingStatistics s){
        String base="Players: "+s.getPlayers();
        return s.getKnown()==0?base:base+"  Avg: "+s.getAverage()+" ms  Max: "+s.getHighest()+" ms";
    }
}
