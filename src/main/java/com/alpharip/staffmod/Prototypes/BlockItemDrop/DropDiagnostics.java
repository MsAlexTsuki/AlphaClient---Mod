package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropDiagnostics {
    public java.util.List<String> inspect(DropSettings s, DropRuleRegistry r, DropPermission p) {
        java.util.List<String> out=new java.util.ArrayList<String>();
        if(s==null)out.add("Settings missing");
        if(r==null)out.add("Rule registry missing");
        if(p==null)out.add("Permission provider missing");
        if(s!=null&&s.isEnabled()&&r!=null&&r.ordered().isEmpty())out.add("No rules configured; fallback applies");
        return java.util.Collections.unmodifiableList(out);
    }
}
