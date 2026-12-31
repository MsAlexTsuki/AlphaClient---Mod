package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseCooldownRegistry {
    private final java.util.Map<UseCooldownKey, Long> times=new java.util.HashMap<UseCooldownKey, Long>();
    public synchronized boolean ready(UseContext c, long interval) {
        UseCooldownKey k=new UseCooldownKey(c);
        Long p=times.get(k);
        if(p!=null&&c.getTimestamp()-p.longValue()<interval)return false;
        times.put(k, c.getTimestamp());
        return true;
    }
    public synchronized void clear() {
        times.clear();
    }
}
