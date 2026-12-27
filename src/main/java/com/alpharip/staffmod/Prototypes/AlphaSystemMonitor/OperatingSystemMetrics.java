package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.lang.management.ManagementFactory;
import java.lang.reflect.Method;

/** Reflective bridge for optional com.sun.management OperatingSystemMXBean methods. */
final class OperatingSystemMetrics {
    private OperatingSystemMetrics() { }
    static Double read(String methodName) {
        try {
            Object bean = ManagementFactory.getOperatingSystemMXBean();
            Class<?> api = Class.forName("com.sun.management.OperatingSystemMXBean");
            Method method = api.getMethod(methodName);
            Object result = method.invoke(bean);
            if (result instanceof Number) {
                double value = ((Number) result).doubleValue();
                return value < 0.0d ? null : Double.valueOf(value);
            }
        } catch (Exception ignored) { }
        return null;
    }
}
