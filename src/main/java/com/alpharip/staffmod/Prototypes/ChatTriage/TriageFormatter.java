package com.alpharip.staffmod.chattriage;
import java.text.SimpleDateFormat;import java.util.Date;import java.util.Locale;import java.util.TimeZone;
public final class TriageFormatter {
    public String format(TriageMessage message){
        if(message==null)return "";
        SimpleDateFormat format=new SimpleDateFormat("HH:mm:ss",Locale.ROOT);
        format.setTimeZone(TimeZone.getDefault());
        return "["+format.format(new Date(message.getTimestamp()))+"] ["+message.getLane().name()+"] "
                +(message.getSender().isEmpty()?"":message.getSender()+": ")+message.getText();
    }
}
