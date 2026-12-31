package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleImportService {
    public java.util.List<String> importSet(DropRuleSet s, DropRuleRegistry r) {
        java.util.List<String> e=new DropRuleSetValidator().validate(s);
        if(e.isEmpty())r.replaceAll(s.getRules());
        return e;
    }
}
