package com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator;
import java.util.ArrayList;import java.util.List;
public final class HitDelayValidator {
 public HitDelayValidation validate(HitDelaySnapshot snapshot){List<String> issues=new ArrayList<String>();if(snapshot==null){issues.add("Hit-delay snapshot is missing.");return new HitDelayValidation(issues);}if(snapshot.isIntervalAvailable()&&snapshot.getHitsRecorded()<2)issues.add("An interval is marked available with fewer than two recorded hits.");if(snapshot.getLastIntervalMillis()<0L)issues.add("Last interval is negative.");return new HitDelayValidation(issues);}
}