package com.alpharip.staffmod.automaticreadymessage;

public final class ReadyMessageResult { private final ReadyMessageResultCode code; private final String message; private final ReadyMessageDispatchResult dispatch; public ReadyMessageResult(ReadyMessageResultCode c,String m,ReadyMessageDispatchResult d){code=c;message=m;dispatch=d;} public ReadyMessageResultCode getCode(){return code;} public String getMessage(){return message;} public ReadyMessageDispatchResult getDispatch(){return dispatch;} public boolean wasSent(){return code==ReadyMessageResultCode.SENT;} }
