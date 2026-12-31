package com.alpharip.staffmod.detectioncenter.ruleimporter;
/** Feature-specific domain algorithms for DetectionRuleImporter: key/value rule parsing. */
public final class RuleImporterEngine {
 public java.util.Map<String,String> parse(String text){
 java.util.Map<String,String> out=new java.util.LinkedHashMap<String,String>();if(text==null)return java.util.Collections.unmodifiableMap(out);
 String[] lines=text.split("\\r?\\n");for(String line:lines){String v=line.trim();if(v.isEmpty()||v.startsWith("#"))continue;int i=v.indexOf('=');if(i<=0)continue;String key=v.substring(0,i).trim(),value=v.substring(i+1).trim();if(!key.isEmpty())out.put(key,value);}
 return java.util.Collections.unmodifiableMap(out);
}
}