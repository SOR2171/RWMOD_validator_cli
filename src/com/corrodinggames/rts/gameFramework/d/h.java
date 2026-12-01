package com.corrodinggames.rts.gameFramework.d;

public enum h {
    verylow,
    low,
    high,
    veryhigh,
    critical;

    public static final h a = verylow;
    public static final h b = low;
    public static final h c = high;
    public static final h d = veryhigh;
    public static final h e = critical;

    public final boolean a(h other) {
        return other == null || ordinal() < other.ordinal();
    }
}
