package com.alpharip.staffmod.Prototypes.CameraPaths;

public final class CameraPathRecorder {
 private final int maximumPoints;private CameraPath path;private CameraPathRecorderState state=CameraPathRecorderState.IDLE;
 public CameraPathRecorder(int maximumPoints){if(maximumPoints<2)throw new IllegalArgumentException("At least two points required.");this.maximumPoints=maximumPoints;}
 public synchronized void start(String name){if(state==CameraPathRecorderState.RECORDING||state==CameraPathRecorderState.PAUSED)throw new IllegalStateException("Recording active.");path=new CameraPath(name);state=CameraPathRecorderState.RECORDING;}
 public synchronized boolean record(CameraPathPoint p){if(state!=CameraPathRecorderState.RECORDING||p==null||path.getPointCount()>=maximumPoints)return false;path.addPoint(p);return true;}
 public synchronized void pause(){require(CameraPathRecorderState.RECORDING);state=CameraPathRecorderState.PAUSED;}
 public synchronized void resume(){require(CameraPathRecorderState.PAUSED);state=CameraPathRecorderState.RECORDING;}
 public synchronized CameraPath complete(){if(state!=CameraPathRecorderState.RECORDING&&state!=CameraPathRecorderState.PAUSED)throw new IllegalStateException("No active recording.");state=CameraPathRecorderState.COMPLETED;return path.copy();}
 public synchronized void discard(){path=null;state=CameraPathRecorderState.DISCARDED;}
 public synchronized CameraPath getCurrentPath(){return path==null?null:path.copy();}public synchronized CameraPathRecorderState getState(){return state;}
 private void require(CameraPathRecorderState expected){if(state!=expected)throw new IllegalStateException("Unexpected recording state.");}
}