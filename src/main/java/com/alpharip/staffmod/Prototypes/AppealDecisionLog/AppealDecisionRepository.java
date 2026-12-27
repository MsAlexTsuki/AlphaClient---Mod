package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.util.List;
public interface AppealDecisionRepository {
    boolean append(AppealDecisionEntry entry);
    AppealDecisionEntry findById(String id);
    List<AppealDecisionEntry> findByAppeal(String appealId);
    List<AppealDecisionEntry> findAll();
}
