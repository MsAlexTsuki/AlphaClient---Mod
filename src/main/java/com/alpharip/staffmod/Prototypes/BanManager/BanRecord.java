package com.alpharip.staffmod.Prototypes.BanManager;

/** Immutable administrative record with explicit lifecycle metadata. */
public final class BanRecord {
    private final BanRequest request;
    private final BanRecordStatus status;
    private final long updatedAtMillis;
    private final String lastActorId, note;
    public BanRecord(BanRequest request, BanRecordStatus status, long updatedAtMillis, String lastActorId, String note) {
        if (request == null || status == null) throw new IllegalArgumentException("Request and status are required.");
        this.request=request; this.status=status; this.updatedAtMillis=updatedAtMillis; this.lastActorId=lastActorId; this.note=note;
    }
    public BanRequest getRequest(){return request;} public BanRecordStatus getStatus(){return status;}
    public long getUpdatedAtMillis(){return updatedAtMillis;} public String getLastActorId(){return lastActorId;} public String getNote(){return note;}
    public BanRecord withStatus(BanRecordStatus next, long time, String actor, String reason){return new BanRecord(request,next,time,actor,reason);}
    public boolean isPermanent(){return request.getDuration()!=null && request.getDuration().isPermanent();}
    public long getExpiryMillis(){return request.getDuration()==null ? -1L : request.getDuration().expiryFrom(request.getCreatedAtMillis());}
}
