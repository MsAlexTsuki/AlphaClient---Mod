package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

/** Compatibility facade preserving the original string-reference case API. */
public final class AlphaCheatInvestigationSuite {
 private final InvestigationService service;
 public AlphaCheatInvestigationSuite(){this(new InMemoryInvestigationCaseStore());}
 public AlphaCheatInvestigationSuite(InvestigationCaseStore store){service=new InvestigationService(store);}
 public boolean addCase(String reference){return service.createCase(reference).isSuccessful();}
 public List<String> getCases(){List<String> out=new ArrayList<String>();for(InvestigationCase c:service.getCases())out.add(c.getReference());return Collections.unmodifiableList(out);}
 public void clear(){service.clear();} public InvestigationService getService(){return service;}
}
