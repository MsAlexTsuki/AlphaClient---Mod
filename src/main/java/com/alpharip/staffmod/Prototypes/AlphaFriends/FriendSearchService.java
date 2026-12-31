package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.List;
public final class FriendSearchService {
    public List<Friend> search(FriendRegistry registry,FriendPresenceCache presence,FriendCategoryRegistry categories,FriendSearchQuery query){
        if(registry==null||presence==null||query==null)throw new IllegalArgumentException("search inputs required");
        List<Friend> result=new ArrayList<Friend>();
        for(Friend f:registry.all()){
            boolean match=query.getText().isEmpty()||f.getUsername().toLowerCase(java.util.Locale.ROOT).contains(query.getText())||f.getPlayerId().toLowerCase(java.util.Locale.ROOT).contains(query.getText());
            if(match&&query.getFavorite()!=null&&f.isFavorite()!=query.getFavorite().booleanValue())match=false;
            if(match&&query.getStatus()!=null&&presence.get(f.getPlayerId()).getStatus()!=query.getStatus())match=false;
            if(match&&query.getCategoryId()!=null&&(categories==null||!query.getCategoryId().equals(categories.getCategoryId(f.getPlayerId()))))match=false;
            if(match)result.add(f);
        }return result;
    }
}
