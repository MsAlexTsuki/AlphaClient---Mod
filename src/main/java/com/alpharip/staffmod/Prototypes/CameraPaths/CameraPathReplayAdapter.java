package com.alpharip.staffmod.Prototypes.CameraPaths;

import com.alpharip.staffmod.Prototypes.AlphaModules.AlphaReplayCore.ReplayEvent;
import com.alpharip.staffmod.Prototypes.AlphaModules.AlphaReplayCore.ReplayEventType;
import com.alpharip.staffmod.Prototypes.AlphaModules.AlphaReplayCore.ReplayMarker;
import com.alpharip.staffmod.Prototypes.AlphaModules.AlphaReplayCore.ReplaySession;

/** Exports keyframes into the existing replay session as custom events and markers. */
public final class CameraPathReplayAdapter {
    public int appendToReplay(CameraPath path, ReplaySession replay, long offset) {
        return appendToReplay(path, replay, offset, CameraPathSettings.defaults());
    }

    public int appendToReplay(CameraPath path, ReplaySession replay, long offset, CameraPathSettings settings) {
        if (path == null || replay == null || settings == null || offset < 0L) {
            throw new IllegalArgumentException("Path, replay, settings, and valid offset are required.");
        }
        if (path.getPointCount() < 2) {
            throw new IllegalArgumentException("At least two points are required.");
        }

        CameraPathTimeline timeline = new CameraPathTimeline(path, settings);
        int sequence = 0;
        for (CameraPathPoint point : path.getPoints()) {
            long relativeTime;
            if (sequence < timeline.getEntries().size()) {
                relativeTime = timeline.getEntries().get(sequence).getStart();
            } else {
                relativeTime = timeline.getDurationMillis() - point.getHoldMillis();
            }
            if (Long.MAX_VALUE - offset < relativeTime) {
                throw new IllegalArgumentException("Replay timestamp overflow.");
            }
            long timestamp = offset + relativeTime;
            String payload = point.getX() + "," + point.getY() + "," + point.getZ() + ","
                    + point.getYaw() + "," + point.getPitch() + "," + point.getHoldMillis();
            replay.addEvent(new ReplayEvent(sequence, timestamp, ReplayEventType.CUSTOM,
                    "camera-path:" + path.getId(), payload));
            replay.addMarker(new ReplayMarker(path.getId() + "-camera-" + sequence, timestamp,
                    "Camera path " + path.getName(), "Camera keyframe " + sequence));
            sequence++;
        }
        return sequence;
    }
}