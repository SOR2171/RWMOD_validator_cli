/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.a_.s;
import com.corrodinggames.rts.game.units.a_.w;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.utility.m;

public strictfp class u {
    m<String> a = new m<>();
    m<s> b;
    String c;
    String d;

    public void a(l l2) {
    }

    public void b(l l2) throws bo {
        m<s> m2 = new m<>();
        for (String string2 : this.a) {
            s s2 = l2.h(string2);
            if (s2 == null) {
                throw new bo("[" + this.d + "]" + this.c + " Could not find action:" + string2 + " on unit: " + l2.b());
            }
            if (s2 instanceof w) {
                m2.add((w)s2);
                continue;
            }
            throw new bo("[" + this.d + "]" + this.c + " Action:" + string2 + " on unit: " + l2.b() + " doesn't have the right type");
        }
        this.b = m2;
    }



}

