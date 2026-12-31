package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** Rotation change between two chronological samples from the same source. */
public final class AimRotationDelta {
    private final long durationMillis;
    private final double yawDelta;
    private final double pitchDelta;
    private final double yawDegreesPerSecond;
    private final double pitchDegreesPerSecond;
    private final double angularSpeed;

    private AimRotationDelta(long durationMillis, double yawDelta, double pitchDelta,
                              double yawRate, double pitchRate, double angularSpeed) {
        this.durationMillis = durationMillis; this.yawDelta = yawDelta; this.pitchDelta = pitchDelta;
        this.yawDegreesPerSecond = yawRate; this.pitchDegreesPerSecond = pitchRate;
        this.angularSpeed = angularSpeed;
    }
    public static AimRotationDelta between(AimSample previous, AimSample current) {
        if (previous == null || current == null
                || previous.getSourceId() == null || current.getSourceId() == null
                || !previous.getSourceId().equals(current.getSourceId())) return null;
        long duration = current.getTimestampMillis() - previous.getTimestampMillis();
        if (duration <= 0L) return null;
        double yaw = shortestYawDelta(current.getYaw() - previous.getYaw());
        double pitch = current.getPitch() - previous.getPitch();
        double seconds = duration / 1000.0D;
        double yawRate = yaw / seconds, pitchRate = pitch / seconds;
        return new AimRotationDelta(duration, yaw, pitch, yawRate, pitchRate,
                Math.sqrt(yawRate * yawRate + pitchRate * pitchRate));
    }
    private static double shortestYawDelta(double delta) {
        delta %= 360.0D;
        if (delta > 180.0D) delta -= 360.0D;
        if (delta < -180.0D) delta += 360.0D;
        return delta;
    }
    public long getDurationMillis() { return durationMillis; }
    public double getYawDelta() { return yawDelta; }
    public double getPitchDelta() { return pitchDelta; }
    public double getYawDegreesPerSecond() { return yawDegreesPerSecond; }
    public double getPitchDegreesPerSecond() { return pitchDegreesPerSecond; }
    public double getAngularSpeed() { return angularSpeed; }
}