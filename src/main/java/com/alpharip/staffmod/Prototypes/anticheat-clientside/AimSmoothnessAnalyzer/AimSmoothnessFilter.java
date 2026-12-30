package com.alpharip.staffmod.aimsmoothnessanalyzer; import java.util.*;
public final class AimSmoothnessFilter {public List<AimSmoothnessSample> apply(List<AimSmoothnessSample> in,AimSmoothnessQuery q){
 List<AimSmoothnessSample> out=new ArrayList<AimSmoothnessSample>();if(in==null)return out;
 for(AimSmoothnessSample s:in){if(s==null)continue;if(q!=null&&q.getFrom()!=null&&s.getTimestamp()<q.getFrom())continue;if(q!=null&&q.getTo()!=null&&s.getTimestamp()>q.getTo())continue;out.add(s);}return out;}}