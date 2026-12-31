package com.alpharip.staffmod.airmovementanalyzer;

/** One finite raw numeric observation. Its unit and meaning remain caller-defined. */
public final class AirMovementObservation {
    private final long sequence,timestamp; private final double value;
    public AirMovementObservation(long sequence,long timestamp,double value){this.sequence=sequence;this.timestamp=timestamp;this.value=value;}
    public long getSequence(){return sequence;} public long getTimestamp(){return timestamp;} public double getValue(){return value;}
}
