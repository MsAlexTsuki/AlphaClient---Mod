package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionDiagnostics {
    public java.util.List<String> inspect(InteractionSettings s, InteractionRuleRegistry r, InteractionPermission p) {
        java.util.List<String> out=new java.util.ArrayList<String>();
        if(s==null)out.add("Settings missing");
        if(r==null)out.add("Rule registry missing");
        if(p==null)out.add("Permission provider missing");
        if(s!=null&&s.isEnabled()&&r!=null&&r.ordered().isEmpty())out.add("No rules configured; fallback decision applies");
        return java.util.Collections.unmodifiableList(out);
    }
}
