package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRateLimiter {
    private final long interval;
    private final java.util.Map<String, Long> last=new java.util.HashMap<String, Long>();
    public InteractionRateLimiter(long ms) {
        if(ms<0)throw new IllegalArgumentException();
        interval=ms;
    }
    public synchronized boolean allow(InteractionContext c) {
        String k=c.getActor().getId()+":"+c.getTarget().getWorld()+":"+c.getTarget().getX()+":"+c.getTarget().getY()+":"+c.getTarget().getZ()+":"+c.getAction();
        Long p=last.get(k);
        if(p!=null&&c.getTimestamp()-p.longValue()<interval)return false;
        last.put(k, c.getTimestamp());
        return true;
    }
    public synchronized void clear() {
        last.clear();
    }
}
