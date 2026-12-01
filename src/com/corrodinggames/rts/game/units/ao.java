package com.corrodinggames.rts.game.units;

import java.util.Locale;

public enum ao {
    NONE,
    LAND,
    BUILDING,
    AIR,
    WATER,
    HOVER,
    OVER_CLIFF,
    OVER_CLIFF_WATER;

    public static final ao a = NONE;
    public static final ao b = LAND;
    public static final ao c = BUILDING;
    public static final ao d = AIR;
    public static final ao e = WATER;
    public static final ao f = HOVER;
    public static final ao g = OVER_CLIFF;
    public static final ao h = OVER_CLIFF_WATER;

    public static ao a(String var0, String var1) {
        try {
            return ao.valueOf(var0.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            StringBuilder sb = new StringBuilder();
            for (ao v : ao.values()) {
                sb.append(", ").append(v.toString());
            }
            throw new IllegalArgumentException("Unknown movement type:'" + var0 + "' possible type:" + sb + " on key:" + var1);
        }
    }
}
