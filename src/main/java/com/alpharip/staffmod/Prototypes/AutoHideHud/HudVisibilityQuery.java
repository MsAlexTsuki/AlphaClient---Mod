package com.alpharip.staffmod.autohidehud;

public final class HudVisibilityQuery {
    private final String text,signalKey; private final Boolean enabled;
    public HudVisibilityQuery(String text,String signalKey,Boolean enabled){this.text=text;this.signalKey=signalKey;this.enabled=enabled;} public String getText(){return text;} public String getSignalKey(){return signalKey;} public Boolean getEnabled(){return enabled;}
}
