package com.alpharip.staffmod.Prototypes.AppealAssignment;

import java.util.List;
public interface AppealAssignmentRepository {
 boolean save(AppealAssignmentEntry entry);
 AppealAssignmentEntry findById(String assignmentId);
 List<AppealAssignmentEntry> findByAppeal(String appealId);
 List<AppealAssignmentEntry> findActiveByStaff(String staffId);
 List<AppealAssignmentEntry> findAll();
 boolean update(AppealAssignmentEntry entry);
}
