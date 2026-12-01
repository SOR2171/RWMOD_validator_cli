/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.b_;

import com.corrodinggames.rts.game.units.custom.b_.c;
import com.corrodinggames.rts.game.units.custom.b_.d;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.t;
import com.corrodinggames.rts.gameFramework.utility.m;

public strictfp class g
extends t {
    String a;
    m b = new m();

    public g(String string2) {
        this.a = string2;
    }

    @Override
    public void a(l l2) throws bo {
        if (this.a != null) {
            String[] stringArray;
            for (String string2 : stringArray = this.a.split(",")) {
                d d2 = c.b(l2, string2 = string2.trim());
                if (d2 == null) {
                    throw new bo("Failed to find decal: " + string2);
                }
                this.b.add(d2);
            }
            this.a = null;
        }
    }

}

