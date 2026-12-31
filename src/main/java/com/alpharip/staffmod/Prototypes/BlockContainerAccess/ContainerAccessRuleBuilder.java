package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessRuleBuilder {
    private String id="", message="";
    private int priority;
    private boolean enabled=true, ownerOnly;
    private ContainerAccessDecision decision=ContainerAccessDecision.DENY;
    private final Set<ContainerAccessAction>a=new LinkedHashSet<ContainerAccessAction>();
    private final Set<String>p=new LinkedHashSet<String>(), g=new LinkedHashSet<String>(), r=new LinkedHashSet<String>(), t=new LinkedHashSet<String>(), w=new LinkedHashSet<String>(), z=new LinkedHashSet<String>();
    private final Set<Integer>d=new LinkedHashSet<Integer>();
    private static void add(Set<String>s, String v) {
        if(v!=null&&!v.trim().isEmpty())s.add(v.trim());
    }
    public ContainerAccessRuleBuilder id(String v) {
        id=v;
        return this;
    }
    public ContainerAccessRuleBuilder priority(int v) {
        priority=v;
        return this;
    }
    public ContainerAccessRuleBuilder enabled(boolean v) {
        enabled=v;
        return this;
    }
    public ContainerAccessRuleBuilder ownerOnly(boolean v) {
        ownerOnly=v;
        return this;
    }
    public ContainerAccessRuleBuilder decision(ContainerAccessDecision v) {
        decision=v;
        return this;
    }
    public ContainerAccessRuleBuilder message(String v) {
        message=v;
        return this;
    }
    public ContainerAccessRuleBuilder action(ContainerAccessAction v) {
        if(v!=null)a.add(v);
        return this;
    }
    public ContainerAccessRuleBuilder player(String v) {
        add(p, v);
        return this;
    }
    public ContainerAccessRuleBuilder group(String v) {
        add(g, v);
        return this;
    }
    public ContainerAccessRuleBuilder role(String v) {
        add(r, v);
        return this;
    }
    public ContainerAccessRuleBuilder type(String v) {
        add(t, v);
        return this;
    }
    public ContainerAccessRuleBuilder world(String v) {
        add(w, v);
        return this;
    }
    public ContainerAccessRuleBuilder region(String v) {
        add(z, v);
        return this;
    }
    public ContainerAccessRuleBuilder dimension(int v) {
        d.add(v);
        return this;
    }
    public ContainerAccessRule build() {
        return new ContainerAccessRule(id==null?"":id.trim(), priority, enabled, ownerOnly, decision, message==null?"":message.trim(), a, p, g, r, t, w, d, z);
    }
}
