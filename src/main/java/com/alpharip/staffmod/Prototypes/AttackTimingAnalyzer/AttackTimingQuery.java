package com.alpharip.staffmod.attacktiminganalyzer;
public final class AttackTimingQuery {
    private final long from,to;
    public AttackTimingQuery(long fromInclusive,long toInclusive){from=fromInclusive;to=toInclusive;}
    public boolean includes(AttackTimingSample s){return s!=null&&s.getTimestamp()>=from&&s.getTimestamp()<=to;}
}
