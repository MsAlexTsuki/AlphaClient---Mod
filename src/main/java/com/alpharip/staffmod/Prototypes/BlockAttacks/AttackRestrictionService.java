package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
/** Complete in-process policy pipeline: validation, priority evaluation, bounded audit history, and snapshots. */
public final class AttackRestrictionService {
    private final AttackRestrictionRegistry registry=new AttackRestrictionRegistry();
    private final AttackRestrictionSettings settings=new AttackRestrictionSettings();
    private final AttackRestrictionHistory history=new AttackRestrictionHistory();
    private final AttackRestrictionEvaluator evaluator=new AttackRestrictionEvaluator();
    private long sequence;
    public AttackRestrictionRegistry registry() {
        return registry;
    }
    public AttackRestrictionSettings settings() {
        return settings;
    }
    public synchronized AttackRestrictionResult evaluate(AttackContext c) {
        AttackRestrictionResult raw=evaluator.evaluate(c, settings, registry.ordered());
        boolean record=raw.isBlocked()?settings.isRecordBlocked():settings.isRecordAllowed();
        AttackRestrictionRecord rec=null;
        if(record&&c!=null) {
            rec=new AttackRestrictionRecord(++sequence, c, raw.decision, raw.ruleId, raw.message);
            history.add(rec, settings.getMaxRecords());
        }
        return new AttackRestrictionResult(raw.decision, raw.reason, raw.ruleId, raw.message, rec);
    }
    public synchronized List<AttackRestrictionRecord> history() {
        return history.list();
    }
    public synchronized void clearHistory() {
        history.clear();
        sequence=0;
    }
    public synchronized AttackRestrictionSnapshot snapshot() {
        return new AttackRestrictionSnapshot(settings.isEnabled(), settings.isDefaultAllow(), registry.ordered(), history.list(), sequence);
    }
}
