package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleImportService {
    private final InteractionRuleSetValidator validator=new InteractionRuleSetValidator();
    public java.util.List<String> importSet(InteractionRuleSet s, InteractionRuleRegistry r) {
        java.util.List<String> e=validator.validate(s);
        if(e.isEmpty())r.replaceAll(s.getRules());
        return e;
    }
}
