/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.b.b;
import com.corrodinggames.rts.game.units.custom.bf;
import com.corrodinggames.rts.game.units.custom.bg;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.g;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.m;

public final class be {
    m<g> a = new m<>();
    m<bg> b = new m<>();
    boolean c;
    boolean d;
    public static final bf e = new bf();

    public static be a(l l2, ab ab2) throws bo {
        be be2 = new be();
        be2.b(l2, ab2);
        if (be2.b.size() == 0) {
            return null;
        }
        for (g g2 : be2.a) {
            if (g2 == null) continue;
            int n2 = 0;
            bg bg2 = null;
            for (bg bg3 : be2.b) {
                if (bg3.b != g2) continue;
                ++n2;
                bg2 = bg3;
            }
            if (n2 != 1) continue;
            l2.r("[placementRule_" + bg2.a + "]anyRuleInGroup: No other rule with this same group name found");
        }
        return be2;
    }

    public void b(l l2, ab ab2) throws bo {
        for (String string2 : ab2.e("placementRule_")) {
            String string3 = string2.substring("placementRule_".length());
            bg bg2 = new bg();
            bg2.a = string3;
            bg2.a(l2, ab2, string2);
            if (!bg2.a()) continue;
            if (!this.a.contains(bg2.b)) {
                this.a.add(bg2.b);
            }
            if (bg2.n) {
                if (!bg2.p) {
                    this.c = true;
                } else {
                    this.d = true;
                }
            }
            this.b.add(bg2);
        }
    }




}

