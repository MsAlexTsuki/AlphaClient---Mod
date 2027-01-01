package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Local StaffOps control-dashboard model. No live module or game integration is performed. */
public class AlphaControlCenter {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final ControlCenterRegistry registry = new ControlCenterRegistry();
    private final ControlCenterAuditLog auditLog = new ControlCenterAuditLog(500);
    private final ControlCenterService service = new ControlCenterService(registry, auditLog);

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean value) { enabled = value; }
    public synchronized void addRecord(String value) { if (value != null) records.add(value); }
    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }
    public synchronized void clearRecords() { records.clear(); }
    public ControlCenterRegistry getRegistry() { return registry; }
    public ControlCenterAuditLog getAuditLog() { return auditLog; }
    public ControlCenterService getService() { return service; }
}
