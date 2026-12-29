package com.alpharip.staffmod.automaticsessionjournal;

import java.text.SimpleDateFormat; import java.util.Date; import java.util.List; public final class JournalExportFormatter { public String format(List<JournalEntry> es){StringBuilder b=new StringBuilder("Alpha Session Journal\n");SimpleDateFormat f=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");if(es!=null)for(JournalEntry e:es)b.append(f.format(new Date(e.getTimestamp()))).append(" | ").append(e.getType()).append(" | ").append(e.getSessionId()).append(" | ").append(e.getDescription()).append('\n');return b.toString();} }
