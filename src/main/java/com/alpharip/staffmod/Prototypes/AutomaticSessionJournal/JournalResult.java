package com.alpharip.staffmod.automaticsessionjournal;

public final class JournalResult { private final JournalResultCode code; private final String detail; public JournalResult(JournalResultCode c,String d){code=c;detail=d;} public JournalResultCode getCode(){return code;} public String getDetail(){return detail;} public boolean isSuccess(){return code==JournalResultCode.SUCCESS;} }
