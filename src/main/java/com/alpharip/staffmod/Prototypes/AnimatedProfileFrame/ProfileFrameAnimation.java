package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable ordered frame sequence for one selectable profile animation. */
public final class ProfileFrameAnimation {
    private final String id;
    private final List<ProfileFrame> frames;
    private final boolean looping;

    public ProfileFrameAnimation(String id, List<ProfileFrame> frames, boolean looping) {
        ProfileFrameValidator.requireText(id, "id");
        if (frames == null || frames.isEmpty()) {
            throw new IllegalArgumentException("At least one frame is required");
        }
        List<ProfileFrame> copy = new ArrayList<ProfileFrame>(frames);
        for (ProfileFrame frame : copy) {
            if (frame == null) throw new IllegalArgumentException("frames cannot contain null");
        }
        this.id = id.trim();
        this.frames = Collections.unmodifiableList(copy);
        this.looping = looping;
    }

    public String getId() { return id; }
    public List<ProfileFrame> getFrames() { return frames; }
    public boolean isLooping() { return looping; }
    public long getDurationMillis() {
        long total = 0L;
        for (ProfileFrame frame : frames) {
            if (Long.MAX_VALUE - total < frame.getDurationMillis()) {
                throw new IllegalStateException("Animation duration overflow");
            }
            total += frame.getDurationMillis();
        }
        return total;
    }
}
