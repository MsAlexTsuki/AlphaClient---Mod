package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRuleValidator {
    public AttackRuleValidation validate(AttackRestrictionRule r) {
        List<String>e=new ArrayList<String>();
        if(r==null)e.add("Rule is required.");
        else {
            if(r.getId()==null||r.getId().trim().isEmpty())e.add("Rule ID is required.");
            if(r.getDecision()==null)e.add("Decision is required.");
            if(r.getReason()==null||r.getReason().trim().isEmpty())e.add("Reason is required.");
        }
        return new AttackRuleValidation(e);
    }
}
