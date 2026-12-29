package com.alpharip.staffmod.automaticsessionjournal;

public final class JournalQuery { private final String text,filter; private final JournalFilter bounds; public JournalQuery(String q,String f,JournalFilter b){text=q==null?"":q;filter=f==null?"all":f;bounds=b==null?JournalFilter.all():b;} public String getText(){return text;} public String getFilter(){return filter;} public JournalFilter getBounds(){return bounds;} }
