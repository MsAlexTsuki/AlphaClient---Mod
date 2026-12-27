package com.alpharip.staffmod.Prototypes.AlphaFriends;

public final class FriendPresence {
    private final String playerId,server; private final FriendStatus status; private final long observedAt;
    public FriendPresence(String playerId,FriendStatus status,String server,long observedAt){this.playerId=FriendValidator.requireId(playerId);this.status=status==null?FriendStatus.UNKNOWN:status;this.server=server==null?"":server;this.observedAt=observedAt;}
    public String getPlayerId(){return playerId;} public FriendStatus getStatus(){return status;} public String getServer(){return server;} public long getObservedAt(){return observedAt;}
}
