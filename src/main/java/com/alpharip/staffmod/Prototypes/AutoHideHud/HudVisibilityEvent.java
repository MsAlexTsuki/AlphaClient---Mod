package com.alpharip.staffmod.autohidehud;

public final class HudVisibilityEvent {
    private final HudVisibilityEventType type; private final String subject,message; private final long timestamp;
    public HudVisibilityEvent(HudVisibilityEventType type,String subject,String message,long timestamp){this.type=type;this.subject=subject;this.message=message;this.timestamp=timestamp;}
    public HudVisibilityEventType getType(){return type;} public String getSubject(){return subject;} public String getMessage(){return message;} public long getTimestamp(){return timestamp;}
}
