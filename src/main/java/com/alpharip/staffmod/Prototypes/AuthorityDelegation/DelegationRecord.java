package com.alpharip.staffmod.authoritydelegation;
import java.util.Collections;import java.util.LinkedHashSet;import java.util.Set;
/** Immutable delegation request and lifecycle record. IDs are opaque, not authenticated identities. */
public final class DelegationRecord {
 private final String id,delegatorId,delegateId,reason;private final Set<String> scopes;private final long createdAt,startsAt,expiresAt,decidedAt;private final DelegationStatus status;
 public DelegationRecord(String i,String d,String g,Set<String>s,String r,long c,long a,long e,long x,DelegationStatus st){id=i;delegatorId=d;delegateId=g;scopes=Collections.unmodifiableSet(new LinkedHashSet<String>(s));reason=r;createdAt=c;startsAt=a;expiresAt=e;decidedAt=x;status=st;}
 public String getId(){return id;}public String getDelegatorId(){return delegatorId;}public String getDelegateId(){return delegateId;}public Set<String> getScopes(){return scopes;}public String getReason(){return reason;}public long getCreatedAt(){return createdAt;}public long getStartsAt(){return startsAt;}public long getExpiresAt(){return expiresAt;}public long getDecidedAt(){return decidedAt;}public DelegationStatus getStatus(){return status;}
 public boolean isActiveAt(long n){return status==DelegationStatus.APPROVED&&n>=startsAt&&n<expiresAt;}
 public DelegationRecord withStatus(DelegationStatus s,long at){return new DelegationRecord(id,delegatorId,delegateId,scopes,reason,createdAt,startsAt,expiresAt,at,s);}
}