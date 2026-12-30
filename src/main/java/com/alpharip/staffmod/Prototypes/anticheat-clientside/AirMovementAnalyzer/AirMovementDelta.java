package com.alpharip.staffmod.airmovementanalyzer;

public final class AirMovementDelta {
    private final long fromSequence,toSequence; private final double difference;
    public AirMovementDelta(long fromSequence,long toSequence,double difference){this.fromSequence=fromSequence;this.toSequence=toSequence;this.difference=difference;}
    public long getFromSequence(){return fromSequence;} public long getToSequence(){return toSequence;} public double getDifference(){return difference;}
}
