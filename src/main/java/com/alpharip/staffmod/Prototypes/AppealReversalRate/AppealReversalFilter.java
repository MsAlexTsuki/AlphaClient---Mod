package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.*;
public final class AppealReversalFilter {
 public List<AppealReversalRecord> apply(List<AppealReversalRecord> in,AppealReversalQuery q){
 List<AppealReversalRecord> out=new ArrayList<AppealReversalRecord>();if(in==null||q==null)return out;
 for(AppealReversalRecord r:in){if(r.getDecidedAtMillis()<q.getFromMillis()||r.getDecidedAtMillis()>q.getToMillis())continue;
 if(q.getCategory()!=null&&!q.getCategory().equalsIgnoreCase(r.getCategory()))continue;out.add(r);}return out;}
}