package com.alpharip.staffmod.chatwordfilter;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class InMemoryWordFilterRecordRepository implements WordFilterRecordRepository {
    private final List<WordFilterRecord> records=new ArrayList<WordFilterRecord>();
    public synchronized void add(WordFilterRecord r,int capacity){if(r==null||capacity<=0)return;while(records.size()>=capacity)records.remove(0);records.add(r);}
    public synchronized List<WordFilterRecord> getAll(){return Collections.unmodifiableList(new ArrayList<WordFilterRecord>(records));}
    public synchronized void clear(){records.clear();}
}