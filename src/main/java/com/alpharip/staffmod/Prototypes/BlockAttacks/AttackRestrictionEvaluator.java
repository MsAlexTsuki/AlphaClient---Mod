package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
/** Evaluates ordered rules using first-match-wins semantics. */
public final class AttackRestrictionEvaluator {
    public AttackRestrictionResult evaluate(AttackContext c, AttackRestrictionSettings s, List<AttackRestrictionRule> rules) {
        if(c==null)return new AttackRestrictionResult(AttackDecision.BLOCK, AttackBlockReason.INVALID_CONTEXT, "", "Missing attack context.", null);
        if(s==null||!s.isEnabled())return new AttackRestrictionResult(AttackDecision.ALLOW, AttackBlockReason.DISABLED, "", "Restrictions disabled.", null);
        for(AttackRestrictionRule r:rules) {
            if(r!=null&&r.isEnabled()&&r.matches(c))return new AttackRestrictionResult(r.getDecision(), AttackBlockReason.RULE_MATCH, r.getId(), r.getReason(), null);
        }
        return new AttackRestrictionResult(s.isDefaultAllow()?AttackDecision.ALLOW:AttackDecision.BLOCK, AttackBlockReason.NO_MATCH, "", s.isDefaultAllow()?"No rule matched; allowed by default.":"No rule matched; blocked by default.", null);
    }
}
