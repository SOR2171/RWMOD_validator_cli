package com.corrodinggames.rts.gameFramework.m;

import com.corrodinggames.rts.game.o;

public class e {
    public e[] a;
    public e[] b;
    public e[] c;
    private static int x;
    public int d;
    public int e;
    public int p = 32;
    public int q = 32;
    public int r = 16;
    public int s = 16;
    public float t = 16f;
    public float u = 16f;
    public boolean v;
    public boolean o = false;
    public boolean m = false;

    public e() {
        this.d = x++;
        this.e = 1;
    }

    public e(int width, int height) {
        this();
        this.p = Math.max(1, width);
        this.q = Math.max(1, height);
        this.g();
    }

    public void g() {
        this.r = this.p / 2;
        this.s = this.q / 2;
        this.t = this.p / 2.0f;
        this.u = this.q / 2.0f;
    }



    public void a(boolean b) { this.o = b; }
    public boolean A() { return false; }
    public int l() { return this.q; }
    public int m() { return this.p; }
    public int u() { return this.p * this.q * 8; }
    public void z() {}
    public void w() {}
    public void t() {}
}
