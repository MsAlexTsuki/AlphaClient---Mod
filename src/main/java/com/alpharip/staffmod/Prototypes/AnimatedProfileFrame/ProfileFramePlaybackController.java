package com.alpharip.staffmod.Prototypes.AnimatedProfileFrame;

/** Calculates the active animation frame without depending on Minecraft rendering APIs. */
public final class ProfileFramePlaybackController {
    private final ProfileFrameClock clock;
    private ProfileFrameAnimation animation;
    private ProfileFramePlaybackState state = ProfileFramePlaybackState.STOPPED;
    private float speed = 1.0f;
    private long startedAt;
    private long pausedElapsed;
    private ProfileFrameRenderFrame currentFrame;

    public ProfileFramePlaybackController(ProfileFrameClock clock) {
        if (clock == null) throw new IllegalArgumentException("clock is required");
        this.clock = clock;
    }

    public synchronized void setSpeed(float speed) {
        this.speed = ProfileFrameValidator.requireSpeed(speed);
    }

    public synchronized float getSpeed() { return speed; }

    public synchronized ProfileFramePlaybackSnapshot start(ProfileFrameAnimation animation) {
        if (animation == null) throw new IllegalArgumentException("animation is required");
        this.animation = animation;
        this.pausedElapsed = 0L;
        this.startedAt = clock.nowMillis();
        this.state = ProfileFramePlaybackState.PLAYING;
        return update();
    }

    public synchronized ProfileFramePlaybackSnapshot pause() {
        if (state == ProfileFramePlaybackState.PLAYING) {
            pausedElapsed = scaledElapsed(clock.nowMillis() - startedAt);
            state = ProfileFramePlaybackState.PAUSED;
            currentFrame = resolve(pausedElapsed);
        }
        return snapshot();
    }

    public synchronized ProfileFramePlaybackSnapshot resume() {
        if (state == ProfileFramePlaybackState.PAUSED && animation != null) {
            startedAt = clock.nowMillis() - unscaledElapsed(pausedElapsed);
            state = ProfileFramePlaybackState.PLAYING;
        }
        return snapshot();
    }

    public synchronized ProfileFramePlaybackSnapshot stop() {
        state = ProfileFramePlaybackState.STOPPED;
        animation = null;
        currentFrame = null;
        pausedElapsed = 0L;
        return snapshot();
    }

    public synchronized ProfileFramePlaybackSnapshot update() {
        if (state != ProfileFramePlaybackState.PLAYING || animation == null) return snapshot();
        long elapsed = scaledElapsed(clock.nowMillis() - startedAt);
        long duration = animation.getDurationMillis();
        if (!animation.isLooping() && elapsed >= duration) {
            elapsed = duration - 1L;
            state = ProfileFramePlaybackState.COMPLETED;
        }
        currentFrame = resolve(elapsed);
        return snapshot();
    }

    public synchronized ProfileFramePlaybackSnapshot snapshot() {
        return new ProfileFramePlaybackSnapshot(state,
                animation == null ? null : animation.getId(),
                currentFrame,
                animation == null ? 0 : animation.getFrames().size(),
                speed);
    }

    private long scaledElapsed(long elapsed) {
        if (elapsed <= 0L) return 0L;
        double scaled = elapsed * (double) speed;
        return scaled >= Long.MAX_VALUE ? Long.MAX_VALUE : (long) scaled;
    }

    private long unscaledElapsed(long elapsed) {
        return (long) (elapsed / (double) speed);
    }

    private ProfileFrameRenderFrame resolve(long elapsed) {
        long total = animation.getDurationMillis();
        if (animation.isLooping()) elapsed = total == 0L ? 0L : elapsed % total;
        else elapsed = Math.min(elapsed, total - 1L);
        long cursor = elapsed;
        for (int i = 0; i < animation.getFrames().size(); i++) {
            ProfileFrame frame = animation.getFrames().get(i);
            if (cursor < frame.getDurationMillis()) {
                return new ProfileFrameRenderFrame(animation.getId(), frame.getAssetId(),
                        i, cursor, frame.getDurationMillis());
            }
            cursor -= frame.getDurationMillis();
        }
        ProfileFrame last = animation.getFrames().get(animation.getFrames().size() - 1);
        return new ProfileFrameRenderFrame(animation.getId(), last.getAssetId(),
                animation.getFrames().size() - 1, last.getDurationMillis() - 1L,
                last.getDurationMillis());
    }
}
