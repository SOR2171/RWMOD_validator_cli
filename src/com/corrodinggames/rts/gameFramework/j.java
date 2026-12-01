package com.corrodinggames.rts.gameFramework;

import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

public class j {
    static ConcurrentHashMap<String, Long> a = new ConcurrentHashMap<>();

    public static long a(String path, boolean cacheBypass) {
        Long cached = a.get(path);
        if (cached != null) {
            return cached;
        }
        long lm = new File(path).lastModified();
        if (!cacheBypass) {
            a.put(path, lm);
        }
        return lm;
    }
}
