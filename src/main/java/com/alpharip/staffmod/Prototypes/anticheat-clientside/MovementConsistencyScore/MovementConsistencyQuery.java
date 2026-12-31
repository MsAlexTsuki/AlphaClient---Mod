package com.alpharip.staffmod.staffops.ideas;

/** Optional inclusive numeric range and sign criteria. */
public final class MovementConsistencyQuery {
    public enum Sign { ANY, NEGATIVE, ZERO, POSITIVE }
    private final Double minimum,maximum;
    private final Sign sign;
    public MovementConsistencyQuery(Double minimum,Double maximum,Sign sign){
        this.minimum=minimum;this.maximum=maximum;this.sign=sign==null?Sign.ANY:sign;
    }
    public Double getMinimum(){return minimum;} public Double getMaximum(){return maximum;}
    public Sign getSign(){return sign;}
}
