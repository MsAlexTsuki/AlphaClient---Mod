package com.alpharip.staffmod.Prototypes.BanManager;

import java.util.ArrayList; import java.util.List;
/** Coordinates local record creation, revocation, expiry review, queries and audit events. */
public final class BanManagerService {
    private final BanRepository repository; private final BanAuditLog audit; private final BanManagerSettings settings; private final BanManagerValidator validator=new BanManagerValidator();
    public BanManagerService(BanRepository repository,BanAuditLog audit,BanManagerSettings settings){
        if(repository==null||audit==null||settings==null)throw new IllegalArgumentException("Dependencies are required.");
        this.repository=repository;this.audit=audit;this.settings=settings;
    }
    public synchronized BanManagerResult create(BanRequest request){
        BanManagerValidation v=validator.validate(request);
        if(!v.isValid())return result(false,"INVALID_REQUEST","The request failed validation.",null,v);
        if(repository.find(request.getId())!=null)return result(false,"DUPLICATE_ID","A record with this ID already exists.",null,v);
        if(repository.snapshot().size()>=settings.getMaximumRecords())return result(false,"CAPACITY_REACHED","The configured record limit has been reached.",null,v);
        BanRecord record=new BanRecord(request,BanRecordStatus.ACTIVE,request.getCreatedAtMillis(),request.getActorId(),"");
        repository.save(record);audit.append(new BanAuditEntry(request.getId(),"CREATED",request.getActorId(),request.getReason(),request.getCreatedAtMillis()));
        return result(true,"CREATED","Ban record created locally.",record,v);
    }
    public synchronized BanManagerResult revoke(String id,String actorId,String note,long now){
        BanRecord old=repository.find(id);
        if(old==null)return result(false,"NOT_FOUND","No record exists for this ID.",null,null);
        if(old.getStatus()!=BanRecordStatus.ACTIVE)return result(false,"NOT_ACTIVE","Only active records can be revoked.",old,null);
        if(blank(actorId))return result(false,"ACTOR_REQUIRED","An actor ID is required.",old,null);
        BanRecord next=old.withStatus(BanRecordStatus.REVOKED,now,actorId,note==null?"":note);
        repository.save(next);audit.append(new BanAuditEntry(id,"REVOKED",actorId,note,now));
        return result(true,"REVOKED","Ban record marked as revoked.",next,null);
    }
    /** Marks due temporary records expired; caller supplies the clock and must schedule this operation. */
    public synchronized int expireDue(long now){
        int count=0; for(BanRecord record:repository.snapshot()){
            long expiry=record.getExpiryMillis();
            if(record.getStatus()==BanRecordStatus.ACTIVE&&!record.isPermanent()&&expiry>=0L&&now>=expiry){
                BanRecord next=record.withStatus(BanRecordStatus.EXPIRED,now,"system","Duration elapsed");
                repository.save(next);audit.append(new BanAuditEntry(record.getRequest().getId(),"EXPIRED","system","Duration elapsed",now));count++;
            }
        } return count;
    }
    public synchronized BanSnapshot snapshot(long now){return new BanSnapshot(repository.snapshot(),now);}
    public synchronized List<BanRecord> query(BanQuery query){
        BanQuery q=query==null?BanQuery.all():query; List<BanRecord> out=new ArrayList<BanRecord>();
        for(BanRecord r:repository.snapshot()){
            if(q.getStatus()!=null&&r.getStatus()!=q.getStatus())continue;
            if(!blank(q.getTargetId())&&!q.getTargetId().equals(r.getRequest().getTargetId()))continue;
            if(!blank(q.getActorId())&&!q.getActorId().equals(r.getRequest().getActorId()))continue;
            out.add(r);
        } return java.util.Collections.unmodifiableList(out);
    }
    public synchronized BanSummary summarize(long now){return new BanSummary(snapshot(now));}
    public List<BanAuditEntry> auditSnapshot(){return audit.snapshot();}
    public synchronized void clear(){repository.clear();}
    private BanManagerResult result(boolean ok,String code,String message,BanRecord r,BanManagerValidation v){return new BanManagerResult(ok,code,message,r,v);}
    private boolean blank(String s){return s==null||s.trim().isEmpty();}
}
