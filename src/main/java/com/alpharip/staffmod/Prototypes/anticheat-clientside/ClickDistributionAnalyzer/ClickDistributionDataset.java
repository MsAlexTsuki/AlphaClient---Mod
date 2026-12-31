package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable named collection of numeric observations. */
public final class ClickDistributionDataset {private final String id;private final List<Double>values;private final long capturedAtMillis;public ClickDistributionDataset(String id,List<Double>v,long t){this.id=id==null?"":id.trim();values=v==null?Collections.<Double>emptyList():Collections.unmodifiableList(new ArrayList<Double>(v));capturedAtMillis=t;}public String getId(){return id;}public List<Double>getValues(){return values;}public long getCapturedAtMillis(){return capturedAtMillis;}}
