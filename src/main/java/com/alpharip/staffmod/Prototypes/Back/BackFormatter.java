package com.alpharip.staffmod.Prototypes.Back;
import java.text.SimpleDateFormat;
import java.util.Date;
public final class BackFormatter {
 public String format(BackRecord r){if(r==null)return "Record unavailable";return "["+r.getId()+"] "+r.getText()+" ("+new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(r.getCreatedAt()))+")";}
 public String format(BackStatistics s){if(s==null)return "No statistics";return "Records: "+s.getTotal()+", characters: "+s.getCharacters();}
}