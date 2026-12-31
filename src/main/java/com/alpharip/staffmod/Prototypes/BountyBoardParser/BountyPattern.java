package com.alpharip.staffmod.prototypes.bountyboard;
import java.util.regex.Pattern;
/** Named regex: group 1 captures player; group 2 captures bounty amount. */
public final class BountyPattern {
 private final String id;private final boolean enabled;private final int priority;private final Pattern compiled;
 public BountyPattern(String id,String regex,boolean enabled,int priority){if(id==null||id.trim().isEmpty()||regex==null||regex.trim().isEmpty())throw new IllegalArgumentException("ID and regex required.");this.id=id;this.enabled=enabled;this.priority=priority;compiled=Pattern.compile(regex,Pattern.CASE_INSENSITIVE);if(compiled.matcher("").groupCount()<2)throw new IllegalArgumentException("Two capture groups required.");}
 public String getId(){return id;}public boolean isEnabled(){return enabled;}public int getPriority(){return priority;}Pattern compiled(){return compiled;}
}