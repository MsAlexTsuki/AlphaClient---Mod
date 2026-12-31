package com.alpharip.staffmod.Prototypes.AlphaReplayCore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Standalone replay prototype entry point. Legacy idea-stub methods are retained. */
public class AlphaReplayCore {
 private boolean enabled=true;private final List<String> records=new ArrayList<String>();private final ReplayManager replayManager=new ReplayManager();
 public boolean isEnabled(){return enabled;}public void setEnabled(boolean enabled){this.enabled=enabled;}public void addRecord(String record){if(record!=null)records.add(record);}
 public List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}public void clearRecords(){records.clear();}
 public ReplayManager getReplayManager(){return replayManager;}
}
