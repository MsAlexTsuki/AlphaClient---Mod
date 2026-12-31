package com.alpharip.staffmod.airmovementanalyzer;

public final class AirMovementEvent {
    private final AirMovementEventType type; private final long timestamp; private final String message;
    public AirMovementEvent(AirMovementEventType type,long timestamp,String message){this.type=type;this.timestamp=timestamp;this.message=message;} public AirMovementEventType getType(){return type;} public long getTimestamp(){return timestamp;} public String getMessage(){return message;}
}
