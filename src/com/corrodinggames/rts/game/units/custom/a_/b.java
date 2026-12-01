/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_;

import com.corrodinggames.rts.game.units.a_.a;

public class b
extends a {
    public a b;
    public com.corrodinggames.rts.game.units.custom.d_.b c;
    public com.corrodinggames.rts.game.units.custom.d_.b d;

    public b(a a2) {
        this.b = a2;
    }





    @Override
    public com.corrodinggames.rts.game.units.custom.d_.b a() {
        if (this.c != null) {
            return this.c;
        }
        return this.b.a();
    }

    @Override
    public com.corrodinggames.rts.game.units.custom.d_.b b() {
        if (this.d != null) {
            return this.d;
        }
        return this.b.b();
    }

}

