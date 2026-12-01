package com.corrodinggames.rts.game.units.a_;

import com.corrodinggames.rts.gameFramework.j_.as;
import java.io.IOException;
import java.util.HashMap;

public class c {
    private static final HashMap<String, c> c = new HashMap<String, c>();
    public static final c a = a("-1");
    String b;

    public static c a(String s) {
        c v = c.get(s);
        if (v != null) return v;
        v = new c(s);
        c.put(s, v);
        return v;
    }

    public String a() { return this.b; }
    private c(String s) { this.b = s; }

    public static void a(as out, c val) throws IOException {
        out.b(val != null ? val.b : null);
    }

    public static c a(com.corrodinggames.rts.gameFramework.j_.k in) throws IOException {
        String s = in.j();
        return s != null ? a(s) : null;
    }

    public final boolean a(c other) { return this == other; }

    @Override public boolean equals(Object o) { return this == o; }
    @Override public int hashCode() { return this.b.hashCode(); }
    @Override public String toString() { return "ActionId(" + this.b + ")"; }
}
