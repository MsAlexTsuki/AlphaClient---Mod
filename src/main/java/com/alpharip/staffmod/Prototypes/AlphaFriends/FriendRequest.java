package com.alpharip.staffmod.Prototypes.AlphaFriends;

public final class FriendRequest {
    private final String requestId,playerId,username; private final long createdAt;
    public FriendRequest(String requestId,String playerId,String username,long createdAt){this.requestId=FriendValidator.requireId(requestId);this.playerId=FriendValidator.requireId(playerId);this.username=FriendValidator.requireName(username);this.createdAt=createdAt;}
    public String getRequestId(){return requestId;} public String getPlayerId(){return playerId;} public String getUsername(){return username;} public long getCreatedAt(){return createdAt;}
}
