package com.alpharip.staffmod.alphacombatcore;

public final class CombatCoreEvent { private final String type,message; private final long timestamp; public CombatCoreEvent(String type,String message,long timestamp){this.type=type;this.message=message;this.timestamp=timestamp;} public String getType(){return type;} public String getMessage(){return message;} public long getTimestamp(){return timestamp;} }
