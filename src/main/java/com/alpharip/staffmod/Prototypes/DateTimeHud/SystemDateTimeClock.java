package com.alpharip.staffmod.prototypes.datetimehud;
import java.time.Instant;
public final class SystemDateTimeClock implements DateTimeClock { @Override public Instant now(){return Instant.now();} }
