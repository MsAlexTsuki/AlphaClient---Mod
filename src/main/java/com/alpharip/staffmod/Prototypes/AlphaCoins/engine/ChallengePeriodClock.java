package com.alpharip.staffmod.AlphaCoins.engine;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAdjusters;

/** Central period-boundary rules. All boundaries use Amsterdam civil time and DST rules. */
public final class ChallengePeriodClock {
    public static final ZoneId ZONE = ZoneId.of("Europe/Amsterdam");

    public String key(ChallengePeriod period, ZonedDateTime now) {
        if (period == null || now == null) throw new IllegalArgumentException("Period and time are required.");
        LocalDate date = now.withZoneSameInstant(ZONE).toLocalDate();
        switch (period) {
            case DAILY: return date.toString();
            case WEEKLY: return date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).toString();
            case MONTHLY: return YearMonth.from(date).toString();
            case LIFETIME: return "lifetime";
            default: throw new IllegalArgumentException("Unsupported period: " + period);
        }
    }

    public ZonedDateTime nextReset(ChallengePeriod period, ZonedDateTime now) {
        if (period == null || now == null || period == ChallengePeriod.LIFETIME) {
            throw new IllegalArgumentException("A timed period and current time are required.");
        }
        ZonedDateTime local = now.withZoneSameInstant(ZONE);
        LocalDate date = local.toLocalDate();
        LocalDate next;
        switch (period) {
            case DAILY: next = date.plusDays(1); break;
            case WEEKLY:
                next = date.with(TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));
                if (!next.isAfter(date)) next = next.plusWeeks(1);
                break;
            case MONTHLY: next = YearMonth.from(date).plusMonths(1).atDay(1); break;
            default: throw new IllegalArgumentException("Unsupported period: " + period);
        }
        return next.atStartOfDay(ZONE);
    }
}
