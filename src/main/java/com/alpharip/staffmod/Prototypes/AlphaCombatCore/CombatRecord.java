package com.alpharip.staffmod.alphacombatcore;

public final class CombatRecord {
 private final String id,text,category,source; private final long timestamp;
 public CombatRecord(String id,String text,String category,String source,long timestamp){this.id=id;this.text=text;this.category=category;this.source=source;this.timestamp=timestamp;} public String getId(){return id;} public String getText(){return text;} public String getCategory(){return category;} public String getSource(){return source;} public long getTimestamp(){return timestamp;}
}
