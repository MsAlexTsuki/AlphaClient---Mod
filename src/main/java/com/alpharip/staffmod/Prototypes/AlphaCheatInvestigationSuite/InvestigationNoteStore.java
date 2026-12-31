package com.alpharip.staffmod.alphacheatinvestigationsuite;

import java.util.List;

public interface InvestigationNoteStore { boolean add(InvestigationNote note); List<InvestigationNote> listForCase(String caseId); void clear(); }
