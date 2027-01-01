package com.alpharip.staffmod.prototypes.breakglass;

/** Trusted reviewer authorization boundary; callers must supply authenticated identities. */
public interface BreakGlassReviewerAuthorizer {
    boolean canReview(String reviewerId, BreakGlassRequestRecord request);
}
