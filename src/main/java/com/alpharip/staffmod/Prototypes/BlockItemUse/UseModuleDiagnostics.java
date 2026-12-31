package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseModuleDiagnostics {
    public java.util.List<String> inspect(UseModule m) {
        java.util.List<String> e=new java.util.ArrayList<String>();
        if(m==null) {
            e.add("Module missing");
            return e;
        }
        e.addAll(new UseDiagnostics().inspect(UseDefaults.settings(), m.getRules(), null));
        return java.util.Collections.unmodifiableList(e);
    }
}
