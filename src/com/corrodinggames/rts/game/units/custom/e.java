/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.b_.i;
import com.corrodinggames.rts.game.units.custom.c;
import com.corrodinggames.rts.game.units.custom.d;
import com.corrodinggames.rts.game.units.custom.f;
import com.corrodinggames.rts.game.units.custom.j;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.utility.m;

public strictfp final class e {
    public f a;
    float b;
    float c;
    float d = 1.0f;
    boolean e = false;
    boolean f = false;
    boolean g;
    boolean h;
    boolean i;
    int j;
    float k = 0.0f;
    float l = 0.05f;
    j m;
    float[] n;

    public e(j j2) {
        this.m = j2;
    }


    public void a(f f2, int n2, boolean bl2) {
        if (f2 == null || !f2.a()) {
            return;
        }
        if ((this.i || this.f && this.e) && n2 <= this.j && (!bl2 || f2 != this.a)) {
            return;
        }
        this.i = true;
        if (f2 != this.a || bl2 || this.g) {
            float f3 = 0.0f;
            if (this.a != null && this.e) {
                f3 = this.a.i;
            }
            this.a = f2;
            this.j = n2;
            this.c();
            this.f = bl2;
            this.h = !bl2;
            this.b = -1.0f;
            this.c = -1.0f;
            this.d = 1.0f;
            this.g = false;
            float f4 = f2.h;
            if (f3 > f4) {
                f4 = f3;
            }
            if (f4 > 0.0f) {
                this.k = 1.0f;
                this.l = f4;
            } else {
                this.k = 0.0f;
            }
        }
        this.e = true;
    }




    void c() {
        m m2 = this.a.l;
        if (this.n == null || this.n.length < m2.size()) {
            this.n = new float[m2.size()];
        }
        for (int i2 = 0; i2 < m2.size(); ++i2) {
            i i3;
            c c2 = (c)m2.get(i2);
            d d2 = c2.a;
            if (d2 == com.corrodinggames.rts.game.units.custom.d.b) {
                this.n[i2] = this.m.c;
                continue;
            }
            if (d2 == com.corrodinggames.rts.game.units.custom.d.a) {
                this.n[i2] = -99.0f;
                continue;
            }
            if (d2 == com.corrodinggames.rts.game.units.custom.d.c) {
                if (this.m.dT != null && c2.b < this.m.dT.length) {
                    i3 = this.m.dT[c2.b];
                    this.n[i2] = i3.p;
                    continue;
                }
                this.n[i2] = 0.0f;
                com.corrodinggames.rts.gameFramework.l.b("setBaseBlendValues: Target leg out of range for: " + this.m.dt().i());
                continue;
            }
            if (d2 == com.corrodinggames.rts.game.units.custom.d.d) {
                if (this.m.dT == null || c2.b >= this.m.dT.length) continue;
                i3 = this.m.dT[c2.b];
                this.n[i2] = i3.q;
                continue;
            }
            if (d2 == com.corrodinggames.rts.game.units.custom.d.e) {
                if (this.m.dT == null || c2.b >= this.m.dT.length) continue;
                this.n[i2] = this.m.dT[c2.b].r = com.corrodinggames.rts.gameFramework.f.a(this.m.dT[c2.b].r, false);
                continue;
            }
            if (d2 == com.corrodinggames.rts.game.units.custom.d.f) {
                if (this.m.dT == null || c2.b >= this.m.dT.length) continue;
                this.n[i2] = this.m.dT[c2.b].d;
                continue;
            }
            if (d2 == com.corrodinggames.rts.game.units.custom.d.j) {
                if (this.m.dT == null || c2.b >= this.m.dT.length) continue;
                this.n[i2] = this.m.dT[c2.b].s;
                continue;
            }
            if (d2 == com.corrodinggames.rts.game.units.custom.d.i) continue;
            this.n[i2] = 0.0f;
            com.corrodinggames.rts.gameFramework.l.b("Unsupported blend type:" + (Object)((Object)d2));
        }
    }



}

