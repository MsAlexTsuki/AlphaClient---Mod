package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessStatistics {
    private final int allowed, denied;
    private final Map<String, Integer>actions;
    public ContainerAccessStatistics(List<ContainerAccessAuditEntry>entries) {
        int a=0, d=0;
        Map<String, Integer>m=new LinkedHashMap<String, Integer>();
        if(entries!=null)for(ContainerAccessAuditEntry e:entries) {
            if(e.getDecision()==ContainerAccessDecision.ALLOW)a++;
            else if(e.getDecision()==ContainerAccessDecision.DENY)d++;
            String k=e.getAction().name();
            m.put(k, m.containsKey(k)?m.get(k)+1:1);
        }
        allowed=a;
        denied=d;
        actions=Collections.unmodifiableMap(m);
    }
    public int getAllowed() {
        return allowed;
    }
    public int getDenied() {
        return denied;
    }
    public Map<String, Integer>getActions() {
        return actions;
    }
}
