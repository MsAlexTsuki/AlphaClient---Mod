package com.alpharip.staffmod.Prototypes.BanManager;

import java.util.ArrayList; import java.util.Collections; import java.util.LinkedHashMap; import java.util.List; import java.util.Map;
/** Synchronized insertion-ordered repository; data is lost when the process ends. */
public final class InMemoryBanRepository implements BanRepository {
    private final Map<String,BanRecord> records=new LinkedHashMap<String,BanRecord>();
    public synchronized BanRecord find(String id){return records.get(id);}
    public synchronized void save(BanRecord record){if(record==null)throw new IllegalArgumentException("record");records.put(record.getRequest().getId(),record);}
    public synchronized List<BanRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<BanRecord>(records.values()));}
    public synchronized void clear(){records.clear();}
}
