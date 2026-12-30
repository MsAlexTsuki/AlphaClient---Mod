package com.alpharip.staffmod.Prototypes.backup.BackupRestoreTest;
public final class BackupArchivePathPolicy {
 public boolean isSafeRelativePath(String p){if(p==null||p.trim().isEmpty()||p.startsWith("/")||p.startsWith("\\\\")||p.indexOf('\\\\')>=0||p.matches("^[A-Za-z]:.*"))return false;for(String s:p.split("/",-1))if(s.isEmpty()||".".equals(s)||"..".equals(s))return false;return true;}
}