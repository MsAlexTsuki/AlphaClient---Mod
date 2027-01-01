package com.alpharip.staffmod.Prototypes.AlphaServerCore.model;
public final class ServerCoreEvent {
 public enum Type { CREATED, UPDATED, REMOVED, SELECTED, CLEARED }
 private final Type type;private final String serverId;private final long timestamp;
 public ServerCoreEvent(Type type,String serverId,long timestamp){if(type==null)throw new IllegalArgumentException("type");this.type=type;this.serverId=serverId;this.timestamp=timestamp;}
 public Type getType(){return type;}public String getServerId(){return serverId;}public long getTimestamp(){return timestamp;}
}
