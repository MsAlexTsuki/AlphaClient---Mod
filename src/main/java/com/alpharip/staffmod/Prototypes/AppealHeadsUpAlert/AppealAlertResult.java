package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;

/** Result of an alert mutation. */
public final class AppealAlertResult {
 public enum Status { ACCEPTED, REJECTED, NOT_FOUND }
 private final Status status; private final String message; private final AppealAlert alert;
 private AppealAlertResult(Status s,String m,AppealAlert a){status=s;message=m;alert=a;}
 public static AppealAlertResult accepted(AppealAlert a){return new AppealAlertResult(Status.ACCEPTED,"accepted",a);}
 public static AppealAlertResult rejected(String m){return new AppealAlertResult(Status.REJECTED,m,null);}
 public static AppealAlertResult notFound(){return new AppealAlertResult(Status.NOT_FOUND,"alert not found",null);}
 public Status getStatus(){return status;} public String getMessage(){return message;} public AppealAlert getAlert(){return alert;} public boolean isAccepted(){return status==Status.ACCEPTED;}
}
