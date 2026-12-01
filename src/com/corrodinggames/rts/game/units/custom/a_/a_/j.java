/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.as;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$CachedWriter;
import com.corrodinggames.rts.game.units.custom.u;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.ai;

public class j
extends a {
    boolean a;
    boolean b;
    boolean c;
    LogicBoolean d;
    LogicBoolean e;
    LogicBoolean f;
    LogicBoolean g;
    boolean h;
    float i;
    float j;
    u k;
    boolean l;
    boolean m;
    float n = -1.0f;
    ai o;
    boolean p;
    VariableScope$CachedWriter q;

    public static void a(l l2, ab ab2, String string2, String string3, d d2, String string4, boolean bl2) throws bo {
        float f2;
        float f3;
        Object object;
        Object object2;
        Object object3;
        boolean bl3;
        boolean bl4 = ab2.a(string2, string3 + "resetUnitStats", (Boolean)false);
        String string5 = ab2.b(string2, string3 + "setUnitStats", (String)null);
        if (bl4 || string5 != null) {
            j j2 = new j();
            j2.p = bl4;
            if (string5 != null) {
                j2.q = as.a(string5, l2, string2, string3 + "setUnitStats");
            }
            d2.ac.add(j2);
        }
        if (bl3 = ab2.a(string2, string3 + "deleteSelf", (Boolean)false).booleanValue()) {
            j j3 = new j();
            j3.a = bl3;
            d2.ac.add(j3);
        }
        boolean bl5 = ab2.a(string2, string3 + "switchToNeutralTeam", (Boolean)false);
        boolean bl6 = ab2.a(string2, string3 + "switchToAggressiveTeam", (Boolean)false);
        LogicBoolean logicBoolean = ab2.a(l2, string2, string3 + "switchToTeam", null, LogicBoolean$ReturnType.number);
        if (bl5 || bl6 || logicBoolean != null) {
            object3 = new j();
            ((j)object3).b = bl5;
            ((j)object3).c = bl6;
            ((j)object3).d = logicBoolean;
            d2.ac.add(object3);
        }
        LogicBoolean lbBodyRot = ab2.c(l2, string2, string3 + "setBodyRotation", null);
        if (lbBodyRot != null) {
            object2 = new j();
            ((j)object2).e = lbBodyRot;
            d2.ac.add(object2);
        }
        LogicBoolean lbHeight = ab2.c(l2, string2, string3 + "setHeight", null);
        if (lbHeight != null) {
            object = new j();
            ((j)object).f = lbHeight;
            d2.ac.add(object);
        }
        LogicBoolean lbTele = ab2.b(l2, string2, string3 + "teleportTo", null);
        if (lbTele != null) {
            j j4 = new j();
            j4.g = lbTele;
            d2.ac.add(j4);
        }
        if ((f3 = ab2.a(string2, string3 + "setBuilt", Float.valueOf(-1.0f)).floatValue()) > 1.0f) {
            throw new bo("[" + string2 + "] setBuilt cannot be greater than 1");
        }
        boolean bl7 = ab2.a(string2, string3 + "clearAllActionCooldowns", (Boolean)false);
        float f4 = ab2.c(string2, string3 + "addAllActionCooldownsTime", Float.valueOf(0.0f)).floatValue();
        if (f4 == 0.0f) {
            f4 = ab2.c(string2, string3 + "addAllActionCooldownsFor", Float.valueOf(0.0f)).floatValue();
        }
        if ((f2 = ab2.c(string2, string3 + "addActionCooldownTime", Float.valueOf(0.0f)).floatValue()) == 0.0f) {
            f2 = ab2.c(string2, string3 + "addActionCooldownFor", Float.valueOf(0.0f)).floatValue();
        }
        u u2 = ab2.a(l2, string2, string3 + "addActionCooldownApplyToActions", (u)null);
        ai ai2 = ab2.a(string2, string3 + "offsetSelfAbsolute", (ai)null);
        if (u2 != null && f2 <= 0.0f) {
            throw new bo("[" + string2 + "]addActionCooldownApplyToActions requires addActionCooldownTime to be set");
        }
        boolean bl8 = ab2.a(string2, string3 + "removeAllQueuedItemsWithoutRefund", (Boolean)false);
        boolean bl9 = ab2.a(string2, string3 + "refundAllQueuedItems", (Boolean)false);
        if (bl8 && bl9) {
            throw new bo("[" + string2 + "]Cannot set removeAllQueuedActionsWithoutRefund and refundAllQueuedActions at the same time, pick one.");
        }
        if (f2 > 0.0f || f4 > 0.0f || bl7 || f3 >= 0.0f || ai2 != null || bl8 || bl9) {
            j j5 = new j();
            j5.h = bl7;
            j5.i = f4;
            j5.j = f2;
            j5.k = u2;
            j5.n = f3;
            j5.o = ai2;
            j5.l = bl8;
            j5.m = bl9;
            d2.ac.add(j5);
        }
    }

}

