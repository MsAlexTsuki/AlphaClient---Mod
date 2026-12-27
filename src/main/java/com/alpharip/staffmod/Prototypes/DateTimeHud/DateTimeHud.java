package com.alpharip.staffmod.prototypes.datetimehud;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Standalone Date and Time HUD prototype. Existing options and record APIs are retained. */
public final class DateTimeHud {
 public static final String FEATURE_NAME="Date and Time HUD";
 public static final String DESCRIPTION="Formats a configurable clock/date display and stores HUD presentation settings.";
 private final DateTimeSettingsStore settings=new DateTimeSettingsStore();
 private final DateTimeRecordStore records=new DateTimeRecordStore();
 private final DateTimeDisplayService displayService;
 public DateTimeHud(){this(new SystemDateTimeClock());}
 public DateTimeHud(DateTimeClock clock){if(clock==null)throw new IllegalArgumentException("clock is required");displayService=new DateTimeDisplayService(clock,new DateTimeFormatterService());}
 public boolean isEnabled(){return settings.getConfig().isEnabled();}
 public void setEnabled(boolean value){settings.update(settings.getConfig().toBuilder().setEnabled(value).build());}
 public void setOption(String key,String value){settings.setOption(key,value);}
 public String getOption(String key,String fallback){return settings.getOption(key,fallback);}
 public Map<String,String> getOptions(){return settings.getOptions();}
 public void record(String value){records.record(value);}
 public List<String> getRecords(){return records.getRecords();}
 public List<String> searchRecords(String query){return records.search(query);}
 public void clearRecords(){records.clear();}
 public DateTimeConfig getConfig(){return settings.getConfig();}
 public void setConfig(DateTimeConfig config){settings.update(config);}
 public Optional<DateTimeDisplaySnapshot> createSnapshot(){if(!isEnabled())return Optional.empty();return Optional.of(displayService.create(settings.getConfig()));}
}
