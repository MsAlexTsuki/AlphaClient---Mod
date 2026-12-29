package com.alpharip.staffmod.automaticreadymessage;

public final class ReadyMessageProfile { private final ReadyMode mode; private String template; public ReadyMessageProfile(ReadyMode m,String t){mode=m==null?ReadyMode.DEFAULT:m;template=t;} public ReadyMode getMode(){return mode;} public String getTemplate(){return template;} public void setTemplate(String t){template=t;} }
