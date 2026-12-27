package com.alpharip.staffmod.Prototypes.AppealEscalation;
import java.util.List;
public interface AppealEscalationRepository {
 boolean create(AppealEscalationEntry entry,AppealEscalationEvent createdEvent);
 AppealEscalationEntry findById(String id);
 List<AppealEscalationEntry> findAll();
 List<AppealEscalationEvent> getEvents(String escalationId);
 boolean update(AppealEscalationEntry expected,AppealEscalationEntry replacement,AppealEscalationEvent event);
}
