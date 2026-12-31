package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRateLimiter {
    private final long interval;
    private final java.util.Map<String, Long> last=new java.util.HashMap<String, Long>();
    public DropRateLimiter(long ms) {
        if(ms<0)throw new IllegalArgumentException();
        interval=ms;
    }
    public synchronized boolean allow(DropContext c) {
        String k=c.getActor().getId()+":"+c.getItem().getItemId()+":"+c.getAction();
        Long p=last.get(k);
        if(p!=null&&c.getTimestamp()-p.longValue()<interval)return false;
        last.put(k, c.getTimestamp());
        return true;
    }
    public synchronized void clear() {
        last.clear();
    }
}
