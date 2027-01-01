package com.alpharip.staffmod.Prototypes.AlphaServerCore.service;
import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerRecord;import java.util.List;
public final class ServerRecordValidator {
 public void validateNew(ServerRecord candidate,List<ServerRecord> existing){
  if(candidate==null)throw new IllegalArgumentException("server");
  if(existing!=null)for(ServerRecord s:existing)if(s!=null&&!s.getId().equals(candidate.getId())&&s.getAddress().equalsIgnoreCase(candidate.getAddress()))throw new IllegalArgumentException("A server with this address already exists");
 }
}
