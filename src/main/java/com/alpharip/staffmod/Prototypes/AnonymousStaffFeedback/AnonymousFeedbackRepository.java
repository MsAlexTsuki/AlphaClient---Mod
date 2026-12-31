package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

import java.util.List;
public interface AnonymousFeedbackRepository {
 boolean save(AnonymousFeedbackEntry entry);
 AnonymousFeedbackEntry findById(String id);
 List<AnonymousFeedbackEntry> findAll();
 boolean update(AnonymousFeedbackEntry entry);
 boolean delete(String id);
}
