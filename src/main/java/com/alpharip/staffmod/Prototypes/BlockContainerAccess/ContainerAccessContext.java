package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessContext {
    private final ContainerAccessSubject subject;
    private final ContainerAccessTarget target;
    private final ContainerAccessAction action;
    private final long timestamp, tick;
    public ContainerAccessContext(ContainerAccessSubject s, ContainerAccessTarget t, ContainerAccessAction a, long timestamp, long tick) {
        subject=s;
        target=t;
        action=a;
        this.timestamp=timestamp;
        this.tick=tick;
    }
    public ContainerAccessSubject getSubject() {
        return subject;
    }
    public ContainerAccessTarget getTarget() {
        return target;
    }
    public ContainerAccessAction getAction() {
        return action;
    }
    public long getTimestamp() {
        return timestamp;
    }
    public long getTick() {
        return tick;
    }
    public boolean isValid() {
        return subject!=null&&target!=null&&action!=null&&!subject.getId().isEmpty()&&!target.getId().isEmpty()&&!target.getType().isEmpty();
    }
}
