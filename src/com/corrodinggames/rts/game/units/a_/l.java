package com.corrodinggames.rts.game.units.a_;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.as;

public class l extends s {
    as a;
    public l(as type) { super("c_" + type.v()); this.a = type; }
    @Override public String b() { return a.e(); }
    @Override public String a() { return a.f(); }
    @Override public int c() { return a.c(); }
    @Override public int b(am u, boolean b) { return -1; }
    @Override public as i() { return a; }
    @Override public boolean g() { return false; }
    @Override public u e() { return u.c; }
    @Override public t f() { return t.d; }
}
