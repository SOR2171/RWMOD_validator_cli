/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_;

import com.corrodinggames.rts.game.units.a_.w;
import com.corrodinggames.rts.game.units.as;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.a_.e;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.h;
import com.corrodinggames.rts.game.units.custom.v;

public class g
extends w {
    public d a;
    public v b;
    public e c = e.b;

    public g(d d2, v v2) {
        super((String)null);
        String string2 = "";
        if (d2.k != null) {
            string2 = string2 + d2.k;
        }
        string2 = string2 + "_" + d2.a;
        if (d2.b != null) {
            string2 = d2.b;
        }
        this.a(string2);
        this.a = d2;
        this.b = v2;
        if (d2.J != null) {
            this.b = d2.J;
        }
        this.c = d2.aN;
        if (this.c == e.a) {
            boolean bl2 = false;
            boolean bl3 = false;
            if (d2.ag != null && d2.ah == null) {
                bl3 = true;
            }
            if (d2.q.d()) {
                bl2 = true;
                this.c = e.c;
            }
            this.c = bl2 && !bl3 ? e.c : e.d;
            if (d2.I != null) {
                this.c = e.e;
            }
        }
    }














    @Override
    public b r_() {
        b b2 = this.h.b();
        if (b2 != null) {
            return b2;
        }
        return this.a.r;
    }



    @Override
    public String b() {
        String string2 = null;
        if (this.a.d != null) {
            string2 = this.a.d.b();
        }
        return string2;
    }







    @Override
    public b B() {
        b b2 = this.h.a();
        if (b2 != null) {
            return b2;
        }
        return this.a.q;
    }

    @Override
    public int c() {
        return this.B().a();
    }

    @Override
    public as i() {
        if (this.b == null) {
            return null;
        }
        return this.b.c();
    }




    @Override
    public boolean g() {
        return this.a.J != null;
    }















}

