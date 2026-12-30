package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable frequency ranking. */
public final class DistributionFrequencyTable {private final List<DistributionFrequency>items;public DistributionFrequencyTable(List<DistributionFrequency>v){items=Collections.unmodifiableList(new ArrayList<DistributionFrequency>(v));}public List<DistributionFrequency>getItems(){return items;}}
