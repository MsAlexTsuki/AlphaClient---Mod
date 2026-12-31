package com.alpharip.staffmod.askmentorbutton;
public final class MentorRequestFilter {
    private final MentorRequestStatus status; private final String text;
    public MentorRequestFilter(MentorRequestStatus status,String text){this.status=status;this.text=text==null?"":text.trim().toLowerCase();}
    public boolean matches(MentorRequest request){
        if(status!=null&&request.getStatus()!=status)return false;
        return text.isEmpty()||request.getId().toLowerCase().contains(text)||request.getAuthor().toLowerCase().contains(text)||request.getQuestion().toLowerCase().contains(text);
    }
}