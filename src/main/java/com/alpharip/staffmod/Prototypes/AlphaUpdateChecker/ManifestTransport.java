package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

import java.io.IOException;
public interface ManifestTransport {
    String fetch(String manifestUrl, int connectTimeoutMillis, int readTimeoutMillis, int maxBytes) throws IOException;
}
