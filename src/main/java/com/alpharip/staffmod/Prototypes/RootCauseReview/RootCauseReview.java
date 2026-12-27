package com.alpharip.staffmod.prototypes.rootcausereview;

/** Standalone, local-only root-cause review prototype. No production hooks are registered. */
public final class RootCauseReview {
    private final IncidentReviewService service=new IncidentReviewService();
    private final IncidentReviewGuiModel guiModel=new IncidentReviewGuiModel(service);
    public IncidentReviewService getService(){return service;}
    public IncidentReviewGuiModel getGuiModel(){return guiModel;}
    public RootCauseReviewGui createGui(){return new RootCauseReviewGui(this);}
}
