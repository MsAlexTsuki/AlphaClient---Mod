package com.alpharip.staffmod.detectioncenter.heatmap;
/** Feature-specific domain algorithms for DetectionHeatmap: normalized cell intensity. */
public final class HeatmapEngine {
 public java.util.Map<String,Double> normalize(java.util.Map<String,Integer> cells){
 java.util.Map<String,Double> out=new java.util.LinkedHashMap<String,Double>();int max=0;if(cells!=null)for(Integer n:cells.values())if(n!=null)max=Math.max(max,n);
 if(cells!=null)for(java.util.Map.Entry<String,Integer> e:cells.entrySet())out.put(e.getKey(),max==0?0D:(double)Math.max(0,e.getValue()==null?0:e.getValue())/max);
 return java.util.Collections.unmodifiableMap(out);
}
}