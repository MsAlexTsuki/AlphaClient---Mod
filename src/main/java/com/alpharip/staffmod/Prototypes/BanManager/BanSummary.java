package com.alpharip.staffmod.Prototypes.BanManager;

/** Aggregate counts for the supplied snapshot. */
public final class BanSummary {
    private final int total,active,revoked,expired,permanent;
    public BanSummary(BanSnapshot snapshot){
        int a=0,r=0,e=0,p=0; for(BanRecord record:snapshot.getRecords()){
            if(record.getStatus()==BanRecordStatus.ACTIVE)a++; else if(record.getStatus()==BanRecordStatus.REVOKED)r++; else if(record.getStatus()==BanRecordStatus.EXPIRED)e++;
            if(record.isPermanent())p++;
        } total=snapshot.getRecords().size();active=a;revoked=r;expired=e;permanent=p;
    }
    public int getTotal(){return total;} public int getActive(){return active;} public int getRevoked(){return revoked;}
    public int getExpired(){return expired;} public int getPermanent(){return permanent;}
}
