package com.alpharip.staffmod.Prototypes.AlphaControlCenter;

import java.util.ArrayList;import java.util.List;import java.util.Map;
public class ControlCenterService {
    private final ControlCenterRegistry registry;private final ControlCenterAuditLog audit;
    public ControlCenterService(ControlCenterRegistry registry,ControlCenterAuditLog audit){if(registry==null||audit==null)throw new IllegalArgumentException("Dependencies required.");this.registry=registry;this.audit=audit;}
    public synchronized ControlCenterResult setEnabled(String actor,String moduleId,boolean enabled,ControlCenterAccessPolicy policy){
        ControlCenterModule m=registry.get(moduleId);ControlCenterAction action=enabled?ControlCenterAction.ENABLE:ControlCenterAction.DISABLE;
        if(m==null)return record(actor,moduleId,action,"Unknown module.",false);
        if(policy==null||!policy.hasPermission(actor,ControlCenterPermission.TOGGLE,moduleId))return record(actor,moduleId,action,"Permission denied.",false);
        if(!m.isAvailable())return record(actor,moduleId,action,"Module is unavailable.",false);
        m.setEnabled(enabled);return record(actor,moduleId,action,enabled?"Enabled module.":"Disabled module.",true);
    }
    public synchronized List<ControlCenterModuleSnapshot> search(ControlCenterSearchQuery query){
        ControlCenterSearchQuery q=query==null?ControlCenterSearchQuery.all():query;List<ControlCenterModuleSnapshot> out=new ArrayList<ControlCenterModuleSnapshot>();
        for(ControlCenterModule m:registry.all())if(q.matches(m))out.add(new ControlCenterModuleSnapshot(m));return out;
    }
    public synchronized ControlCenterSnapshot snapshot(){return new ControlCenterSnapshot(registry.all());}
    public synchronized ControlCenterResult applyPreset(String actor,ControlCenterPreset preset,ControlCenterAccessPolicy policy){
        if(preset==null)return ControlCenterResult.failure("Preset is required.");
        if(policy==null||!policy.hasPermission(actor,ControlCenterPermission.MANAGE_PRESETS,null))return record(actor,preset.getId(),ControlCenterAction.PRESET_APPLIED,"Permission denied.",false);
        for(Map.Entry<String,Boolean> e:preset.getStates().entrySet()){
            ControlCenterModule m=registry.get(e.getKey());if(m==null||!m.isAvailable())return record(actor,e.getKey(),ControlCenterAction.PRESET_APPLIED,"Preset references missing or unavailable module.",false);
            if(!policy.hasPermission(actor,ControlCenterPermission.TOGGLE,e.getKey()))return record(actor,e.getKey(),ControlCenterAction.PRESET_APPLIED,"Toggle permission denied.",false);
        }
        for(Map.Entry<String,Boolean> e:preset.getStates().entrySet())registry.get(e.getKey()).setEnabled(e.getValue());
        return record(actor,preset.getId(),ControlCenterAction.PRESET_APPLIED,"Applied preset "+preset.getName()+".",true);
    }
    private ControlCenterResult record(String actor,String module,ControlCenterAction action,String detail,boolean success){
        audit.add(new ControlCenterAuditEntry(actor,module,action,detail,success));
        return success?ControlCenterResult.success(detail):ControlCenterResult.failure(detail);
    }
}
