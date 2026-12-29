package com.alpharip.staffmod.autotip;

import java.util.*;
public final class AutoTipService {
 private final AutoTipRepository repository; private final AutoTipValidator validator; private final AutoTipHistory history; private final AutoTipScheduler scheduler;
 private final List<AutoTipEvent> events=new ArrayList<AutoTipEvent>();
 public AutoTipService(){this(new InMemoryAutoTipRepository(),new AutoTipValidator(),new InMemoryAutoTipHistory(),new AutoTipScheduler());}
 public AutoTipService(AutoTipRepository r,AutoTipValidator v,AutoTipHistory h,AutoTipScheduler s){
  if(r==null||v==null||h==null||s==null)throw new IllegalArgumentException("dependencies");repository=r;validator=v;history=h;scheduler=s;
 }
 public synchronized AutoTipResult add(AutoTipRule r){
  if(!validator.isValid(r))return result(AutoTipResultCode.INVALID_RULE,"Rule is invalid.");
  if(repository.find(r.getId())!=null)return result(AutoTipResultCode.DUPLICATE_ID,"Rule ID already exists.");
  repository.save(r);event(AutoTipEventType.RULE_ADDED,r.getId(),"Rule added.");return result(AutoTipResultCode.SUCCESS,"Rule added.");
 }
 public synchronized AutoTipResult update(AutoTipRule r){
  if(!validator.isValid(r))return result(AutoTipResultCode.INVALID_RULE,"Rule is invalid.");
  if(repository.find(r.getId())==null)return result(AutoTipResultCode.NOT_FOUND,"Rule was not found.");
  repository.save(r);event(AutoTipEventType.RULE_UPDATED,r.getId(),"Rule updated.");return result(AutoTipResultCode.SUCCESS,"Rule updated.");
 }
 public synchronized AutoTipResult remove(String id){
  if(!repository.remove(id))return result(AutoTipResultCode.NOT_FOUND,"Rule was not found.");
  event(AutoTipEventType.RULE_REMOVED,id,"Rule removed.");return result(AutoTipResultCode.SUCCESS,"Rule removed.");
 }
 public synchronized AutoTipPlan plan(boolean enabled,AutoTipContext c){
  if(!enabled||c==null||c.getServerId()==null||c.getServerId().trim().isEmpty()||c.getNowMillis()<0L)return new AutoTipPlan(Collections.<AutoTipRule>emptyList());
  return scheduler.plan(repository.list(),c,history);
 }
 public synchronized AutoTipExecutionReport dispatch(AutoTipPlan plan,AutoTipContext c,AutoTipDispatchGateway gateway){
  List<AutoTipExecution> out=new ArrayList<AutoTipExecution>();if(plan==null||c==null||gateway==null)return new AutoTipExecutionReport(out);
  for(AutoTipRule r:plan.getDueRules()){
   AutoTipExecution e;
   try{AutoTipDispatchResult response=gateway.dispatch(r.getCommand());boolean ok=response!=null&&response.isAccepted();
    e=new AutoTipExecution(r.getId(),r.getServerId(),r.getCommand(),c.getNowMillis(),ok?AutoTipExecutionStatus.ACCEPTED:AutoTipExecutionStatus.REJECTED,response==null?"Gateway returned no result.":response.getMessage());
   }catch(RuntimeException ex){e=new AutoTipExecution(r.getId(),r.getServerId(),r.getCommand(),c.getNowMillis(),AutoTipExecutionStatus.FAILED,ex.getClass().getSimpleName());}
   history.record(e);event(e.getStatus()==AutoTipExecutionStatus.ACCEPTED?AutoTipEventType.DISPATCH_ACCEPTED:AutoTipEventType.DISPATCH_REJECTED,r.getId(),e.getMessage());out.add(e);
  }return new AutoTipExecutionReport(out);
 }
 public synchronized AutoTipSnapshot snapshot(boolean enabled){return new AutoTipSnapshot(enabled,repository.list(),new ArrayList<AutoTipEvent>(events));}
 private AutoTipResult result(AutoTipResultCode c,String m){return new AutoTipResult(c,m);}
 private void event(AutoTipEventType t,String id,String m){events.add(new AutoTipEvent(t,id,m,System.currentTimeMillis()));if(events.size()>100)events.remove(0);}
}
