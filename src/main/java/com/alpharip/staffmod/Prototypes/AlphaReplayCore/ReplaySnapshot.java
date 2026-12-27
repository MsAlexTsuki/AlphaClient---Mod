package com.alpharip.staffmod.Prototypes.AlphaReplayCore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class ReplaySnapshot {
 private final List<ReplaySession> sessions;private final ReplayRecorderState recorderState;private final ReplayPlaybackState playbackState;
 public ReplaySnapshot(List<ReplaySession>s,ReplayRecorderState r,ReplayPlaybackState p){sessions=Collections.unmodifiableList(new ArrayList<ReplaySession>(s));recorderState=r;playbackState=p;}
 public List<ReplaySession> getSessions(){return sessions;}public ReplayRecorderState getRecorderState(){return recorderState;}public ReplayPlaybackState getPlaybackState(){return playbackState;}
}
