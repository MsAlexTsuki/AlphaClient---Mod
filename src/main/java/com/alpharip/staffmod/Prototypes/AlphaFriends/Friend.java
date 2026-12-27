package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
public final class Friend {
    private final String playerId,username;
    private final long addedAt;
    private final Set<String> tags;
    private final boolean favorite;
    public Friend(String playerId,String username,long addedAt,boolean favorite,Set<String> tags){
        this.playerId=FriendValidator.requireId(playerId);this.username=FriendValidator.requireName(username);
        this.addedAt=addedAt;this.favorite=favorite;
        this.tags=Collections.unmodifiableSet(new LinkedHashSet<String>(tags==null?Collections.<String>emptySet():tags));
    }
    public String getPlayerId(){return playerId;} public String getUsername(){return username;}
    public long getAddedAt(){return addedAt;} public boolean isFavorite(){return favorite;}
    public Set<String> getTags(){return tags;}
    public Friend withFavorite(boolean value){return new Friend(playerId,username,addedAt,value,tags);}
    public Friend withUsername(String value){return new Friend(playerId,value,addedAt,favorite,tags);}
    public Friend withTags(Set<String> value){return new Friend(playerId,username,addedAt,favorite,value);}
}
