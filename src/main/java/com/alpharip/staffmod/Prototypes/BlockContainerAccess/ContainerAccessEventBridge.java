package com.alpharip.staffmod.prototypes.blockcontaineraccess;

public final class ContainerAccessEventBridge {private final ContainerAccessService service;private final ContainerAccessEventAdapter adapter;public ContainerAccessEventBridge(ContainerAccessService s,ContainerAccessEventAdapter a){service=s;adapter=a;}public ContainerAccessResult handle(Object event){if(service==null||adapter==null)return null;ContainerAccessResult r=service.evaluate(adapter.toContext(event));if(r!=null&&!r.isAllowed())adapter.cancel(event,r.getEvaluation().getMessage());return r;}}
