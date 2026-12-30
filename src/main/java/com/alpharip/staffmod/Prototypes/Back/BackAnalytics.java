package com.alpharip.staffmod.Prototypes.Back;
import java.util.List;
/** Calculates basic storage statistics without interpreting record content. */
public final class BackAnalytics {
 public BackStatistics calculate(List<BackRecord> records){int chars=0;long oldest=0,newest=0;if(records!=null)for(BackRecord r:records)if(r!=null){chars+=r.getText().length();long t=r.getCreatedAt();if(oldest==0||t<oldest)oldest=t;if(t>newest)newest=t;}return new BackStatistics(records==null?0:records.size(),chars,oldest,newest);}
}