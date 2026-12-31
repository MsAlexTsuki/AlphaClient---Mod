package com.alpharip.staffmod.detectioncenter.importer;
/** Feature-specific domain algorithms for DetectionImporter: line parsing and oversized-line reporting. */
public final class ImporterEngine {
 public static final class ParseResult {private final java.util.List<String> entries,errors;private ParseResult(java.util.List<String> e,java.util.List<String> x){entries=java.util.Collections.unmodifiableList(e);errors=java.util.Collections.unmodifiableList(x);}public java.util.List<String> getEntries(){return entries;}public java.util.List<String> getErrors(){return errors;}public boolean isValid(){return errors.isEmpty();}}
public ParseResult parseLines(String input){
 java.util.List<String> values=new java.util.ArrayList<String>(),errors=new java.util.ArrayList<String>();if(input==null)return new ParseResult(values,errors);
 String[] lines=input.split("\\r?\\n");for(int i=0;i<lines.length;i++){String line=lines[i].trim();if(line.isEmpty()||line.startsWith("#"))continue;if(line.length()>4096)errors.add("Line "+(i+1)+" exceeds 4096 characters.");else values.add(line);}return new ParseResult(values,errors);
}
}