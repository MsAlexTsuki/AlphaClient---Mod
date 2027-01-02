package com.alpharip.staffmod.chattimestampmod;
public enum ChatTimestampFormat {
    HH_MM_SS("HH:mm:ss"),
    HH_MM("HH:mm"),
    HH_MM_SS_12H("hh:mm:ss a"),
    HH_MM_12H("hh:mm a"),
    RELATIVE(null);
    private final String pattern;
    ChatTimestampFormat(String pattern) { this.pattern = pattern; }
    public String getPattern() { return pattern; }
    public boolean isRelative() { return this == RELATIVE; }
}
