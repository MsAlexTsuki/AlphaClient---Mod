package com.alpharip.staffmod.Prototypes.AlphaFriends;

public final class FriendSearchQuery {
    private final String text,categoryId; private final FriendStatus status; private final Boolean favorite;
    public FriendSearchQuery(String text,String categoryId,FriendStatus status,Boolean favorite){this.text=text==null?"":text.trim().toLowerCase(java.util.Locale.ROOT);this.categoryId=categoryId;this.status=status;this.favorite=favorite;}
    public String getText(){return text;} public String getCategoryId(){return categoryId;} public FriendStatus getStatus(){return status;} public Boolean getFavorite(){return favorite;}
}
