package com.alpharip.staffmod.prototypes.blockplacing;
/** Fluent rule constructor. */
public final class PlacementRuleBuilder  {
    
     private String id,reason,actor,group,world,region,item,category,mode;
    private Integer dimension,minY,maxY;
    private PlacementAction action;
    private PlacementDecision decision=PlacementDecision.DENY;
    private int priority;
    
     public PlacementRuleBuilder(String id,String reason) {
        this.id=id;
        this.reason=reason;

    }
    
     public PlacementRuleBuilder actor(String v) {
        actor=v;
        return this;

    }
    public PlacementRuleBuilder group(String v) {
        group=v;
        return this;

    }
    public PlacementRuleBuilder world(String v) {
        world=v;
        return this;

    }
    public PlacementRuleBuilder region(String v) {
        region=v;
        return this;

    }
    public PlacementRuleBuilder item(String v) {
        item=v;
        return this;

    }
    public PlacementRuleBuilder category(String v) {
        category=v;
        return this;

    }
    public PlacementRuleBuilder mode(String v) {
        mode=v;
        return this;

    }
    public PlacementRuleBuilder dimension(Integer v) {
        dimension=v;
        return this;

    }
    public PlacementRuleBuilder height(Integer a,Integer b) {
        minY=a;
        maxY=b;
        return this;

    }
    public PlacementRuleBuilder action(PlacementAction v) {
        action=v;
        return this;

    }
    public PlacementRuleBuilder decision(PlacementDecision v) {
        decision=v;
        return this;

    }
    public PlacementRuleBuilder priority(int v) {
        priority=v;
        return this;

    }
    
     public PlacementRule build() {
        return new PlacementRule(id,reason,actor,group,world,region,item,category,mode,dimension,minY,maxY,action,decision,priority);

    }
    

}
