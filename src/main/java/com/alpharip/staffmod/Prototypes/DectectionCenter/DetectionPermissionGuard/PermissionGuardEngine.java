package com.alpharip.staffmod.detectioncenter.permissionguard;
/** Feature-specific domain algorithms for DetectionPermissionGuard: all-of and any-of caller-supplied permission checks. */
public final class PermissionGuardEngine {
 public boolean allowsAll(java.util.Set<String> required,java.util.Set<String> granted){return granted!=null&&(required==null||granted.containsAll(required));}
public boolean allowsAny(java.util.Set<String> alternatives,java.util.Set<String> granted){if(alternatives==null||alternatives.isEmpty())return true;if(granted==null)return false;for(String p:alternatives)if(granted.contains(p))return true;return false;}
}