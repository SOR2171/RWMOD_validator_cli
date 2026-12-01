package com.corrodinggames.rts.game.units.a_;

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




    @Override public boolean equals(Object o) { return this == o; }
    @Override public int hashCode() { return this.b.hashCode(); }
    @Override public String toString() { return "ActionId(" + this.b + ")"; }
}
