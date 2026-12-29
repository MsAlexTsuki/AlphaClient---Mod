package com.alpharip.staffmod.airmovementanalyzer;

import java.util.List;

/** Compares first and last values only; not a predictive or detection model. */
public final class AirMovementTrendAnalyzer {
    public AirMovementTrend analyze(List<AirMovementObservation> values,double epsilon){if(values==null||values.size()<2||epsilon<0||Double.isNaN(epsilon)||Double.isInfinite(epsilon))return AirMovementTrend.INSUFFICIENT_DATA;double d=values.get(values.size()-1).getValue()-values.get(0).getValue();return d>epsilon?AirMovementTrend.INCREASING:d< -epsilon?AirMovementTrend.DECREASING:AirMovementTrend.FLAT;}
}
