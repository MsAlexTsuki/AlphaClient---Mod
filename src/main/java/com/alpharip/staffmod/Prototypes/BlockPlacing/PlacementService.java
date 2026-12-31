package com.alpharip.staffmod.prototypes.blockplacing;
/** Coordinates enablement, bypass, cooldown, evaluation and outcome-specific audit. */
public final class PlacementService  {
    
     private final PlacementSettings settings;
    private final PlacementEvaluator evaluator;
    private final PlacementPermission permission;
    private final PlacementAuditLog audit;
    private final java.util.Map<String,Long> last=new java.util.HashMap<String,Long>();
    
     public PlacementService(PlacementSettings s,PlacementEvaluator e,PlacementPermission p,PlacementAuditLog a) {
        settings=s;
        evaluator=e;
        permission=p;
        audit=a;

    }
    
     public synchronized PlacementResult evaluate(PlacementContext c) {
        if(!settings.isEnabled())return new PlacementResult(PlacementDecision.ALLOW,null,"Module disabled.");
        if(permission.mayBypass(c.getActor().getId(),c))return new PlacementResult(PlacementDecision.ALLOW,null,"External bypass permission granted.");
        String key=c.getActor().getId()+"|"+c.getItem().getId()+"|"+c.getAction();
        Long old=last.get(key);
        if(settings.getCooldown()>0&&old!=null&&c.getTimestamp()-old.longValue()<settings.getCooldown())return new PlacementResult(PlacementDecision.DENY,null,"Placement cooldown active.");
        last.put(key,Long.valueOf(c.getTimestamp()));
        PlacementResult r=evaluator.evaluate(c,settings.getFallback());
        if((r.getDecision()==PlacementDecision.ALLOW&&settings.auditAllowed())||(r.getDecision()==PlacementDecision.DENY&&settings.auditDenied()))audit.append(new PlacementAuditEntry(c,r));
        return r;

    }
    

}
