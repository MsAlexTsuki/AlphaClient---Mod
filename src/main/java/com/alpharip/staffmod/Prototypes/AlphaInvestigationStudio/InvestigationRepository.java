package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.List;
public interface InvestigationRepository { void save(InvestigationCase item); InvestigationCase find(String id); List<InvestigationCase> findAll(); boolean delete(String id); }
