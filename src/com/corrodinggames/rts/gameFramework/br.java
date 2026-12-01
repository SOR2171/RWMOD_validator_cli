/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.gameFramework.f;

public final class br {
    public static int c = 40;


    public static final long a() {
        return System.nanoTime();
    }

    public static final float a(long l2) {
        return (float)(System.nanoTime() - l2) / 1000000.0f;
    }



    public static final String a(double d2) {
        return "" + com.corrodinggames.rts.gameFramework.f.a(d2, 3) + "ms";
    }




}

