package com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.*;
import java.util.*;
public final class PingSorter {
    private PingSorter(){}
    public static void sort(List<PlayerPing> players,final PingSortMode mode){
        Collections.sort(players,new Comparator<PlayerPing>(){
            public int compare(PlayerPing a,PlayerPing b){
                if(mode!=PingSortMode.NAME){
                    if(a.isKnown()!=b.isKnown()) return a.isKnown()?-1:1;
                    int c=mode==PingSortMode.HIGHEST?Integer.compare(b.getPing(),a.getPing()):Integer.compare(a.getPing(),b.getPing());
                    if(c!=0)return c;
                }
                return a.getName().compareToIgnoreCase(b.getName());
            }
        });
    }
}
