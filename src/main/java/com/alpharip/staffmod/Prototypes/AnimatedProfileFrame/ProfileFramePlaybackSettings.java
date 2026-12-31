package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** Local playback preferences matching the original 0.25-3.0 speed range. */
public final class ProfileFramePlaybackSettings {
    private float speed = 1.0f;

    public synchronized float getSpeed() { return speed; }

    public synchronized void setSpeed(float speed) {
        this.speed = ProfileFrameValidator.requireSpeed(speed);
    }
}
