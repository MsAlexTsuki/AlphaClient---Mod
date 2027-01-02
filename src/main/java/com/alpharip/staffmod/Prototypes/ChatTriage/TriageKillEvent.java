package com.alpharip.staffmod.chattriage;
public final class TriageKillEvent {
    private final String player,victim,weapon;
    private final long timestamp;
    public TriageKillEvent(String player,String victim,String weapon,long timestamp) {
        if(player==null||player.trim().isEmpty()||victim==null||victim.trim().isEmpty()||timestamp<0L)
        throw new IllegalArgumentException("Player, victim and timestamp are required");
        this.player=player;
        this.victim=victim;
        this.weapon=weapon==null?"":weapon;
        this.timestamp=timestamp;
    }
    public String getPlayer() {
        return player;
    }
    public String getVictim() {
        return victim;
    }
    public String getWeapon() {
        return weapon;
    }
    public long getTimestamp() {
        return timestamp;
    }
}
