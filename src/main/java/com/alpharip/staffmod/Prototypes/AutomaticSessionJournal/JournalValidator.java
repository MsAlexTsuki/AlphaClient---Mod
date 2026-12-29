package com.alpharip.staffmod.automaticsessionjournal;

public final class JournalValidator { public boolean id(String s){return s!=null&&!s.trim().isEmpty()&&s.length()<=128;} public boolean text(String s,int max){return s!=null&&!s.trim().isEmpty()&&s.length()<=max&&!s.contains("\u0000");} public boolean time(long t){return t>=0L;} }
