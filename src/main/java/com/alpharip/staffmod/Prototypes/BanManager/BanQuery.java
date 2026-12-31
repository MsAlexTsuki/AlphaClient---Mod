package com.alpharip.staffmod.Prototypes.BanManager;

/** Optional exact-match filters for listing records. Null fields mean no filter. */
public final class BanQuery {
    private final BanRecordStatus status; private final String targetId, actorId;
    public BanQuery(BanRecordStatus status,String targetId,String actorId){this.status=status;this.targetId=targetId;this.actorId=actorId;}
    public BanRecordStatus getStatus(){return status;} public String getTargetId(){return targetId;} public String getActorId(){return actorId;}
    public static BanQuery all(){return new BanQuery(null,null,null);}
}
