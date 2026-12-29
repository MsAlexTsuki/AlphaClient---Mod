package com.alpharip.staffmod.askmentorbutton;
/** Authorization integration contract. Identity strings alone never establish permissions. */
public interface MentorRequestAccessPolicy {
    boolean mayCreate(String authorId);
    boolean mayClaim(String mentorId);
    boolean mayAnswer(String mentorId, MentorRequest request);
    boolean mayClose(String actorId, MentorRequest request);
}