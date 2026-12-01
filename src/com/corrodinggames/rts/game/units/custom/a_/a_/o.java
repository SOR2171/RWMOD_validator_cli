/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.bp;
import com.corrodinggames.rts.game.units.custom.g;
import com.corrodinggames.rts.game.units.custom.h;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.utility.ab;

public class o
extends a {
    public bp a;
    public int b;
    public h c;
    public boolean d;
    public boolean e;
    public int f = -1;
    public LogicBoolean g;

    public static void a(l l2, ab ab2, String string2, String string3, d d2, String string4, boolean bl2) throws bo {
        bp bp2 = bp.a(l2, ab2, string2, string3 + "addUnitsIntoTransport");
        int n2 = ab2.b(string2, string3 + "deleteNumUnitsFromTransport", 0);
        h h2 = com.corrodinggames.rts.game.units.custom.g.a(ab2.b(string2, "deleteNumUnitsFromTransport_onlyWithTags", (String)null), null);
        boolean bl3 = ab2.a(string2, string3 + "startUnloadingTransport", (Boolean)false);
        boolean bl4 = ab2.a(string2, string3 + "forceUnloadTransportNow", (Boolean)false);
        int n3 = ab2.b(string2, string3 + "forceUnloadTransportNow_onlyOnSlot", -1);
        LogicBoolean logicBoolean = ab2.b(l2, string2, string3 + "transportTargetNow", null);
        if (n3 != -1 && !bl4) {
            throw new bo("forceUnloadTransportNow_onlyOnSlot expects forceUnloadTransportNow");
        }
        if (!bp2.b() || n2 > 0 || bl3 || bl4 || logicBoolean != null) {
            o o2 = new o();
            if (!bp2.b()) {
                o2.a = bp2;
            }
            if (n2 > 0) {
                o2.b = n2;
                o2.c = h2;
            }
            o2.d = bl3;
            o2.e = bl4;
            o2.f = n3;
            o2.g = logicBoolean;
            d2.ac.add(o2);
        }
    }

}

