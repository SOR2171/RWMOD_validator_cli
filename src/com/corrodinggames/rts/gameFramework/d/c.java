package com.corrodinggames.rts.gameFramework.d;

import com.corrodinggames.rts.gameFramework.w;

public class c {
    public static g[] s = new g[20];
    private static final String[] STRIP_NAMES = new String[]{
        "effects", "explode_big", "light_50", "flame", "dust",
        "smoke_black", "shockwave", "fire", "lava_bubble", "effects2",
        "plasma_shot", "shockwave_large", "explode_bits", "explode_big2", "explode_bits_bug",
        "projectiles", "projectiles2", "effects3", "smoke_white", "shockwave2"
    };

    static {
        for (int i = 0; i < STRIP_NAMES.length; i++) {
            g strip = new g();
            strip.a = STRIP_NAMES[i];
            strip.i = new com.corrodinggames.rts.gameFramework.m.e(64, 64);
            strip.j = new com.corrodinggames.rts.gameFramework.m.e(64, 64);
            s[i] = strip;
        }
    }

    public int a(String name) {
        for (int i = 0; i < s.length; i++) {
            if (s[i] != null) {
                if (s[i].a != null && s[i].a.equalsIgnoreCase(name)) {
                    return i;
                }
                if (("" + i).equals(name)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public void a() {}
    public void b() {}
    public void b(h p) {}
    public e a(h p) { return null; }
    public void a(float x, float y, float z) {}
    public void a(float x, float y, float z, float dx, float dy) {}
    public e b(float x, float y, float z) { return null; }
    public e c(float x, float y, float z) { return null; }
    public e a(float x, float y, float z, float dx, float dy, float dz) { return null; }
    public e a(float x, float y, float z, float size) { return null; }
    public e a(float x, float y, float z, float a, int color) { return null; }
    public e b(float x, float y, float z, float a, int color) { return null; }
    public e a(float x, float y, float z, float a, int b, int c) { return null; }
    public e c(float x, float y, float z, float a, int color) { return null; }
    public static void a(e eff, w obj) {}
    public e a(w obj, int n) { return null; }
    public e a(w obj, int n, float f) { return null; }
    public e a(float x, float y, float z, int n) { return null; }
    public e b(float x, float y, float z, int n) { return null; }
    public e b(float x, float y, float z, float size) { return null; }
    public e a(float x, float y, float z, int n, float f1, float f2) { return null; }
    public void a(float x, float y, float z, int n, float f1, float f2, float f3) {}
    public e c(float x, float y, float z, int n) { return null; }
    public e d(float x, float y, float z, int n) { return null; }
    public e d(float x, float y, float z) { return null; }
    public e e(float x, float y, float z) { return null; }
    public e b(float x, float y, float z, float a, float b) { return null; }
    public e f(float x, float y, float z) { return null; }
    public e a(float x, float y, float z, d type, boolean b, h prio) { return null; }
    public e b(float x, float y, float z, d type, boolean b, h prio) { return null; }
}
