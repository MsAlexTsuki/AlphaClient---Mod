package com.alpharip.staffmod.detectioncenter.exporter;
/** Feature-specific domain algorithms for DetectionExporter: CSV serialization with escaping. */
public final class ExporterEngine {
 public String toCsv(java.util.List<ExporterRecord> records){
 StringBuilder out=new StringBuilder("id,timestamp,kind,payload\n");if(records!=null)for(ExporterRecord r:records)if(r!=null){out.append(cell(r.getId())).append(',').append(r.getTimestampMillis()).append(',').append(cell(r.getKind())).append(',').append(cell(r.getPayload())).append('\n');}return out.toString();
}
private String cell(String s){String v=s==null?"":s;return "\""+v.replace("\"","\"\"")+"\"";}
}