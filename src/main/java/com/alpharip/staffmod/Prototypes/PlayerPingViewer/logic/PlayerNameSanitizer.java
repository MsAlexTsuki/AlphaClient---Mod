package com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic;
public final class PlayerNameSanitizer {
    private PlayerNameSanitizer(){}
    public static String clean(String name){return name==null?"":name.replaceAll("\\u00a7.","").trim();}
}
