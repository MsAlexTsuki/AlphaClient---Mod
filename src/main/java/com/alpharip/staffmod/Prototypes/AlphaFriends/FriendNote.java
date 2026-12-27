package com.alpharip.staffmod.Prototypes.AlphaFriends;

public final class FriendNote {
    private final String playerId,text; private final long updatedAt;
    public FriendNote(String playerId,String text,long updatedAt){this.playerId=FriendValidator.requireId(playerId);this.text=text==null?"":text;this.updatedAt=updatedAt;}
    public String getPlayerId(){return playerId;} public String getText(){return text;} public long getUpdatedAt(){return updatedAt;}
}
