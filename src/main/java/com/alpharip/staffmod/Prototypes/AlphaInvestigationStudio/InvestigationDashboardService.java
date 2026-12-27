package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

public final class InvestigationDashboardService {
 private final InvestigationService service;
 public InvestigationDashboardService(InvestigationService service){if(service==null)throw new IllegalArgumentException("service required");this.service=service;}
 public InvestigationDashboardSnapshot snapshot(){return new InvestigationDashboardSnapshot(service.list());}
}
