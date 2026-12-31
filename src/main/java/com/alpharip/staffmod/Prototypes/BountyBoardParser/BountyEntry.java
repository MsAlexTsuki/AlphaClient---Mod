package com.alpharip.staffmod.prototypes.bountyboard;
/** Immutable current bounty, keyed case-insensitively by player name. */
public final class BountyEntry {
 private final String player,key,source,patternId;private final BountyAmount amount;private final long first,updated,revision;
 public BountyEntry(String p,BountyAmount a,String s,String pattern,long first,long updated,long revision){if(p==null||p.trim().isEmpty()||a==null||revision<1)throw new IllegalArgumentException("Invalid entry.");player=p.trim();key=normalize(p);amount=a;source=s==null?"":s;patternId=pattern==null?"":pattern;this.first=first;this.updated=updated;this.revision=revision;}
 public static String normalize(String s){return s==null?"":s.trim().toLowerCase(java.util.Locale.ROOT);}
 public String getPlayer(){return player;}public String getKey(){return key;}public BountyAmount getAmount(){return amount;}public String getSource(){return source;}public String getPatternId(){return patternId;}public long getFirst(){return first;}public long getUpdated(){return updated;}public long getRevision(){return revision;}
 public BountyEntry update(BountyAmount a,String s,String pattern,long now){return new BountyEntry(player,a,s,pattern,first,now,revision+1);}
}