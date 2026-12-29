package com.alpharip.staffmod.askmentorbutton;

/** Immutable request data; identity fields are supplied by the caller, not authenticated here. */
public final class MentorRequest {
    private final String id, author, question;
    private final long createdAt;
    private final MentorRequestStatus status;
    private final String mentorId, response;
    public MentorRequest(String id, String author, String question, long createdAt,
                         MentorRequestStatus status, String mentorId, String response) {
        this.id=id; this.author=author; this.question=question; this.createdAt=createdAt;
        this.status=status; this.mentorId=mentorId; this.response=response;
    }
    public String getId(){return id;} public String getAuthor(){return author;}
    public String getQuestion(){return question;} public long getCreatedAt(){return createdAt;}
    public MentorRequestStatus getStatus(){return status;} public String getMentorId(){return mentorId;}
    public String getResponse(){return response;}
    public MentorRequest withStatus(MentorRequestStatus next, String mentor, String answer) {
        return new MentorRequest(id,author,question,createdAt,next,mentor,answer);
    }
}