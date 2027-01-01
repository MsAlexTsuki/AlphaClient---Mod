package com.alpharip.staffmod.prototypes.breakglass;

/** Fail-closed default until a trusted server-backed authorization adapter is provided. */
public final class DenyAllBreakGlassReviewerAuthorizer implements BreakGlassReviewerAuthorizer {
    @Override
    public boolean canReview(String reviewerId, BreakGlassRequestRecord request) {
        return false;
    }
}
