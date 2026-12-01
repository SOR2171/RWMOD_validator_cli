/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.h;
import java.util.ArrayList;
import java.util.Locale;

public final class g {
    final String a;
    public static ArrayList<g> b = new ArrayList<>();
    public static final g[] c = new g[0];
    public static final h d = new h(c);

    private g(String string2) {
        this.a = string2;
    }

    public String toString() {
        return this.a;
    }

    public static h a(String string2) {
        return g.a(string2, null);
    }

    public static h a(String string2, h h2) {
        if (string2 == null) {
            return h2;
        }
        if (string2.trim().equals("")) {
            return h2;
        }
        ArrayList<g> arrayList = new ArrayList<g>();
        for (String string3 : string2.split(",")) {
            g g2;
            if ((string3 = string3.trim()).equals("") || arrayList.contains(g2 = g.c(string3))) continue;
            arrayList.add(g2);
        }
        if (arrayList.size() == 0) {
            return h2;
        }
        h h3 = new h(arrayList.toArray(new g[0]));
        return h3;
    }


    public static g c(String string2) {
        string2 = string2.trim();
        string2 = string2.toLowerCase(Locale.ROOT);
        for (g g2 : b) {
            if (!g2.a.equals(string2)) continue;
            return g2;
        }
        g g3 = new g(string2);
        b.add(g3);
        return g3;
    }



    public static boolean a(h h2, h h3) {
        if (h3 == null) {
            return false;
        }
        g[] gArray = h2.a;
        int n2 = gArray.length;
        g[] gArray2 = h3.a;
        int n3 = gArray2.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n3; ++i3) {
                if (gArray[i2] != gArray2[i3]) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean a(g g2, h h2) {
        if (h2 == null) {
            return false;
        }
        g[] gArray = h2.a;
        int n2 = gArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (gArray[i2] != g2) continue;
            return true;
        }
        return false;
    }

}

