package com.alpharip.staffmod.autocommandsonjoin;

import java.util.Locale;
public final class ServerIdentityNormalizer {
 public String normalize(String s){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException("Server identifier is required.");return s.trim().toLowerCase(Locale.ROOT);}
}