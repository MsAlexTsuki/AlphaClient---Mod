package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters repository snapshots without mutation. */
public final class DistributionFilter {public List<ClickDistributionDataset>apply(List<ClickDistributionDataset>d,DistributionQuery q){List<ClickDistributionDataset>r=new ArrayList<ClickDistributionDataset>();if(d!=null)for(ClickDistributionDataset x:d)if(x!=null&&(q==null||q.getText().length()==0||x.getId().toLowerCase(java.util.Locale.ROOT).contains(q.getText())))r.add(x);return Collections.unmodifiableList(r);}}
