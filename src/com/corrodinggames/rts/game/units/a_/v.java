package com.corrodinggames.rts.game.units.a_;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.as;

public class v extends s {
    as a;
    int b = 1;
    public v(as type) { this(type, 1, null); }
    public v(as type, int tech, c id) {
        super(id != null ? id.a() : "b_" + type.v());
        this.a = type;
        this.b = tech;
    }
    @Override public String b() { return a.e(); }
    @Override public String a() { return a.f(); }
    @Override public int c() { return a.c(); }
    @Override public int b(am u, boolean b) { return -1; }
    @Override public as i() { return a; }
    @Override public boolean g() { return true; }
    @Override public u e() { return u.b; }
    @Override public t f() { return t.e; }
}
