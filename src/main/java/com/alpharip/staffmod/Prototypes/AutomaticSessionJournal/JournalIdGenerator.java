package com.alpharip.staffmod.automaticsessionjournal;

import java.util.UUID; public final class JournalIdGenerator { public String next(){return UUID.randomUUID().toString();} }
