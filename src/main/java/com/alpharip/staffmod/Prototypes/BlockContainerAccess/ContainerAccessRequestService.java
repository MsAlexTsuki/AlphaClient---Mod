package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.*;

public final class ContainerAccessRequestService {
 private final Map<String,ContainerAccessRequest> requests=new LinkedHashMap<String,ContainerAccessRequest>();
 private final Map<String,ContainerAccessRequestStatus> states=new HashMap<String,ContainerAccessRequestStatus>();
 private final ContainerAccessPermission permission;
 public ContainerAccessRequestService(ContainerAccessPermission permission){this.permission=permission==null?new DenyByDefaultContainerAccessPermission():permission;}
 public synchronized boolean submit(ContainerAccessRequest request){
  if(request==null||request.getId().isEmpty()||request.getRequester().isEmpty()||request.getContainer().isEmpty()||request.getAction()==null||requests.containsKey(request.getId()))return false;
  requests.put(request.getId(),request);states.put(request.getId(),ContainerAccessRequestStatus.PENDING);return true;
 }
 public synchronized boolean decide(String actorId,String requestId,ContainerAccessRequestStatus status){
  if(permission==null||!permission.canManage(actorId)||!requests.containsKey(requestId)||states.get(requestId)!=ContainerAccessRequestStatus.PENDING||status==null||status==ContainerAccessRequestStatus.PENDING)return false;
  states.put(requestId,status);return true;
 }
 public synchronized ContainerAccessRequestStatus status(String id){return states.get(id);}
 public synchronized List<ContainerAccessRequest> pending(){List<ContainerAccessRequest>result=new ArrayList<ContainerAccessRequest>();for(ContainerAccessRequest request:requests.values())if(states.get(request.getId())==ContainerAccessRequestStatus.PENDING)result.add(request);return Collections.unmodifiableList(result);}
}