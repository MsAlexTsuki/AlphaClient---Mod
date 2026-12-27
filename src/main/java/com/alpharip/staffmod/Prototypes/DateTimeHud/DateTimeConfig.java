package com.alpharip.staffmod.prototypes.datetimehud;
/** Immutable clock, date, and HUD presentation configuration. */
public final class DateTimeConfig {
 private final boolean enabled,showDate,showTime,showSeconds,twentyFourHour,showDayOfWeek,showTimezone,background;
 private final DateTimeFormat dateFormat; private final DateTimePosition position; private final DateTimeColor color;
 private final DateTimeZoneMode zoneMode; private final String customPattern,zoneId; private final float scale; private final int xOffset,yOffset;
 DateTimeConfig(DateTimeConfigBuilder b){enabled=b.enabled;showDate=b.showDate;showTime=b.showTime;showSeconds=b.showSeconds;twentyFourHour=b.twentyFourHour;showDayOfWeek=b.showDayOfWeek;showTimezone=b.showTimezone;background=b.background;dateFormat=b.dateFormat;position=b.position;color=b.color;zoneMode=b.zoneMode;customPattern=b.customPattern;zoneId=b.zoneId;scale=b.scale;xOffset=b.xOffset;yOffset=b.yOffset;}
 public boolean isEnabled(){return enabled;} public boolean isShowDate(){return showDate;} public boolean isShowTime(){return showTime;} public boolean isShowSeconds(){return showSeconds;} public boolean isTwentyFourHour(){return twentyFourHour;} public boolean isShowDayOfWeek(){return showDayOfWeek;} public boolean isShowTimezone(){return showTimezone;} public boolean hasBackground(){return background;}
 public DateTimeFormat getDateFormat(){return dateFormat;} public DateTimePosition getPosition(){return position;} public DateTimeColor getColor(){return color;} public DateTimeZoneMode getZoneMode(){return zoneMode;} public String getCustomPattern(){return customPattern;} public String getZoneId(){return zoneId;} public float getScale(){return scale;} public int getXOffset(){return xOffset;} public int getYOffset(){return yOffset;}
 public DateTimeConfigBuilder toBuilder(){return new DateTimeConfigBuilder(this);}
}
