package com.alpharip.staffmod.autoclickpatterndetector;
/** Typed analysis outcome; rejected input has no analysis payload. */
public final class ClickPatternResult{
 private final ClickPatternResultCode code;private final String message;private final ClickPatternAnalysis analysis;private final ClickPatternEvidence evidence;private final ClickPatternConfidence confidence;
 private ClickPatternResult(ClickPatternResultCode c,String m,ClickPatternAnalysis a,ClickPatternEvidence e,ClickPatternConfidence f){code=c;message=m;analysis=a;evidence=e;confidence=f;}
 public static ClickPatternResult rejected(String m){return new ClickPatternResult(ClickPatternResultCode.INVALID_INPUT,m,null,null,null);}
 public static ClickPatternResult accepted(ClickPatternAnalysis a,ClickPatternEvidence e,ClickPatternConfidence f){return new ClickPatternResult(a.getClassification()==ClickPatternClassification.INSUFFICIENT_DATA?ClickPatternResultCode.INSUFFICIENT_DATA:ClickPatternResultCode.SUCCESS,"Analysis completed.",a,e,f);}
 public ClickPatternResultCode getCode(){return code;}public String getMessage(){return message;}public ClickPatternAnalysis getAnalysis(){return analysis;}public ClickPatternEvidence getEvidence(){return evidence;}public ClickPatternConfidence getConfidence(){return confidence;}public boolean isAccepted(){return code!=ClickPatternResultCode.INVALID_INPUT;}
}