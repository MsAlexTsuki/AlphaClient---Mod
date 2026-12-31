package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

/** Authorization boundary. Production adapters must check the existing authoritative staff permission system. */
public interface AnonymousFeedbackAccessPolicy {
 boolean canViewFeedback();
 boolean canModerateFeedback();
}
