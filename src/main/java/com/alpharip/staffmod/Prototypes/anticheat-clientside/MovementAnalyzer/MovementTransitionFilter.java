package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class MovementTransitionFilter {
 public List<MovementTransition> filter(MovementAnalysisResult result,MovementQuery query){List<MovementTransition> out=new ArrayList<MovementTransition>();if(result==null||query==null)return Collections.unmodifiableList(out);
  for(MovementTransition t:result.getTransitions()){double speed=t.getSpeedPerSecond();if(query.getMinimumSpeed()!=null&&speed<query.getMinimumSpeed())continue;if(query.getMaximumSpeed()!=null&&speed>query.getMaximumSpeed())continue;out.add(t);}return Collections.unmodifiableList(out);}
}