package com.alpharip.staffmod.airmovementanalyzer;

public final class AirMovementQuery {
    private final Double minimum,maximum; private final Long fromTimestamp,toTimestamp; private final Integer limit;
    public AirMovementQuery(Double minimum,Double maximum,Long fromTimestamp,Long toTimestamp,Integer limit){this.minimum=minimum;this.maximum=maximum;this.fromTimestamp=fromTimestamp;this.toTimestamp=toTimestamp;this.limit=limit;}
    public Double getMinimum(){return minimum;} public Double getMaximum(){return maximum;} public Long getFromTimestamp(){return fromTimestamp;} public Long getToTimestamp(){return toTimestamp;} public Integer getLimit(){return limit;}
}
