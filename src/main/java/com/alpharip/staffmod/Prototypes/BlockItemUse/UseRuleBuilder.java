package com.alpharip.staffmod.prototypes.blockitemuse;

/** Fluent builder for immutable item-use restriction rules. */
public final class UseRuleBuilder {
    private final String id;
    private final String name;
    private String actor;
    private String group;
    private String item;
    private String world;
    private String dimension;
    private String region;
    private String target;
    private String reason;
    private UseItemCategory category;
    private UseGameMode mode;
    private UseAction action;
    private UseHand hand;
    private UsePhase phase;
    private UseTargetType targetType;
    private UseDecision decision = UseDecision.DENY;
    private int minimumAmount = 1;
    private int maximumAmount = Integer.MAX_VALUE;
    private int priority;
    private boolean enabled = true;

    public UseRuleBuilder(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public UseRuleBuilder actor(String value) {
        actor = value;
        return this;
    }

    public UseRuleBuilder group(String value) {
        group = value;
        return this;
    }

    public UseRuleBuilder item(String value) {
        item = value;
        return this;
    }

    public UseRuleBuilder world(String value) {
        world = value;
        return this;
    }

    public UseRuleBuilder dimension(String value) {
        dimension = value;
        return this;
    }

    public UseRuleBuilder region(String value) {
        region = value;
        return this;
    }

    public UseRuleBuilder target(String value) {
        target = value;
        return this;
    }

    public UseRuleBuilder category(UseItemCategory value) {
        category = value;
        return this;
    }

    public UseRuleBuilder mode(UseGameMode value) {
        mode = value;
        return this;
    }

    public UseRuleBuilder action(UseAction value) {
        action = value;
        return this;
    }

    public UseRuleBuilder hand(UseHand value) {
        hand = value;
        return this;
    }

    public UseRuleBuilder phase(UsePhase value) {
        phase = value;
        return this;
    }

    public UseRuleBuilder targetType(UseTargetType value) {
        targetType = value;
        return this;
    }

    public UseRuleBuilder decision(UseDecision value) {
        decision = value;
        return this;
    }

    public UseRuleBuilder amount(int minimum, int maximum) {
        minimumAmount = minimum;
        maximumAmount = maximum;
        return this;
    }

    public UseRuleBuilder priority(int value) {
        priority = value;
        return this;
    }

    public UseRuleBuilder enabled(boolean value) {
        enabled = value;
        return this;
    }

    public UseRuleBuilder reason(String value) {
        reason = value;
        return this;
    }

    public UseRule build() {
        return new UseRule(
                id,
                name,
                actor,
                group,
                item,
                world,
                dimension,
                region,
                target,
                category,
                mode,
                action,
                hand,
                phase,
                targetType,
                decision,
                minimumAmount,
                maximumAmount,
                priority,
                enabled,
                reason);
    }
}
