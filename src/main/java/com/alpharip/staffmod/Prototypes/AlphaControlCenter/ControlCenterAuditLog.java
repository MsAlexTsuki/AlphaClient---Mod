package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControlCenterAuditLog {
    private final int limit; private final List<ControlCenterAuditEntry> entries=new ArrayList<ControlCenterAuditEntry>();
    public ControlCenterAuditLog(int limit){this.limit=Math.max(1,limit);}
    public synchronized void add(ControlCenterAuditEntry entry){if(entry==null)return;entries.add(entry);while(entries.size()>limit)entries.remove(0);}
    public synchronized List<ControlCenterAuditEntry> getEntries(){return Collections.unmodifiableList(new ArrayList<ControlCenterAuditEntry>(entries));}
    public synchronized List<ControlCenterAuditEntry> forActor(String actor){List<ControlCenterAuditEntry> out=new ArrayList<ControlCenterAuditEntry>();for(ControlCenterAuditEntry e:entries)if(e.getActorId().equals(actor))out.add(e);return Collections.unmodifiableList(out);}
    public synchronized void clear(){entries.clear();}
    public synchronized int size(){return entries.size();}
}
