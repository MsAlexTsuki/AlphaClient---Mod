package com.alpharip.staffmod.Prototypes.AlphaFriends;

public final class FriendCategory {
    private final String id,name;
    public FriendCategory(String id,String name){this.id=FriendValidator.requireId(id);this.name=FriendValidator.requireName(name);}
    public String getId(){return id;} public String getName(){return name;}
}
