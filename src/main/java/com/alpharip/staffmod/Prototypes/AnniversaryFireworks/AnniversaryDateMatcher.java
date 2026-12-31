package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.time.LocalDate;
import java.time.MonthDay;
public final class AnniversaryDateMatcher {
 public boolean matches(MonthDay anniversary,LocalDate currentDate){return anniversary!=null&&currentDate!=null&&anniversary.equals(MonthDay.from(currentDate));}
}
