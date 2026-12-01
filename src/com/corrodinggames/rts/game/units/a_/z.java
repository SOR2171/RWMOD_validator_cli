package com.corrodinggames.rts.game.units.a_;

import com.corrodinggames.rts.game.units.as;

public class z extends s {
    as a;
    public z(as type) { super("u_" + type.v()); this.a = type; }
    @Override public String b() { return a.e(); }
    @Override public int c() { return 0; }
    @Override public as i() { return a; }
    @Override public boolean g() { return false; }
}
