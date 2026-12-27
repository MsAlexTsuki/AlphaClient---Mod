package com.alpharip.staffmod.Prototypes.AppealEscalation;
/** Adapter boundary. Implement with the authoritative Alpha staff permission system; never infer rank from display data. */
public interface AppealEscalationAccessPolicy {
 boolean canCreate(String actorId,String appealId);
 boolean canView(String actorId,String appealId);
 boolean canManage(String actorId,String escalationId);
 boolean canAssign(String actorId,String escalationId,String reviewerId);
}
