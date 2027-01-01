package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Non-clinical suggestion derived from workload indicators. */
public final class BurnoutRecommendation {
    private final String code;
    private final String title;
    private final String detail;

    public BurnoutRecommendation(String code, String title, String detail) {
        this.code = code;
        this.title = title;
        this.detail = detail;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public String getDetail() { return detail; }
}
