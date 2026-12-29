package com.alpharip.staffmod.attacktiminganalyzer;
public final class AttackTimingSample {
    private final long sequence,value,timestamp;
    public AttackTimingSample(long sequence,long value,long timestamp){this.sequence=sequence;this.value=value;this.timestamp=timestamp;}
    public long getSequence(){return sequence;}
    public long getValue(){return value;}
    public long getTimestamp(){return timestamp;}
}
