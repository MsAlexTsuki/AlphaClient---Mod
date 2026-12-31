package com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.PlayerPing;
import java.util.*; 
public final class PlayerNameFilter {
    private PlayerNameFilter(){}
    public static List<PlayerPing> filter(List<PlayerPing> players,String query){
        String q=query==null?"":query.trim().toLowerCase(Locale.ROOT);
        List<PlayerPing> out=new ArrayList<PlayerPing>();
        for(PlayerPing p:players) if(p.getName().toLowerCase(Locale.ROOT).contains(q)) out.add(p);
        return out;
    }
}
