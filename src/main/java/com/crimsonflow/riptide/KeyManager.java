package com.crimsonflow.riptide;

import java.util.HashMap;
import java.util.Map;

public class KeyManager {
    private static boolean authorized = false;
    private static long expireTime = 0L;

    private static final long HOUR = 60L * 60L * 1000L;
    private static final Map<String, Long> VALID_KEYS = new HashMap<>();

    static {
        VALID_KEYS.put("CRIMSON-FLOW-123", 12L * HOUR);
        VALID_KEYS.put("SMARTRIPTIDE-VIP", 24L * HOUR);
        VALID_KEYS.put("RIPTIDE-PRO-2025", 72L * HOUR);
    }

    public static boolean isAuthorized() {
        if (!authorized) return false;
        if (System.currentTimeMillis() > expireTime) {
            authorized = false;
            return false;
        }
        return true;
    }

    public static boolean checkKey(String key) {
        for (Map.Entry<String, Long> entry : VALID_KEYS.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(key)) {
                authorized = true;
                expireTime = System.currentTimeMillis() + entry.getValue();
                return true;
            }
        }
        return false;
    }

    public static long getRemainingTime() {
        if (!authorized) return 0;
        return Math.max(expireTime - System.currentTimeMillis(), 0);
    }
}
