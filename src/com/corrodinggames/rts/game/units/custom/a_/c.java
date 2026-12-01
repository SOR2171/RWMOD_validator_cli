/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_;

import com.corrodinggames.rts.game.units.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.aj;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.p;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.l;

public class c
extends a {
    public LogicBoolean b;
    public LogicBoolean c;
    public aj d;
    public LogicBoolean e;
    public aj f;
    public LogicBoolean g;
    public aj h;
    public boolean i;
    public LogicBoolean j;
    public b k;
    public b l;
    public b m;

    public static a a(d d2) {
        boolean bl2 = false;
        if (d2.z != null && d2.z != LogicBoolean.falseBoolean) {
            bl2 = true;
        }
        if (d2.B != null && d2.B != LogicBoolean.falseBoolean) {
            bl2 = true;
        }
        if (d2.D != null && d2.D != LogicBoolean.falseBoolean) {
            bl2 = true;
        }
        if (d2.v != null && d2.v != LogicBoolean.trueBoolean) {
            bl2 = true;
        }
        if (d2.aF != null && d2.aF != LogicBoolean.falseBoolean) {
            bl2 = true;
        }
        if (d2.ae != null) {
            bl2 = true;
        }
        if (d2.q != null) {
            bl2 = true;
        }
        if (!bl2) {
            return com.corrodinggames.rts.game.units.a_.a.a;
        }
        c c2 = new c();
        c2.c = d2.z;
        c2.d = d2.A;
        c2.e = d2.B;
        c2.f = d2.C;
        c2.g = d2.D;
        c2.h = d2.E;
        c2.b = d2.v;
        c2.j = d2.aF;
        c2.l = d2.ae;
        c2.k = d2.q;
        c2.m = d2.r;
        c2.i = d2.y;
        return c2;
    }

    public static a a(p p2) {
        boolean bl2 = false;
        if (p2.f != null && p2.f != LogicBoolean.falseBoolean) {
            bl2 = true;
        }
        if (!bl2) {
            return com.corrodinggames.rts.game.units.a_.a.a;
        }
        c c2 = new c();
        c2.c = p2.f;
        c2.d = aj.a(p2.g);
        return c2;
    }








    @Override
    public b a() {
        return this.k;
    }

    @Override
    public b b() {
        return this.m;
    }
}

