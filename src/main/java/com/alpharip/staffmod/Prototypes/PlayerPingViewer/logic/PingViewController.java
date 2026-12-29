package com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.config.PingViewerSettings;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.data.*;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.*;
import java.util.*;
public final class PingViewController {
    private final PlayerPingSource source;private final RefreshTimer timer;
    private PingSnapshot snapshot=PingSnapshot.disconnected();
    private List<PlayerPing> visible=Collections.emptyList();
    private PingSortMode sortMode;private String query="";private boolean failed;
    public PingViewController(PlayerPingSource source,PingViewerSettings settings){
        if(source==null||settings==null)throw new IllegalArgumentException("source and settings are required");
        this.source=source;timer=new RefreshTimer(settings.getRefreshTicks());sortMode=settings.getInitialSort();
    }
    public void tick(){if(timer.tick())refresh();}
    public void refresh(){
        try{snapshot=source.read();if(snapshot==null)throw new IllegalStateException("Ping source returned no snapshot");failed=false;}
        catch(RuntimeException e){if(!failed)e.printStackTrace();failed=true;snapshot=PingSnapshot.disconnected();}
        rebuild();
    }
    private void rebuild(){List<PlayerPing> result=PlayerNameFilter.filter(snapshot.getPlayers(),query);PingSorter.sort(result,sortMode);visible=Collections.unmodifiableList(result);}
    public void setQuery(String q){query=q==null?"":q;rebuild();}
    public void cycleSort(){sortMode=sortMode.next();rebuild();}
    public String getQuery(){return query;} public PingSortMode getSortMode(){return sortMode;}
    public List<PlayerPing> getVisiblePlayers(){return visible;}
    public boolean isConnected(){return snapshot.isConnected();} public boolean hasFailed(){return failed;}
    public PingStatistics getStatistics(){return PingStatisticsCalculator.calculate(snapshot.getPlayers());}
}
