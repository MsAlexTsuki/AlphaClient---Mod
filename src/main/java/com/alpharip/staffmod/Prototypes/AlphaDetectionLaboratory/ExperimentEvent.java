package com.alpharip.staffmod.alphadetectionlaboratory;

public final class ExperimentEvent { private final String type,experimentId,message; private final long timestamp; public ExperimentEvent(String type,String id,String message,long timestamp){this.type=type;experimentId=id;this.message=message;this.timestamp=timestamp;} public String getType(){return type;} public String getExperimentId(){return experimentId;} public String getMessage(){return message;} public long getTimestamp(){return timestamp;} }
