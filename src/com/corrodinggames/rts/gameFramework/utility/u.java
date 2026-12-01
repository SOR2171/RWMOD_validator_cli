package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.game.units.am;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;

public final class u extends AbstractList<am> implements Serializable, Cloneable, RandomAccess {
    public static final am[] a = new am[0];
    public int b;
    public transient am[] c = a;

    public am[] a() { return this.c; }
    public boolean a(am u) {
        if (b == c.length) {
            am[] n = new am[b + (b < 6 ? 12 : b >> 1)];
            System.arraycopy(c, 0, n, 0, b);
            c = n;
        }
        c[b++] = u;
        return true;
    }
    public void b(am u) { a(u); }
    @Override public am get(int idx) { return c[idx]; }
    @Override public int size() { return b; }
    @Override public boolean add(am u) { return a(u); }
}
