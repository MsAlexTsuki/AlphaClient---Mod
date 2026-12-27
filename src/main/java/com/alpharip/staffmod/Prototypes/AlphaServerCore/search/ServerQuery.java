package com.alpharip.staffmod.Prototypes.AlphaServerCore.search;
public final class ServerQuery {
 private final String text,tag;private final Boolean enabledOnly;
 public ServerQuery(String text,String tag,Boolean enabledOnly){this.text=text==null?"":text.trim().toLowerCase(java.util.Locale.ROOT);this.tag=tag==null?"":tag.trim();this.enabledOnly=enabledOnly;}
 public String getText(){return text;}public String getTag(){return tag;}public Boolean getEnabledOnly(){return enabledOnly;}
}
