package com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.*;
import java.util.List;
public final class PingStatisticsCalculator {
    private PingStatisticsCalculator(){}
    public static PingStatistics calculate(List<PlayerPing> players){
        long total=0;int known=0,highest=0;
        for(PlayerPing p:players)if(p.isKnown()){total+=p.getPing();known++;highest=Math.max(highest,p.getPing());}
        return new PingStatistics(players.size(),known,known==0?0:(int)(total/known),highest);
    }
}
