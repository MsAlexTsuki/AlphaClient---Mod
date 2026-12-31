package com.alpharip.staffmod.Prototypes.AlphaServerCore.service;
import com.alpharip.staffmod.Prototypes.AlphaServerCore.registry.ServerRegistry;import com.alpharip.staffmod.Prototypes.AlphaServerCore.registry.ServerSelectionState;
public final class ServerSelectionController {
 private final ServerRegistry registry;private final ServerSelectionState state;
 public ServerSelectionController(ServerRegistry registry,ServerSelectionState state){this.registry=registry;this.state=state;}
 public boolean select(String id){if(id==null||registry.get(id)==null)return false;state.select(id);return true;}
 public void clear(){state.clear();}
 public void clearIfRemoved(String id){if(state.isSelected(id))state.clear();}
 public String getSelectedServerId(){return state.getSelectedServerId();}
}
