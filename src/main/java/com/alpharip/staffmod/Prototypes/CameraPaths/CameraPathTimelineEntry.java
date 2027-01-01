package com.alpharip.staffmod.Prototypes.CameraPaths;

public final class CameraPathTimelineEntry {
 private final int segment;private final long start,movement,hold;
 public CameraPathTimelineEntry(int segment,long start,long movement,long hold){if(segment<0||start<0||movement<1||hold<0)throw new IllegalArgumentException("Invalid timeline entry.");this.segment=segment;this.start=start;this.movement=movement;this.hold=hold;}
 public int getSegment(){return segment;}public long getStart(){return start;}public long getMovement(){return movement;}public long getHold(){return hold;}public long getEnd(){return start+movement+hold;}
}