package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.util.UUID;

/** Coordinates validated, permission-gated, append-only decision recording. */
public final class AppealDecisionService {
    private final AppealDecisionRepository repository;
    private final AppealDecisionValidator validator;
    private final AppealDecisionSettings settings;
    private final AppealDecisionAccessPolicy access;
    private final AppealDecisionClock clock;
    public AppealDecisionService(AppealDecisionRepository repository, AppealDecisionValidator validator,
            AppealDecisionSettings settings, AppealDecisionAccessPolicy access, AppealDecisionClock clock) {
        if(repository==null||validator==null||settings==null||clock==null) throw new IllegalArgumentException("Dependencies are required");
        this.repository=repository;this.validator=validator;this.settings=settings;this.access=access;this.clock=clock;
    }
    public AppealDecisionResult record(AppealDecisionRequest request) {
        if(!settings.isEnabled()) return result(AppealDecisionResult.Code.DISABLED,null,"Decision logging is disabled");
        String error=validator.validate(request,settings);
        if(error!=null) return result(AppealDecisionResult.Code.INVALID,null,error);
        if(access==null||!access.canRecordDecision(request.getActorId().trim(),request.getAppealId().trim()))
            return result(AppealDecisionResult.Code.DENIED,null,"Decision recording permission denied");
        String supersedes=request.getSupersedesDecisionId()==null?"":request.getSupersedesDecisionId().trim();
        if(!supersedes.isEmpty()) {
            AppealDecisionEntry previous=repository.findById(supersedes);
            if(previous==null) return result(AppealDecisionResult.Code.NOT_FOUND,null,"Referenced decision was not found");
            if(!previous.getAppealId().equals(request.getAppealId().trim()))
                return result(AppealDecisionResult.Code.INVALID,null,"Referenced decision belongs to another appeal");
        }
        try {
            AppealDecisionEntry entry=new AppealDecisionEntry(UUID.randomUUID().toString(),
                    request.getAppealId(),request.getActorId(),request.getDecision(),
                    request.getRationale(),clock.now(),supersedes);
            return repository.append(entry)
                    ? result(AppealDecisionResult.Code.RECORDED,entry.getId(),"Decision recorded")
                    : result(AppealDecisionResult.Code.STORAGE_ERROR,null,"Decision could not be stored");
        } catch(RuntimeException exception) {
            return result(AppealDecisionResult.Code.STORAGE_ERROR,null,"Decision could not be stored");
        }
    }
    public boolean canView(String actorId,String appealId) {
        return access!=null&&actorId!=null&&appealId!=null&&access.canViewDecisionHistory(actorId,appealId);
    }
    public AppealDecisionRepository getRepository(){return repository;}
    public AppealDecisionSettings getSettings(){return settings;}
    private AppealDecisionResult result(AppealDecisionResult.Code code,String id,String message){return new AppealDecisionResult(code,id,message);}
}
