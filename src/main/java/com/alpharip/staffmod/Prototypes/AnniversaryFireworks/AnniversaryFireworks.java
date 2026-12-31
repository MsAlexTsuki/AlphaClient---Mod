package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.time.MonthDay;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
public final class AnniversaryFireworks {
 public static final String FEATURE_NAME="Anniversary Fireworks", CATEGORY="Founder Fun", STATUS="NEW";
 private final AnniversaryDateRegistry registry=new AnniversaryDateRegistry();
 private final AnniversaryFireworksSettings settings=new AnniversaryFireworksSettings();
 private final AnniversaryCelebrationService service;
 public AnniversaryFireworks(){this(new AnniversaryCelebrationService());}
 public AnniversaryFireworks(AnniversaryCelebrationService service){if(service==null)throw new IllegalArgumentException("service required");this.service=service;}
 public void addDate(MonthDay date){if(date==null)throw new IllegalArgumentException("date required");registry.register(new AnniversaryDateEntry("date-"+date.toString(),date.toString(),date,true));}
 public void removeDate(MonthDay date){if(date!=null)registry.remove("date-"+date.toString());}
 public boolean isAnniversary(java.time.LocalDate date){return !registry.findMatches(date).isEmpty();}
 public Set<MonthDay> getDates(){Set<MonthDay> dates=new LinkedHashSet<MonthDay>();for(AnniversaryDateEntry e:registry.snapshot())dates.add(e.getDate());return Collections.unmodifiableSet(dates);}
 public AnniversaryDateRegistry getRegistry(){return registry;}
 public AnniversaryFireworksSettings getSettings(){return settings;}
 public AnniversaryCelebrationResult celebrate(java.time.LocalDate date,double x,double y,double z,FireworkParticleSink sink){return service.celebrate(registry,settings,date,x,y,z,sink);}
}
