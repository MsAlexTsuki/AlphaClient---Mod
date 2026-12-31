package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public interface ContainerAccessEventAdapter {
    ContainerAccessContext toContext(Object gameEvent);
    void cancel(Object gameEvent, String explanation);
}
