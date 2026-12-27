package com.alpharip.staffmod.prototypes.datetimehud;
import java.time.Instant;import java.time.ZoneId;import java.time.ZonedDateTime;import java.time.format.DateTimeFormatter;import java.util.Locale;
/** Locale-aware date/time formatter with explicit timezone selection. */
public final class DateTimeFormatterService {
 public String format(Instant instant,DateTimeConfig c,Locale locale){
  if(instant==null||c==null)throw new IllegalArgumentException("instant and config required");
  ZoneId zone=resolveZone(c);ZonedDateTime z=instant.atZone(zone);Locale l=locale==null?Locale.getDefault():locale;
  StringBuilder out=new StringBuilder();
  if(c.isShowDayOfWeek())out.append(DateTimeFormatter.ofPattern("EEE, ",l).format(z));
  if(c.isShowDate()){String pattern=c.getDateFormat()==DateTimeFormat.CUSTOM?c.getCustomPattern():c.getDateFormat().getPattern();out.append(DateTimeFormatter.ofPattern(pattern,l).format(z));}
  if(c.isShowDate()&&c.isShowTime())out.append("  ");
  if(c.isShowTime()){String pattern=c.isTwentyFourHour()?(c.isShowSeconds()?"HH:mm:ss":"HH:mm"):(c.isShowSeconds()?"hh:mm:ss a":"hh:mm a");out.append(DateTimeFormatter.ofPattern(pattern,l).format(z));}
  if(c.isShowTimezone())out.append(" ").append(zone.getId());
  return out.toString();
 }
 public ZoneId resolveZone(DateTimeConfig c){switch(c.getZoneMode()){case UTC:return ZoneId.of("UTC");case CUSTOM:return ZoneId.of(c.getZoneId());case SYSTEM:default:return ZoneId.systemDefault();}}
}
