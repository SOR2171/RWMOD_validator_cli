package com.corrodinggames.rts.game.units.a_;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.as;

public class g extends w {
    public s a;
    public com.corrodinggames.rts.game.units.y b;

    public g(s a, com.corrodinggames.rts.game.units.y b) {
        super(a.N().a());
        this.a = a;
        this.b = b;
    }

    public g(s a, com.corrodinggames.rts.game.units.y b, c id) {
        this(a, b);
    }

    @Override public String b() { return a.b(); }
    @Override public String a() { return a.a(); }
    @Override public int c() { return a.c(); }
    @Override public as i() { return a.i(); }
    @Override public boolean g() { return a.g(); }
    @Override public t f() { return a.f(); }
}
