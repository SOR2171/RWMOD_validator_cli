package com.corrodinggames.rts.game.units.a_;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.as;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.h;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.f_.ae;
import com.corrodinggames.rts.gameFramework.m.e;
import java.util.ArrayList;

public abstract class s implements Comparable<s> {
    public float g = -999.0f;
    public a h = com.corrodinggames.rts.game.units.a_.a.a;
    public static final c i = c.a;
    private c a;
    private b b;

    public s(int id) { this.a(String.valueOf(id)); }
    public s(String id) { this.a(id); }
    public s(c id) { this.e(id); }

    public final void a(String id) { this.a = c.a(id); }
    public final void e(c id) { this.a = id; }
    public final c N() { return this.a; }
    public c z() { return this.N(); }
    public final String O() { return this.a == null ? "<null index>" : this.a.a(); }
    public final boolean d(c other) { return this.a == other; }
    public static boolean b(c v) { return v == null || v == i; }
    public static boolean c(c v) { return !b(v); }
    public static boolean a(s a, s b) { return a == b; }

    public float m_() {
        if (this instanceof o) return -100.0f;
        if (this.g != -999.0f) return this.g;
        as u = this.i();
        return u != null && this.g() ? u.g() : 1.0f;
    }

    @Override
    public int compareTo(s o) { return this.a(o); }

    public int a(s other) {
        if (other == null) return 0;
        float d = this.m_() - other.m_();
        return d < 0.0f ? -1 : (d > 0.0f ? 1 : 0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o != null && o.getClass() == this.getClass()) {
            s other = (s) o;
            return this.a != null && this.a.equals(other.a);
        }
        return false;
    }

    public abstract String b();
    public String d() { return b(); }
    public abstract String a();
    public abstract int c();
    public abstract int b(am u, boolean b);
    public abstract as i();
    public abstract boolean g();
    public abstract u e();
    public abstract t f();

    public h P() { return null; }
    public String d(am u) { return this.b(); }
    public String e(am u) { return this.a(); }
    public b B() {
        b v = this.h.a();
        if (v != null) return v;
        int cost = this.c();
        if (cost == 0) return com.corrodinggames.rts.game.units.custom.d_.b.a;
        if (this.b == null || this.b.a() != cost) {
            this.b = com.corrodinggames.rts.game.units.custom.d_.b.a(cost);
        }
        return this.b;
    }
    public b r_() { return this.h.b(); }
    public boolean n_() { return false; }
    public boolean g(am u) { return this.h.b(u); }
    public String j(am u) { return this.h.c(u); }
    public void a(am u1, am u2) { this.h.a(u1, u2); }
    public boolean d(am u, boolean b) { return true; }
    public boolean k(am u) { return false; }
    public boolean l(am u) { return false; }
    public boolean a(am u, boolean b) { return true; }
    public boolean r(am u) { return this.b(u); }
    public boolean u(am u) { return this.h.a(u); }
    public boolean b(am u) { return this.h.a(u, false); }
    public boolean a(am u, n team) { return false; }
    public boolean u() { return false; }
    public boolean h() { return false; }
    public boolean C() { return false; }
    public boolean D() { return true; }
    public boolean A() { return false; }
    public as y() { return null; }
    public as E() { return null; }
    public boolean F() { return false; }
    public int t() { return 1; }
    public boolean o() { return false; }
    public boolean m(am u) { return false; }
    public boolean n(am u) { return false; }
    public com.corrodinggames.rts.game.units.custom.a_.e v(am u) { return null; }
    public boolean h_() { return true; }
    public String w(am u) { return this.d(u); }
    public void a(am u, ae text, Paint p1, Paint p2) {}
    public void a(am u, ae text) {}
    public boolean c(am u, boolean b) { return false; }
    public void f(am u) {}
    public e j() { return null; }
    public e h(am u) { return null; }
    public int J() { return Color.a(100, 255, 255, 255); }
    public Rect v() { return null; }
    public am i(am u) { return null; }
    public boolean s(am u) { return true; }
    public boolean t(am u) { return true; }
    public boolean a(am u) { return this.h.d(u); }
    public boolean s() { return false; }
    public boolean o(am u) { return true; }
    public boolean G() { return false; }
    public void c(am u) {}
    public float l() { return 1.0f; }
    public int m() { return -1; }
    public boolean H() { return false; }
    public boolean I() { return false; }
    public boolean x() { return false; }
    public float p(am u) { return -1.0f; }
    public ArrayList q(am u) { return null; }
    public boolean o_() { return false; }
    public boolean Q() { return false; }
    public void a(y u) {}
    public boolean a(float x, float y) { return false; }
    public boolean p() { return false; }
}
