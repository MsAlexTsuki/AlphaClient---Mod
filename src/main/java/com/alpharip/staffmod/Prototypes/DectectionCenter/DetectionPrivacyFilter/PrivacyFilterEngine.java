package com.alpharip.staffmod.detectioncenter.privacyfilter;
/** Feature-specific domain algorithms for DetectionPrivacyFilter: configurable key-based text redaction. */
public final class PrivacyFilterEngine {
 public String redactKeys(String input,java.util.List<String> keys){
 if(input==null||keys==null)return input;String result=input;
 for(String key:keys)if(key!=null&&!key.trim().isEmpty()){String pattern="(?i)("+java.util.regex.Pattern.quote(key.trim())+"\\s*[=:]\\s*)[^\\s,;]+";result=result.replaceAll(pattern,"$1[REDACTED]");}
 return result;
}
}