package com.alpharip.staffmod.askmentorbutton;
/** Safe placeholder while the real Alpha staff authorization source is unspecified. */
public final class UnconfirmedMentorRequestAccessPolicy implements MentorRequestAccessPolicy {
    public boolean mayCreate(String authorId){return false;}
    public boolean mayClaim(String mentorId){return false;}
    public boolean mayAnswer(String mentorId,MentorRequest request){return false;}
    public boolean mayClose(String actorId,MentorRequest request){return false;}
}