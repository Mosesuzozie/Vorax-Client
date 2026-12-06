package com.vorax.data;
public final class ServerStats {
    public static double tps = 20.0; public static String balance = "$0"; public static long lastWorldTime = 0; public static long lastUpdateMs = 0;
    public static void updateWorldTime(long time) {
        long now = System.currentTimeMillis();
        if (lastWorldTime != 0) {
            long deltaMs = now - lastUpdateMs;
            if (deltaMs > 0) { double calculated = 20.0 * (1000.0 / deltaMs); tps = Math.min(20.0, (tps * 0.9) + (calculated * 0.1)); }
        } lastWorldTime = time; lastUpdateMs = now;
    }
}
