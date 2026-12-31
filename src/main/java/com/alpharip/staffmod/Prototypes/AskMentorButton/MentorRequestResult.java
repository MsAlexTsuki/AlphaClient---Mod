package com.alpharip.staffmod.askmentorbutton;
public final class MentorRequestResult {
    public enum Code { CREATED, UPDATED, NOT_FOUND, DUPLICATE_ID, INVALID_INPUT, INVALID_TRANSITION, ACCESS_UNCONFIRMED }
    private final Code code; private final MentorRequest request; private final String message;
    public MentorRequestResult(Code code, MentorRequest request, String message){this.code=code;this.request=request;this.message=message;}
    public Code getCode(){return code;} public MentorRequest getRequest(){return request;} public String getMessage(){return message;}
    public boolean isSuccess(){return code==Code.CREATED||code==Code.UPDATED;}
}