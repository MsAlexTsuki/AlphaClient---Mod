package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRuleBuilder {
    private String id="";
    private int priority;
    private boolean enabled=true, attackerPlayer, targetPlayer;
    private AttackDecision decision=AttackDecision.BLOCK;
    private String reason="Blocked by restriction rule";
    private Set<String> attackers=new HashSet<String>(), targets=new HashSet<String>(), worlds=new HashSet<String>(), sources=new HashSet<String>();
    private Set<AttackType> types=new HashSet<AttackType>();
    public AttackRuleBuilder id(String v) {
        id=v;
        return this;
    }
    public AttackRuleBuilder priority(int v) {
        priority=v;
        return this;
    }
    public AttackRuleBuilder enabled(boolean v) {
        enabled=v;
        return this;
    }
    public AttackRuleBuilder decision(AttackDecision v) {
        decision=v;
        return this;
    }
    public AttackRuleBuilder reason(String v) {
        reason=v;
        return this;
    }
    public AttackRuleBuilder attacker(String v) {
        attackers.add(v);
        return this;
    }
    public AttackRuleBuilder target(String v) {
        targets.add(v);
        return this;
    }
    public AttackRuleBuilder world(String v) {
        worlds.add(v);
        return this;
    }
    public AttackRuleBuilder source(String v) {
        sources.add(v);
        return this;
    }
    public AttackRuleBuilder type(AttackType v) {
        types.add(v);
        return this;
    }
    public AttackRuleBuilder attackerMustBePlayer() {
        attackerPlayer=true;
        return this;
    }
    public AttackRuleBuilder targetMustBePlayer() {
        targetPlayer=true;
        return this;
    }
    public AttackRule build() {
        return new AttackRule(id, priority, enabled, decision, reason, attackers, targets, worlds, sources, types, attackerPlayer, targetPlayer);
    }
}
