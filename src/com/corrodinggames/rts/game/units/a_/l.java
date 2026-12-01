package com.corrodinggames.rts.game.units.a_;

import com.corrodinggames.rts.game.units.as;

public class l extends s {
    as a;
    public l(as type) { super("c_" + type.v()); this.a = type; }
    @Override public String b() { return a.e(); }
    @Override public int c() { return a.c(); }
    @Override public as i() { return a; }
    @Override public boolean g() { return false; }
}
