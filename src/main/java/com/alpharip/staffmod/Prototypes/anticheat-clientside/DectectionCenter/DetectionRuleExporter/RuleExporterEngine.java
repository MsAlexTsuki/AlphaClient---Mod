package com.alpharip.staffmod.detectioncenter.ruleexporter;
/** Feature-specific domain algorithms for DetectionRuleExporter: deterministic key/value serialization. */
public final class RuleExporterEngine {
 public String serialize(java.util.Map<String,String> rules){
 StringBuilder out=new StringBuilder();if(rules!=null)for(java.util.Map.Entry<String,String> e:new java.util.TreeMap<String,String>(rules).entrySet()){out.append(escape(e.getKey())).append('=').append(escape(e.getValue())).append('\n');}return out.toString();
}
private String escape(String s){return s==null?"":s.replace("\\","\\\\").replace("\n","\\n").replace("=","\\=");}
}