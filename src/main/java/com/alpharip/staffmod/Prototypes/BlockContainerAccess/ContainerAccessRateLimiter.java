package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessRateLimiter {
    private final Map<String, Long>last=new HashMap<String, Long>();
    public synchronized boolean allow(ContainerAccessContext c, long interval) {
        if(c==null||!c.isValid()||interval<=0)return true;
        String k=c.getSubject().getId()+"|"+c.getTarget().getId()+"|"+c.getAction();
        Long old=last.get(k);
        long now=c.getTimestamp();
        if(old!=null&&now>=old&&now-old<interval)return false;
        last.put(k, now);
        return true;
    }
    public synchronized void clear() {
        last.clear();
    }
}
