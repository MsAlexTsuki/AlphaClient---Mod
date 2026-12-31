package com.alpharip.staffmod.Prototypes.AnonymousStaffFeedback;

public final class AnonymousFeedbackPrivacyPolicy {
 public boolean storesSubmitterIdentity(){return false;}
 public boolean storesNetworkAddress(){return false;}
 public boolean includesIdentityFields(AnonymousFeedbackEntry entry){return false;}
 public String getNotice(){return "Feedback entries do not contain a submitter identity or network address in this prototype. Anonymity cannot be guaranteed outside this data model; host logging and surrounding client/server infrastructure must be reviewed separately.";}
}
