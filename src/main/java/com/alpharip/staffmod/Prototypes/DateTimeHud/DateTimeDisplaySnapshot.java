package com.alpharip.staffmod.prototypes.datetimehud;
import java.time.Instant;
public final class DateTimeDisplaySnapshot {private final String text;private final Instant instant;private final DateTimeConfig config;public DateTimeDisplaySnapshot(String t,Instant i,DateTimeConfig c){if(t==null||i==null||c==null)throw new IllegalArgumentException("snapshot fields required");text=t;instant=i;config=c;}public String getText(){return text;}public Instant getInstant(){return instant;}public DateTimeConfig getConfig(){return config;}}
