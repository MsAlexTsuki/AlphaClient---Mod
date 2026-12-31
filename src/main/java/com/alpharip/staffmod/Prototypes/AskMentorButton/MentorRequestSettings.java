package com.alpharip.staffmod.askmentorbutton;
/** Local presentation and validation limits; not an authorization configuration. */
public final class MentorRequestSettings {
    private final int maximumOpenRequests;
    private final boolean showClosedRequests;
    public MentorRequestSettings(int maximumOpenRequests,boolean showClosedRequests){if(maximumOpenRequests<1)throw new IllegalArgumentException("maximumOpenRequests must be positive");this.maximumOpenRequests=maximumOpenRequests;this.showClosedRequests=showClosedRequests;}
    public int getMaximumOpenRequests(){return maximumOpenRequests;} public boolean isShowClosedRequests(){return showClosedRequests;}
    public static MentorRequestSettings defaults(){return new MentorRequestSettings(20,false);}
}