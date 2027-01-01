package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

public interface ReplayListener {
    void onRecorderStateChanged(ReplayRecorderState state);
    void onEventRecorded(ReplayEvent event);
    void onPlaybackPositionChanged(long positionMillis);
}
