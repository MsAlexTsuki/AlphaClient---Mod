package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.alpharip.staffmod.Prototypes.BanManager.BanManagerService;
import com.alpharip.staffmod.Prototypes.BanManager.BanManagerSettings;
import com.alpharip.staffmod.Prototypes.BanManager.BanRepository;
import com.alpharip.staffmod.Prototypes.BanManager.InMemoryBanRepository;
import com.alpharip.staffmod.Prototypes.BanManager.BanAuditLog;
import com.alpharip.staffmod.Prototypes.BanManager.InMemoryBanAuditLog;

/** Compatibility facade preserving the original string-record API and behavior. */
public class BanManager {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final BanManagerService service;
    public BanManager() {
        BanRepository repository=new InMemoryBanRepository();
        BanAuditLog audit=new InMemoryBanAuditLog(1000);
        service=new BanManagerService(repository,audit,BanManagerSettings.defaults());
    }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean value) { enabled = value; }
    public void addRecord(String value) { if (value != null && !value.trim().isEmpty()) records.add(value); }
    public List<String> getRecords() { return Collections.unmodifiableList(new ArrayList<String>(records)); }
    public void clearRecords() { records.clear(); }
    /** Additive access to the expanded standalone management service. */
    public BanManagerService getService() { return service; }
}
