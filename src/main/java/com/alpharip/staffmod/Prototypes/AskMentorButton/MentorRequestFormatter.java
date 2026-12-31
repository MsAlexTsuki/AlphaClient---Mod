package com.alpharip.staffmod.askmentorbutton;
public final class MentorRequestFormatter {
    public String format(MentorRequest request){
        if(request==null)throw new IllegalArgumentException("request required");
        return "["+request.getStatus()+"] "+request.getId()+" — "+request.getAuthor()+": "+request.getQuestion();
    }
}