package com.alpharip.staffmod.authoritydelegation;
public final class DelegationValidator{
 public DelegationResult validate(DelegationRequest r,long now){
  if(r==null)return DelegationResult.fail(DelegationResultCode.INVALID_REQUEST,"Request is missing.");
  if(!id(r.getId())||!id(r.getDelegatorId())||!id(r.getDelegateId()))return DelegationResult.fail(DelegationResultCode.INVALID_ID,"Valid opaque identifiers are required.");
  if(r.getDelegatorId().equals(r.getDelegateId()))return DelegationResult.fail(DelegationResultCode.SELF_DELEGATION,"Self-delegation is not allowed.");
  if(r.getScopes()==null||r.getScopes().isEmpty())return DelegationResult.fail(DelegationResultCode.EMPTY_SCOPE,"At least one scope is required.");
  for(String s:r.getScopes())if(s==null||s.trim().isEmpty())return DelegationResult.fail(DelegationResultCode.INVALID_SCOPE,"Scope identifiers cannot be blank.");
  if(r.getStartsAt()<now||r.getExpiresAt()<=r.getStartsAt())return DelegationResult.fail(DelegationResultCode.INVALID_PERIOD,"Invalid delegation time window.");
  if(r.getReason()==null||r.getReason().trim().isEmpty())return DelegationResult.fail(DelegationResultCode.INVALID_REQUEST,"A reason is required.");
  return DelegationResult.ok("Request is valid.");
 }
 private boolean id(String s){return s!=null&&s.matches("[A-Za-z0-9._:-]{1,128}");}
}