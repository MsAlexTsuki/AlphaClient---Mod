package com.alpharip.staffmod.automaticreadymessage;

public enum ReadyMode { DEFAULT, TEAMFIGHT, EVENT, CUSTOM; public static ReadyMode from(String s){if(s==null)return DEFAULT;try{return valueOf(s.trim().toUpperCase(java.util.Locale.ROOT));}catch(IllegalArgumentException e){return DEFAULT;}} }
