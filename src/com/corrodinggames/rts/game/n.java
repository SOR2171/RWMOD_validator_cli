package com.corrodinggames.rts.game;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.g;
import com.corrodinggames.rts.game.units.custom.h;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.t;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.m.e;
import java.util.ArrayList;

public class n {
    public static int c = 10;
    public static final n h = new n(-2);
    public static final n i = new n(-1);
    public int k = -1;
    public String v = "Player";
    public boolean w = false;
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    public boolean m;
    public boolean n;
    public double o = 4000.0;
    public double p = 0.0;
    public int q = 0;
    public int r;
    public y s;
    public y t;
    public VariableScope bI = new VariableScope();

    public n() {}
    public n(int id) {
        this.k = id;
        this.s = new t(true);
        this.s.b(this);
        this.t = this.s;
    }

    public static void P() {}
    public static ArrayList<n> c() { return new ArrayList<n>(); }
    public static n[] d() { return new n[0]; }
    public h U() { return null; }
    public com.corrodinggames.rts.game.units.custom.e_.f V() { return am; }
    public com.corrodinggames.rts.game.units.custom.e_.f am = new com.corrodinggames.rts.game.units.custom.e_.f();
    public String h() { return v; }
    public static n k(int id) { return id == -1 ? i : new n(id); }
    public static void c(am u) {}
    public static void b(am u) {}
    public static void a(am u) {}
    public boolean b() { return false; }
    public static e[] a(e img, o mode, boolean recolor) {
        e[] arr = new e[10];
        for (int idx = 0; idx < arr.length; idx++) arr[idx] = img;
        return arr;
    }

    public int a(boolean b1, boolean b2) { return 0; }
    public int a(g tag, boolean b1, boolean b2) { return 0; }
    public int b(g tag, boolean b1, boolean b2) { return 0; }
    public int c(g tag, boolean b1, boolean b2) { return 0; }
    public int w() { return 0; }
    public int x() { return 0; }
    public int s() { return 0; }
    public int K() { return -16711936; }
    public void W() {}
    public int R() { return 0; }
    public boolean a(double v) { return true; }
    public void b(double v) {}
    public void b(int v) {}
    public boolean g(int v) { return true; }
    public void b(h tags) {}
    public void c(h tags) {}
    public double c(com.corrodinggames.rts.game.units.custom.e_.a res) { return 0.0; }
    public boolean d(n other) { return false; }
    public boolean c(n other) { return false; }
    public boolean a(q rel, n other) { return false; }
}
