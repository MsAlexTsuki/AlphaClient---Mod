package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.List;

public interface InvestigationCaseStore { boolean add(InvestigationCase c); InvestigationCase find(String id); List<InvestigationCase> list(); boolean update(InvestigationCase c); void clear(); }
