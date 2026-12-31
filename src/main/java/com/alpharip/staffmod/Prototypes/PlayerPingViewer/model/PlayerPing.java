package com.alpharip.staffmod.Prototypes.PlayerPingViewer.model;
import java.util.UUID;
public final class PlayerPing {
    public static final int UNKNOWN=-1;
    private final UUID id; private final String name; private final int ping;
    public PlayerPing(UUID id,String name,int ping) {
        if(name==null || name.isEmpty()) throw new IllegalArgumentException("name is required");
        this.id=id; this.name=name; this.ping=ping>=0?ping:UNKNOWN;
    }
    public UUID getId(){return id;} public String getName(){return name;}
    public int getPing(){return ping;} public boolean isKnown(){return ping>=0;}
    public PingQuality getQuality(){return PingQuality.of(ping);}
}
