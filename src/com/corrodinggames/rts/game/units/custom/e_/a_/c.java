/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.e_.a_;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.bb;
import com.corrodinggames.rts.game.units.custom.e_.a_.a;
import com.corrodinggames.rts.game.units.custom.e_.b;

public class c
extends a {
    public c() {
        this.u = true;
        this.t = true;
        this.b = "credits";
        this.c = bb.a("$");
        this.o = true;
        this.q = com.corrodinggames.rts.game.units.custom.e_.b.b;
    }

    @Override
    public double a(am am2) {
        return am2.bX.o;
    }



}

