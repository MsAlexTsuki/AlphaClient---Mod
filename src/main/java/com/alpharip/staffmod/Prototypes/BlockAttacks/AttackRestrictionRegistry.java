package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
/** Thread-safe ordered rule registry. Higher priority rules are evaluated first. */
public final class AttackRestrictionRegistry {
    private final Map<String, AttackRestrictionRule> rules=new LinkedHashMap<String, AttackRestrictionRule>();
    private final AttackRuleValidator validator=new AttackRuleValidator();
    public synchronized AttackRuleValidation register(AttackRestrictionRule r) {
        AttackRuleValidation v=validator.validate(r);
        if(!v.isValid())return v;
        if(rules.containsKey(r.getId()))return new AttackRuleValidation(Collections.singletonList("Duplicate rule ID: "+r.getId()));
        rules.put(r.getId(), r);
        return v;
    }
    public synchronized boolean replace(AttackRestrictionRule r) {
        if(!validator.validate(r).isValid()||!rules.containsKey(r.getId()))return false;
        rules.put(r.getId(), r);
        return true;
    }
    public synchronized boolean remove(String id) {
        return rules.remove(id)!=null;
    }
    public synchronized List<AttackRestrictionRule> ordered() {
        List<AttackRestrictionRule>out=new ArrayList<AttackRestrictionRule>(rules.values());
        Collections.sort(out, new Comparator<AttackRestrictionRule>() {
            public int compare(AttackRestrictionRule a, AttackRestrictionRule b) {
                return Integer.compare(b.getPriority(), a.getPriority());
            }
        }
        );
        return Collections.unmodifiableList(out);
    }
    public synchronized void clear() {
        rules.clear();
    }
}
