package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Local prototype facade for animated profile-frame selection.
 * Keeps the original idea's public constants and frame/speed accessors.
 */
public final class AnimatedProfileFrame {
    public static final String FEATURE_NAME = "Animated Profile Frame";
    public static final String CATEGORY = "Donator Alpha+";
    public static final String STATUS = "NEW";

    private final ProfileFrameCatalog catalog = new ProfileFrameCatalog();
    private final ProfileFrameSelection selection = new ProfileFrameSelection();
    private final ProfileFramePlaybackSettings settings = new ProfileFramePlaybackSettings();
    private final ProfileFramePlaybackController playback =
            new ProfileFramePlaybackController(new SystemProfileFrameClock());

    public String getFrame() {
        return selection.getAnimationId() == null ? "none" : selection.getAnimationId();
    }

    public void setFrame(String frame) {
        selection.select(frame);
        playback.stop();
    }

    public float getSpeed() {
        return settings.getSpeed();
    }

    public void setSpeed(float speed) {
        settings.setSpeed(speed);
        playback.setSpeed(speed);
    }

    public ProfileFrameCatalog getCatalog() {
        return catalog;
    }

    public ProfileFrameSelection getSelection() {
        return selection;
    }

    public ProfileFramePlaybackSettings getSettings() {
        return settings;
    }

    public ProfileFramePlaybackController getPlayback() {
        return playback;
    }

    public ProfileFramePlaybackSnapshot startSelectedAnimation() {
        ProfileFrameAnimation animation = catalog.get(selection.getAnimationId());
        if (animation == null) {
            throw new IllegalStateException("Selected animation is not registered");
        }
        playback.setSpeed(settings.getSpeed());
        return playback.start(animation);
    }

    public ProfileFramePlaybackSnapshot updatePlayback() {
        return playback.update();
    }

    public List<String> getRegisteredAnimationIds() {
        return Collections.unmodifiableList(new ArrayList<String>(catalog.getAnimationIds()));
    }
}
