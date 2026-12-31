package com.alpharip.staffmod.Prototypes.BlockAttacks;
/** Immutable rule supporting optional attacker/target/world/source and type filters. Empty filters are wildcards. */
import java.util.*;
public final class AttackRule implements AttackRestrictionRule {
    private final String id, reason;
    private final int priority;
    private final boolean enabled, attackerPlayer, targetPlayer;
    private final AttackDecision decision;
    private final Set<String> attackers, targets, worlds, sources;
    private final Set<AttackType> types;
    public AttackRule(String id, int priority, boolean enabled, AttackDecision decision, String reason, Set<String> attackers, Set<String> targets, Set<String> worlds, Set<String> sources, Set<AttackType> types, boolean attackerPlayer, boolean targetPlayer) {
        this.id=id;
        this.priority=priority;
        this.enabled=enabled;
        this.decision=decision;
        this.reason=reason;
        this.attackers=copy(attackers);
        this.targets=copy(targets);
        this.worlds=copy(worlds);
        this.sources=copy(sources);
        this.types=types==null?Collections.<AttackType>emptySet():Collections.unmodifiableSet(new HashSet<AttackType>(types));
        this.attackerPlayer=attackerPlayer;
        this.targetPlayer=targetPlayer;
    }
    private Set<String> copy(Set<String>s) {
        return s==null?Collections.<String>emptySet():Collections.unmodifiableSet(new HashSet<String>(s));
    }
    public String getId() {
        return id;
    }
    public int getPriority() {
        return priority;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public AttackDecision getDecision() {
        return decision;
    }
    public String getReason() {
        return reason;
    }
    public boolean matches(AttackContext c) {
        return c!=null&&(attackers.isEmpty()||attackers.contains(c.attackerId))&&(targets.isEmpty()||targets.contains(c.targetId))&&(worlds.isEmpty()||worlds.contains(c.worldId))&&(sources.isEmpty()||sources.contains(c.sourceId))&&(types.isEmpty()||types.contains(c.type))&&(!attackerPlayer||c.attackerIsPlayer)&&(!targetPlayer||c.targetIsPlayer);
    }
}
