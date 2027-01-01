package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class RecentPlayerHistory {
 private final int limit; private final List<RecentPlayer> players=new ArrayList<RecentPlayer>();
 public RecentPlayerHistory(int limit){if(limit<1)throw new IllegalArgumentException("limit must be positive");this.limit=limit;}
 public synchronized void record(RecentPlayer player){if(player==null)return;for(int i=players.size()-1;i>=0;i--)if(players.get(i).getPlayerId().equals(player.getPlayerId()))players.remove(i);players.add(0,player);while(players.size()>limit)players.remove(players.size()-1);}
 public synchronized List<RecentPlayer> snapshot(){return Collections.unmodifiableList(new ArrayList<RecentPlayer>(players));}
}
