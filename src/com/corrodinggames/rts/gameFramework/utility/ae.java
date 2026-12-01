/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.utility.af;
import com.corrodinggames.rts.gameFramework.utility.ag;

public class ae {
    static Object a = new Object();
    static ag b = new ag();
    static af c;

    public static boolean a() {
        return false;
    }

    public static af a(String string2) {
        if (ag.i(string2)) {
            return b;
        }
        return null;
    }

    public static af b(String string2) {
        return null;
    }

    public static void c(String string2) {
        if (b != null && ag.i(string2)) {
            b.k(string2);
        }
    }

    public static void b() {
        if (b != null) {
            b.a();
        }
        if (c != null) {
            c.a();
        }
    }
}

