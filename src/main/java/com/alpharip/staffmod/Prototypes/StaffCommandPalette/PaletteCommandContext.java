package com.alpharip.staffmod.StaffCommandPalette;
import java.util.*;
public final class PaletteCommandContext {
 private final String actorId,serverId,worldId;private final Map<String,String> attributes;
 public PaletteCommandContext(String a,String s,String w,Map<String,String> m){actorId=a==null?"":a;serverId=s==null?"":s;worldId=w==null?"":w;attributes=Collections.unmodifiableMap(new LinkedHashMap<String,String>(m==null?Collections.<String,String>emptyMap():m));}
 public String getActorId(){return actorId;}public String getServerId(){return serverId;}public String getWorldId(){return worldId;}
 public Map<String,String> getAttributes(){return attributes;}public String getAttribute(String k){return attributes.get(k);}
}