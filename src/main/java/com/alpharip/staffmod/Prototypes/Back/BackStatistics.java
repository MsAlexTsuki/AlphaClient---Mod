package com.alpharip.staffmod.Prototypes.Back;
public final class BackStatistics {
 private final int total,characters; private final long oldestTimestamp,newestTimestamp;
 public BackStatistics(int total,int characters,long oldestTimestamp,long newestTimestamp){this.total=total;this.characters=characters;this.oldestTimestamp=oldestTimestamp;this.newestTimestamp=newestTimestamp;}
 public int getTotal(){return total;} public int getCharacters(){return characters;} public long getOldestTimestamp(){return oldestTimestamp;} public long getNewestTimestamp(){return newestTimestamp;}
}