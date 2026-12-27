package com.alpharip.staffmod.Prototypes.AlphaServerCore.model;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class ServerCoreSnapshot {
 private final List<ServerRecord> servers;private final String selectedServerId;
 public ServerCoreSnapshot(List<ServerRecord> servers,String selectedServerId){this.servers=Collections.unmodifiableList(new ArrayList<ServerRecord>(servers));this.selectedServerId=selectedServerId;}
 public List<ServerRecord> getServers(){return servers;}public String getSelectedServerId(){return selectedServerId;}
}
