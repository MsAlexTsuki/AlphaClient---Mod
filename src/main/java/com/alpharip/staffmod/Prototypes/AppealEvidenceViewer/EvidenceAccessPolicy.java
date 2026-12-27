package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
/** Host adapter boundary. Implement using authenticated sessions and the authoritative Alpha permission model. */
public interface EvidenceAccessPolicy {
 boolean canSubmit(String actorId,String appealId);
 boolean canView(String actorId,String appealId);
 boolean canReview(String actorId,String evidenceId);
}
