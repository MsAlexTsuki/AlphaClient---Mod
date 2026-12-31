package com.alpharip.staffmod.Prototypes.AlphaFriends;

public final class RecentPlayer {
 private final String playerId,username,server; private final long lastSeen;
 public RecentPlayer(String id,String username,String server,long lastSeen){this.playerId=FriendValidator.requireId(id);this.username=FriendValidator.requireName(username);this.server=server==null?"":server;this.lastSeen=lastSeen;}
 public String getPlayerId(){return playerId;} public String getUsername(){return username;} public String getServer(){return server;} public long getLastSeen(){return lastSeen;}
}
