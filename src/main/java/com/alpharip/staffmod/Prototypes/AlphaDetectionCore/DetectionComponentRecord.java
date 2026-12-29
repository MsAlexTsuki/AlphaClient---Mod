package com.alpharip.staffmod.alphadetectioncore;

public final class DetectionComponentRecord { private final DetectionComponent component; private DetectionComponentState state; public DetectionComponentRecord(DetectionComponent c,DetectionComponentState s){component=c;state=s;} public DetectionComponent getComponent(){return component;} public DetectionComponentDescriptor getDescriptor(){return component.getDescriptor();} public synchronized DetectionComponentState getState(){return state;} public synchronized void setState(DetectionComponentState s){state=s;} }
