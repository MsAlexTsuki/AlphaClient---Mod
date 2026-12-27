package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
/** Must be implemented by an adapter connected to the authoritative staff permission system. */
public interface AppealDecisionAccessPolicy {
    boolean canRecordDecision(String actorId, String appealId);
    boolean canViewDecisionHistory(String actorId, String appealId);
}
