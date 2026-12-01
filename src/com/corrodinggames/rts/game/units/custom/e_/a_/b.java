/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.e_.a_;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.bb;
import com.corrodinggames.rts.game.units.custom.e_.a_.a;

public class b
extends a {
    public b() {
        this.u = true;
        this.t = true;
        this.b = "ammo";
        this.c = bb.a("ammo");
    }

    @Override
    public double a(am am2) {
        return am2.cE;
    }


}

