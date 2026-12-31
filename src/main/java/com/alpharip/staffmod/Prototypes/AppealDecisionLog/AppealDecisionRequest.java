package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
/** Caller-supplied data for recording a decision. Actor identity must come from a trusted host adapter. */
public final class AppealDecisionRequest {
    private final String appealId, actorId, rationale, supersedesDecisionId;
    private final AppealDecisionType decision;
    public AppealDecisionRequest(String appealId, String actorId, AppealDecisionType decision,
            String rationale, String supersedesDecisionId) {
        this.appealId=appealId; this.actorId=actorId; this.decision=decision;
        this.rationale=rationale; this.supersedesDecisionId=supersedesDecisionId;
    }
    public String getAppealId(){return appealId;}
    public String getActorId(){return actorId;}
    public AppealDecisionType getDecision(){return decision;}
    public String getRationale(){return rationale;}
    public String getSupersedesDecisionId(){return supersedesDecisionId;}
}
