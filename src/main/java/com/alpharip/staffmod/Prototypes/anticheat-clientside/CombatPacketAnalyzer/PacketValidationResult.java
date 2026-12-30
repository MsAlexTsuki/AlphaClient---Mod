package com.alpharip.staffmod.prototypes.anticheat.packet; import java.util.*;
public final class PacketValidationResult {private final List<String> issues;public PacketValidationResult(List<String> x){issues=Collections.unmodifiableList(new ArrayList<String>(x));}
 public boolean isValid(){return issues.isEmpty();}public List<String> getIssues(){return issues;}}