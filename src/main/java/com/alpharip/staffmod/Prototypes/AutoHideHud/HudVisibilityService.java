package com.alpharip.staffmod.autohidehud;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

/** Coordinates local rule management and deterministic decision evaluation. */
public final class HudVisibilityService {
    private final HudVisibilityRuleStore store; private final HudVisibilityRuleValidator validator=new HudVisibilityRuleValidator(); private final HudVisibilityDecisionEngine engine=new HudVisibilityDecisionEngine(); private final List<HudVisibilityEvent> events=new ArrayList<HudVisibilityEvent>();
    public HudVisibilityService(HudVisibilityRuleStore store){if(store==null)throw new IllegalArgumentException("Rule store is required.");this.store=store;}
    public synchronized HudVisibilityResult addRule(HudVisibilityRule r){String error=validator.validate(r);if(error!=null)return reject(error);if(store.find(r.getId())!=null)return reject("Rule already exists.");if(!store.add(r))return reject("Rule could not be added.");record(HudVisibilityEventType.RULE_ADDED,r.getId(),"Rule added.");return result(HudVisibilityResultCode.ADDED,"Rule added.");}
    public synchronized HudVisibilityResult updateRule(HudVisibilityRule r){String error=validator.validate(r);if(error!=null)return reject(error);if(!store.update(r))return reject("Rule was not found.");record(HudVisibilityEventType.RULE_UPDATED,r.getId(),"Rule updated.");return result(HudVisibilityResultCode.UPDATED,"Rule updated.");}
    public synchronized HudVisibilityResult removeRule(String id){if(id==null||!store.remove(id))return result(HudVisibilityResultCode.NOT_FOUND,"Rule was not found.");record(HudVisibilityEventType.RULE_REMOVED,id,"Rule removed.");return result(HudVisibilityResultCode.REMOVED,"Rule removed.");}
    public synchronized HudVisibilityDecision evaluate(boolean enabled,HudVisibilityContext context){HudVisibilityDecision d=engine.evaluate(enabled,context,store.list());record(HudVisibilityEventType.EVALUATED,d.getMatchedRuleId(),d.getCode().name());return d;}
    public synchronized HudVisibilitySnapshot snapshot(boolean enabled,String category,String style){return new HudVisibilitySnapshot(new HudVisibilitySettings(enabled,category,style),store.list(),events);}
    private HudVisibilityResult reject(String m){record(HudVisibilityEventType.REJECTED,null,m);return result(HudVisibilityResultCode.INVALID_RULE,m);} private HudVisibilityResult result(HudVisibilityResultCode c,String m){return new HudVisibilityResult(c,m);}
    private void record(HudVisibilityEventType t,String s,String m){events.add(new HudVisibilityEvent(t,s,m,System.currentTimeMillis()));while(events.size()>100)events.remove(0);}
}
