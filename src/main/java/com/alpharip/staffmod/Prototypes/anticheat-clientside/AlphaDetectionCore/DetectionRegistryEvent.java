package com.alpharip.staffmod.alphadetectioncore;

public final class DetectionRegistryEvent { private final DetectionRegistryEventType type; private final String id,message; private final long time; public DetectionRegistryEvent(DetectionRegistryEventType t,String i,String m,long at){type=t;id=i;message=m;time=at;} public DetectionRegistryEventType getType(){return type;} public String getComponentId(){return id;} public String getMessage(){return message;} public long getTimestamp(){return time;} }
