package com.alpharip.staffmod.alphadetectionlaboratory;

import java.util.ArrayList; import java.util.List;
public final class ExperimentFilter {
 public List<ExperimentDefinition> apply(List<ExperimentDefinition> source,ExperimentQuery q){List<ExperimentDefinition> out=new ArrayList<ExperimentDefinition>();if(source==null)return out;String needle=q==null||q.getText()==null?"":q.getText().trim().toLowerCase();int limit=q==null||q.getLimit()<=0?Integer.MAX_VALUE:q.getLimit();for(ExperimentDefinition d:source){if(q!=null&&q.getEnabled()!=null&&d.isEnabled()!=q.getEnabled().booleanValue())continue;if(!needle.isEmpty()&&!d.getName().toLowerCase().contains(needle)&&!d.getId().toLowerCase().contains(needle))continue;out.add(d);if(out.size()>=limit)break;}return out;}
}
