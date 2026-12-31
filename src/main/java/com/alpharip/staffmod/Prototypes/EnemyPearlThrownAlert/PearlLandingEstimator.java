package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class PearlLandingEstimator {
    private final double previewSeconds;
    public PearlLandingEstimator(double previewSeconds) { this.previewSeconds = Math.max(0.0, previewSeconds); }
    public PearlLandingEstimate estimate(PearlThrowDetection d) {
        if (d == null) return new PearlLandingEstimate(0,0,0,false);
        return new PearlLandingEstimate(d.getX()+d.getMotionX()*previewSeconds,
                d.getY()+d.getMotionY()*previewSeconds,
                d.getZ()+d.getMotionZ()*previewSeconds,true);
    }
}
