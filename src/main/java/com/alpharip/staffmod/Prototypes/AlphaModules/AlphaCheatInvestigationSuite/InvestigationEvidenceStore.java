package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.List;

public interface InvestigationEvidenceStore { boolean add(InvestigationEvidenceReference evidence); List<InvestigationEvidenceReference> listForCase(String caseId); void clear(); }
