package com.alpharip.staffmod.automaticreadymessage;

public final class ReadyMessageFormatter { public String format(String t,ReadyContext c){if(t==null||c==null)return "";return t.replace("{player}",safe(c.getPlayerName())).replace("{activity}",safe(c.getActivityName())).replace("{mode}",c.getMode().name().toLowerCase(java.util.Locale.ROOT)).trim();} private String safe(String s){return s==null?"":s.replaceAll("[\\r\\n]"," ").trim();} }
