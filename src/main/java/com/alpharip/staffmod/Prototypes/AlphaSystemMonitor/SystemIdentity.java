package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

public final class SystemIdentity {
    private final String operatingSystem, architecture, javaVersion, javaVendor;
    public SystemIdentity(String operatingSystem, String architecture, String javaVersion, String javaVendor) {
        this.operatingSystem = safe(operatingSystem);
        this.architecture = safe(architecture);
        this.javaVersion = safe(javaVersion);
        this.javaVendor = safe(javaVendor);
    }
    private static String safe(String value) { return value == null ? "Unknown" : value; }
    public String getOperatingSystem() { return operatingSystem; }
    public String getArchitecture() { return architecture; }
    public String getJavaVersion() { return javaVersion; }
    public String getJavaVendor() { return javaVendor; }
}
