package com.alpharip.staffmod.Prototypes.PlayerPingViewer.model;
public final class PingStatistics {
    private final int players,known,average,highest;
    public PingStatistics(int players,int known,int average,int highest){
        this.players=players;this.known=known;this.average=average;this.highest=highest;
    }
    public int getPlayers(){return players;} public int getKnown(){return known;}
    public int getAverage(){return average;} public int getHighest(){return highest;}
}
