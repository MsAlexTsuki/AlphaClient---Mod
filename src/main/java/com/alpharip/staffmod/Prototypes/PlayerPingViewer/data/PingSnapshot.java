package com.alpharip.staffmod.Prototypes.PlayerPingViewer.data;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.PlayerPing;
import java.util.*;
public final class PingSnapshot {
    private final boolean connected; private final List<PlayerPing> players;
    private PingSnapshot(boolean connected,List<PlayerPing> players) {
        this.connected=connected; this.players=Collections.unmodifiableList(new ArrayList<PlayerPing>(players));
    }
    public static PingSnapshot of(List<PlayerPing> players) { return new PingSnapshot(true,players); }
    public static PingSnapshot disconnected() { return new PingSnapshot(false,Collections.<PlayerPing>emptyList()); }
    public boolean isConnected() { return connected; }
    public List<PlayerPing> getPlayers() { return players; }
}
