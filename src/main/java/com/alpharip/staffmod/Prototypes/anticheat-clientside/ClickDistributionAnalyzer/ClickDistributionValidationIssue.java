package com.alpharip.staffmod.clickdistributionanalyzer;

/** One invalid dataset field or observation index. */
public final class ClickDistributionValidationIssue {private final String field,message;private final int index;public ClickDistributionValidationIssue(String f,int i,String m){field=f;index=i;message=m;}public String getField(){return field;}public int getValueIndex(){return index;}public String getMessage(){return message;}}
