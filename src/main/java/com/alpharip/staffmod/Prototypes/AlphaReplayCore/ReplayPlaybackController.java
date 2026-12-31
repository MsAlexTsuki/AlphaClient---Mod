package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

public final class ReplayPlaybackController {
    private ReplaySession session;
    private ReplayPlaybackState state = ReplayPlaybackState.EMPTY;
    private long positionMillis;
    private double speed = 1.0D;

    public synchronized void load(ReplaySession session) {
        if (session == null) throw new IllegalArgumentException("session");
        this.session = session; this.positionMillis = 0L; this.state = ReplayPlaybackState.READY;
    }
    public synchronized void play() {
        if (session == null) return;
        if (positionMillis >= session.getDurationMillis()) positionMillis = 0L;
        state = ReplayPlaybackState.PLAYING;
    }
    public synchronized void pause() { if (state == ReplayPlaybackState.PLAYING) state = ReplayPlaybackState.PAUSED; }
    public synchronized void stop() { if (session != null) { positionMillis = 0L; state = ReplayPlaybackState.READY; } }
    public synchronized void seek(long positionMillis) {
        if (session == null) return;
        this.positionMillis = Math.max(0L, Math.min(positionMillis, session.getDurationMillis()));
        if (this.positionMillis >= session.getDurationMillis()) state = ReplayPlaybackState.ENDED;
        else if (state == ReplayPlaybackState.ENDED) state = ReplayPlaybackState.PAUSED;
    }
    public synchronized void advance(long elapsedMillis) {
        if (state != ReplayPlaybackState.PLAYING || session == null || elapsedMillis <= 0L) return;
        positionMillis += Math.max(1L, (long)(elapsedMillis * speed));
        if (positionMillis >= session.getDurationMillis()) {
            positionMillis = session.getDurationMillis(); state = ReplayPlaybackState.ENDED;
        }
    }
    public synchronized void setSpeed(double speed) {
        if (Double.isNaN(speed) || Double.isInfinite(speed) || speed < 0.1D || speed > 8.0D) throw new IllegalArgumentException("Speed must be between 0.1x and 8x");
        this.speed = speed;
    }
    public synchronized ReplayPlaybackState getState() { return state; }
    public synchronized long getPositionMillis() { return positionMillis; }
    public synchronized double getSpeed() { return speed; }
    public synchronized ReplaySession getSession() { return session; }
}
