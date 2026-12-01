package com.corrodinggames.rts.game.units.a_;

import com.corrodinggames.rts.game.units.as;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.h;

public abstract class s implements Comparable<s> {
    public float g = -999.0f;
    public a h = com.corrodinggames.rts.game.units.a_.a.a;
    public static final c i = c.a;
    private c a;
    private b b;

    public s(String id) { this.a(id); }

    public final void a(String id) { this.a = c.a(id); }
    public final c N() { return this.a; }
    public final boolean d(c other) { return this.a == other; }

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
    public abstract int c();
    public abstract as i();
    public abstract boolean g();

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
}
