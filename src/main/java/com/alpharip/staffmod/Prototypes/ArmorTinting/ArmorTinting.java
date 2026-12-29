package com.alpharip.staffmod.armortinting;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Standalone facade retaining the original enabled flag and record-list API. */
public final class ArmorTinting {
 private static final ArmorTinting INSTANCE=new ArmorTinting();private final List<String> records=new ArrayList<String>();private final ArmorTintSettings settings=new ArmorTintSettings();
 private final ArmorTintService service=new ArmorTintService(new InMemoryArmorTintRepository(),new ArmorTintValidator(),settings);
 private ArmorTinting(){service.createProfile("default","Default");}
 public static ArmorTinting getInstance(){return INSTANCE;}public boolean isEnabled(){return settings.isEnabled();}public void setEnabled(boolean v){settings.setEnabled(v);}
 public ArmorTintSettings getSettings(){return settings;}public ArmorTintService getService(){return service;}
 public synchronized void addRecord(String r){if(r!=null&&!r.trim().isEmpty())records.add(r);}public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}public synchronized void clearRecords(){records.clear();}
}