package com.alpharip.staffmod.Prototypes.AlphaServerCore.registry;
public final class ServerSelectionState {
 private String selectedServerId;
 public synchronized String getSelectedServerId(){return selectedServerId;}
 public synchronized void select(String id){selectedServerId=id;}
 public synchronized void clear(){selectedServerId=null;}
 public synchronized boolean isSelected(String id){return id!=null&&id.equals(selectedServerId);}
}
