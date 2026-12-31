package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
public final class AppealDecisionValidator {
    public String validate(AppealDecisionRequest request, AppealDecisionSettings settings) {
        if(request==null) return "Request is required";
        if(blank(request.getAppealId())) return "Appeal ID is required";
        if(blank(request.getActorId())) return "Decision maker ID is required";
        if(request.getDecision()==null) return "Decision type is required";
        String rationale=request.getRationale();
        if(rationale!=null && rationale.trim().length()>settings.getMaxRationaleLength()) return "Rationale exceeds the configured limit";
        if(request.getSupersedesDecisionId()!=null && request.getSupersedesDecisionId().trim().length()>128) return "Superseded decision ID is too long";
        return null;
    }
    private boolean blank(String value){return value==null||value.trim().isEmpty();}
}
