package com.alpharip.staffmod.Prototypes.AlphaReplayCore;
import java.util.List;
public final class ReplayManager {
 private final ReplayStorage storage;private final ReplayRecorder recorder;private final ReplayPlaybackService playback;private final ReplayValidator validator=new ReplayValidator();
 public ReplayManager(){this(new InMemoryReplayStorage(),new SystemReplayClock(),ReplaySettings.defaults());}
 public ReplayManager(ReplayStorage s,ReplayClock c,ReplaySettings settings){if(s==null)throw new IllegalArgumentException("storage");storage=s;recorder=new ReplayRecorder(s,c,settings);playback=new ReplayPlaybackService();}
 public ReplayRecorder getRecorder(){return recorder;}public ReplayPlaybackService getPlayback(){return playback;}public List<ReplaySession> getSessions(){return storage.list();}public ReplaySession getSession(String id){return storage.find(id);}public boolean deleteSession(String id){return storage.delete(id);}
 public void loadForPlayback(String id){ReplaySession s=storage.find(id);if(s==null)throw new IllegalArgumentException("Replay not found: "+id);validator.requireValidSession(s);playback.load(s);}
 public ReplaySnapshot snapshot(){return new ReplaySnapshot(storage.list(),recorder.getState(),playback.getController().getState());}
}
