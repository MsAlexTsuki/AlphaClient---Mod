package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory registry of animation sequences; it does not load image assets. */
public final class ProfileFrameCatalog {
    private final Map<String, ProfileFrameAnimation> animations =
            new LinkedHashMap<String, ProfileFrameAnimation>();

    public synchronized void register(ProfileFrameAnimation animation) {
        if (animation == null) throw new IllegalArgumentException("animation is required");
        animations.put(animation.getId(), animation);
    }

    public synchronized ProfileFrameAnimation get(String id) {
        return id == null ? null : animations.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && animations.remove(id) != null;
    }

    public synchronized List<String> getAnimationIds() {
        return Collections.unmodifiableList(
                new ArrayList<String>(animations.keySet()));
    }

    public synchronized int size() { return animations.size(); }
    public synchronized void clear() { animations.clear(); }
}
