package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class InvestigationNotificationCenter {
 private final List<InvestigationNotification> notifications=new ArrayList<InvestigationNotification>();
 public synchronized void publish(InvestigationNotification n){if(n==null)throw new IllegalArgumentException("notification required");notifications.add(n);}
 public synchronized List<InvestigationNotification> list(String caseId){List<InvestigationNotification> out=new ArrayList<InvestigationNotification>();for(InvestigationNotification n:notifications)if(caseId==null||caseId.equals(n.getInvestigationId()))out.add(n);return Collections.unmodifiableList(out);}
 public synchronized int unreadCount(){int count=0;for(InvestigationNotification n:notifications)if(!n.isRead())count++;return count;}
 public synchronized boolean markRead(String id){for(InvestigationNotification n:notifications)if(n.getId().equals(id)){n.markRead();return true;}return false;}
}
