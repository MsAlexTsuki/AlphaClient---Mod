package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.*;
public final class AppealReversalWindow {
 public List<AppealReversalRecord> newest(List<AppealReversalRecord> in,int max){
 List<AppealReversalRecord> out=new ArrayList<AppealReversalRecord>();if(in==null||max<=0)return out;
 for(int i=Math.max(0,in.size()-max);i<in.size();i++)out.add(in.get(i));return out;}
}