package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseRuleImportService {
    public java.util.List<String> importSet(UseRuleSet s, UseRuleRegistry r) {
        java.util.List<String> e=new UseRuleSetValidator().validate(s);
        if(e.isEmpty())r.replaceAll(s.getRules());
        return e;
    }
}
