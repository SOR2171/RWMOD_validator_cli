package com.corrodinggames.rts.gameFramework.utility;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.gameFramework.m.e;

public final class y {
    public static Paint a() { return new Paint(); }
    public static boolean a(float x, float y) { return true; }
    public static boolean a(float x, float y, ao moveType) { return true; }
    public static boolean a(am u, float x, float y) { return true; }
    public static boolean b(am u, float x, float y) { return true; }
    public static boolean a(am u, boolean b, boolean c) { return false; }
    public static void a(am u, am target) {}
    public static void a(am u) {}
    public static void a(am u, float a, float b, int c) {}
    public static void a(am u, float a, boolean b) {}
    public static void a(am u, float a, boolean b, boolean c) {}
    public static void b(am u, float a, boolean b) {}
    public static void a(am u, int a, boolean b, boolean c) {}
    public static void b(am u, int a, boolean b) {}
    public static void a(am u, float a, int b, int c, boolean d) {}
    public static void a(n team, PointF out) { if (out != null) out.a(0.0f, 0.0f); }
    public static boolean b(Rect rect, int a) { return false; }
    public static boolean b(int a, int b) { return false; }
    public static boolean c(float a, float b) { return false; }
    public static boolean d(float a, float b) { return false; }
}
