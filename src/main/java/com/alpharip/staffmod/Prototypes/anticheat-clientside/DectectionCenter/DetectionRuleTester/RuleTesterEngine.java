package com.alpharip.staffmod.detectioncenter.ruletester;
/** Feature-specific domain algorithms for DetectionRuleTester: numeric operator evaluation. */
public final class RuleTesterEngine {
 public boolean evaluate(double value,String operator,double threshold){
 if(Double.isNaN(value)||Double.isInfinite(value)||Double.isNaN(threshold)||Double.isInfinite(threshold)||operator==null)return false;
 if(">=".equals(operator))return value>=threshold;if("<=".equals(operator))return value<=threshold;if(">".equals(operator))return value>threshold;if("<".equals(operator))return value<threshold;if("==".equals(operator))return Double.compare(value,threshold)==0;if("!=".equals(operator))return Double.compare(value,threshold)!=0;return false;
}
}