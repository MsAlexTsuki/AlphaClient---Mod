package com.alpharip.staffmod.Prototypes.BestMomentMarker;
import java.util.*;
/** Thread-safe, caller-driven marker management. No recording or gameplay hooks are connected. */
public final class MomentMarkerService {
    private final MomentMarkerStore store;
    private final MomentMarkerValidator validator=new MomentMarkerValidator();
    private final List<MomentMarkerEntry> entries=new ArrayList<MomentMarkerEntry>();
    private long nextId=1, revision;
    public MomentMarkerService(MomentMarkerStore store) {
        if(store==null)throw new IllegalArgumentException("store required");
        this.store=store;
        store.save(snapshot());
    }
    public synchronized MomentMarkerResult mark(long timestamp, String label) {
        if(nextId==Long.MAX_VALUE)return result(false, "ID_EXHAUSTED", null);
        MomentMarkerEntry e=new MomentMarkerEntry(nextId, timestamp, label, nextId);
        MomentMarkerValidation v=validator.validate(e);
        if(!v.isValid())return result(false, "VALIDATION_FAILED", v);
        entries.add(e);
        nextId++;
        revision++;
        MomentMarkerSnapshot s=snapshot();
        store.save(s);
        return new MomentMarkerResult(true, "OK", v, s);
    }
    public synchronized MomentMarkerResult remove(long id) {
        for(int i=0;i<entries.size();i++) {
            if(entries.get(i).getId()==id) {
                entries.remove(i);
                revision++;
                MomentMarkerSnapshot s=snapshot();
                store.save(s);
                return new MomentMarkerResult(true, "OK", new MomentMarkerValidation(Collections.<MomentMarkerIssue>emptyList()), s);
            }
        }
        return result(false, "MARKER_NOT_FOUND", null);
    }
    public synchronized MomentMarkerResult removeAt(int index) {
        if(index<0||index>=entries.size())return result(false, "INDEX_OUT_OF_RANGE", null);
        return remove(entries.get(index).getId());
    }
    public synchronized MomentMarkerResult clear() {
        entries.clear();
        revision++;
        MomentMarkerSnapshot s=snapshot();
        store.save(s);
        return new MomentMarkerResult(true, "OK", new MomentMarkerValidation(Collections.<MomentMarkerIssue>emptyList()), s);
    }
    public synchronized MomentMarkerSnapshot snapshot() {
        return new MomentMarkerSnapshot(entries, revision);
    }
    public synchronized MomentMarkerSnapshot loadLatest() {
        return store.loadLatest();
    }
    public synchronized List<MomentMarkerEntry> findBetween(long startInclusive, long endInclusive) {
        List<MomentMarkerEntry> found=new ArrayList<MomentMarkerEntry>();
        if(startInclusive>endInclusive)return Collections.unmodifiableList(found);
        for(MomentMarkerEntry e:entries)if(e.getTimestamp()>=startInclusive&&e.getTimestamp()<=endInclusive)found.add(e);
        return Collections.unmodifiableList(found);
    }
    private MomentMarkerResult result(boolean ok, String code, MomentMarkerValidation v) {
        if(v==null)v=new MomentMarkerValidation(Collections.<MomentMarkerIssue>emptyList());
        return new MomentMarkerResult(ok, code, v, snapshot());
    }
}
