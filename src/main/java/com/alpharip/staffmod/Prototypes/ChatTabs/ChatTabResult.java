package com.alpharip.staffmod.chattabs;
public final class ChatTabResult {
    private final ChatTabStatus status;
    private final String message;
    public ChatTabResult(ChatTabStatus s,
    String m){
        if(s==null)throw new IllegalArgumentException("status");
        status=s;
        message=m==null?"":m;
    }
    public ChatTabStatus getStatus(){
        return status;
    }
    public String getMessage(){
        return message;
    }
    public boolean isSuccess(){
        return status==ChatTabStatus.SUCCESS;
    }
}
