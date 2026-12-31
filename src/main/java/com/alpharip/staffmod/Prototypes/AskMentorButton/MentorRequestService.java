package com.alpharip.staffmod.askmentorbutton;
import java.util.List;
/** Local request lifecycle. Authorization is deliberately not assumed. */
public final class MentorRequestService {
    private final MentorRequestRepository repository;
    private final MentorRequestValidator validator;
    public MentorRequestService(){this(new InMemoryMentorRequestRepository(),new MentorRequestValidator());}
    public MentorRequestService(MentorRequestRepository repository,MentorRequestValidator validator){if(repository==null||validator==null)throw new IllegalArgumentException("dependencies required");this.repository=repository;this.validator=validator;}
    public synchronized MentorRequest create(String id,String author,String question){
        validator.validate(id,author,question);
        String key=id.trim(); if(repository.contains(key))throw new IllegalArgumentException("duplicate request id");
        MentorRequest request=new MentorRequest(key,author.trim(),question.trim(),System.currentTimeMillis(),MentorRequestStatus.OPEN,null,null);
        repository.save(request); return request;
    }
    public synchronized MentorRequest claim(String id,String mentorId){
        validator.validateMentor(mentorId); MentorRequest current=require(id);
        if(current.getStatus()!=MentorRequestStatus.OPEN)throw new IllegalStateException("only open requests can be claimed");
        MentorRequest next=current.withStatus(MentorRequestStatus.CLAIMED,mentorId.trim(),null);repository.save(next);return next;
    }
    public synchronized MentorRequest answer(String id,String mentorId,String response){
        validator.validateMentor(mentorId);validator.validateResponse(response);MentorRequest current=require(id);
        if(current.getStatus()!=MentorRequestStatus.CLAIMED)throw new IllegalStateException("only claimed requests can be answered");
        if(!mentorId.trim().equals(current.getMentorId()))throw new IllegalStateException("request is assigned to another mentor");
        MentorRequest next=current.withStatus(MentorRequestStatus.ANSWERED,current.getMentorId(),response.trim());repository.save(next);return next;
    }
    public synchronized MentorRequest close(String id){
        MentorRequest current=require(id);
        if(current.getStatus()==MentorRequestStatus.CLOSED)throw new IllegalStateException("request is already closed");
        MentorRequest next=current.withStatus(MentorRequestStatus.CLOSED,current.getMentorId(),current.getResponse());repository.save(next);return next;
    }
    public synchronized List<MentorRequest> snapshot(){return repository.snapshot();}
    public synchronized MentorRequest find(String id){return require(id);}
    private MentorRequest require(String id){if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("id is required");return repository.find(id.trim()).orElseThrow(()->new IllegalArgumentException("request not found"));}
}