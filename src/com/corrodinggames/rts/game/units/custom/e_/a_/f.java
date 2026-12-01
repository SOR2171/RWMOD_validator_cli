/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.e_.a_;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.bb;
import com.corrodinggames.rts.game.units.custom.e_.a_.a;

public class f
extends a {
    public f() {
        this.u = true;
        this.t = true;
        this.b = "shield";
        this.c = bb.a("shield");
    }

    @Override
    public double a(am am2) {
        return am2.cx;
    }


}

