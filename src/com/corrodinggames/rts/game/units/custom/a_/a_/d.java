/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.o;
import com.corrodinggames.rts.gameFramework.utility.ab;

public class d
extends a {
    boolean a;
    boolean b;
    o c;
    o d;
    boolean e;
    int f = Integer.MIN_VALUE;
    int g = Integer.MIN_VALUE;

    public static void a(l l2, ab ab2, String string2, String string3, com.corrodinggames.rts.game.units.custom.a_.d d2, String string4, boolean bl2) {
        boolean bl3 = ab2.a(string2, string3 + "finishPlayingLastAnimation", (Boolean)false);
        boolean bl4 = ab2.a(string2, string3 + "stopLastAnimation", (Boolean)false);
        o o2 = l2.a(ab2.b(string2, string3 + "playAnimation", (String)null), (o)null);
        o o3 = l2.a(ab2.b(string2, string3 + "playAnimationIfNotPlaying", (String)null), (o)null);
        if (o2 != null && o3 != null) {
            throw new RuntimeException("Cannot use playAnimation and playAnimationIfNotPlaying at same time");
        }
        if (bl4 && bl3) {
            throw new RuntimeException("Cannot use stopLastAnimation and finishPlayingLastAnimation at same time");
        }
        if (o2 != null || o3 != null || bl3 || bl4) {
            d d3 = new d();
            d3.a = bl3;
            d3.b = bl4;
            d3.c = o2;
            d3.d = o3;
            d3.e = ab2.a(string2, string3 + "playAnimation_lowPriority", (Boolean)false);
            d2.ac.add(d3);
        }
    }

}

