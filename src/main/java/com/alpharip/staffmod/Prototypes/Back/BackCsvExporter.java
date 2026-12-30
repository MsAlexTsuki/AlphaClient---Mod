package com.alpharip.staffmod.Prototypes.Back;
import java.util.List;
/** Produces RFC-style quoted CSV text in memory; does not write files. */
public final class BackCsvExporter {
 public String export(List<BackRecord> records){StringBuilder out=new StringBuilder("id,text,created_at\n");if(records!=null)for(BackRecord r:records)if(r!=null)out.append(quote(r.getId())).append(',').append(quote(r.getText())).append(',').append(r.getCreatedAt()).append('\n');return out.toString();}
 private String quote(String s){return "\""+s.replace("\"","\\"")+"\"";}
}