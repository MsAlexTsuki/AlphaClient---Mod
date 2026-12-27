package com.alpharip.staffmod.Prototypes.AppealAssignment;

import java.util.*;
public final class AppealAssignmentAuditLog {
 private final int capacity; private final Deque<AppealAssignmentHistory> entries=new ArrayDeque<AppealAssignmentHistory>();
 public AppealAssignmentAuditLog(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity must be positive");this.capacity=capacity;}
 public synchronized void append(AppealAssignmentHistory e){if(e==null)return;while(entries.size()>=capacity)entries.removeFirst();entries.addLast(e);}
 public synchronized List<AppealAssignmentHistory> snapshot(){return Collections.unmodifiableList(new ArrayList<AppealAssignmentHistory>(entries));}
}
