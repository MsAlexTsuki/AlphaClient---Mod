package com.alpharip.staffmod.authoritydelegation;
import java.util.Collections;import java.util.LinkedHashSet;import java.util.Set;
public final class DelegationRequest{
 private final String id,delegatorId,delegateId,reason;private final Set<String> scopes;private final long startsAt,expiresAt;
 public DelegationRequest(String i,String d,String g,Set<String>s,String r,long a,long e){id=i;delegatorId=d;delegateId=g;scopes=Collections.unmodifiableSet(new LinkedHashSet<String>(s));reason=r;startsAt=a;expiresAt=e;}
 public String getId(){return id;}public String getDelegatorId(){return delegatorId;}public String getDelegateId(){return delegateId;}public Set<String> getScopes(){return scopes;}public String getReason(){return reason;}public long getStartsAt(){return startsAt;}public long getExpiresAt(){return expiresAt;}
}