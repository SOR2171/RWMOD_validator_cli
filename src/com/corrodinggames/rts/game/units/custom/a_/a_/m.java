/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.a_.s;
import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.a_.n;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.g;
import com.corrodinggames.rts.game.units.custom.h;
import com.corrodinggames.rts.game.units.custom.j;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference;
import com.corrodinggames.rts.game.units.custom.u;
import com.corrodinggames.rts.gameFramework.utility.ab;

public class m
extends a {
    public b a;
    public boolean b;
    public boolean c;
    public float d = -1.0f;
    public q e;
    public LogicBoolean f;
    public h g;
    public boolean h = true;
    public b i;
    public UnitReference j;
    public int k = 1;
    public u l;
    public u m;
    public u n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s = false;
    public static final com.corrodinggames.rts.gameFramework.utility.m t = new com.corrodinggames.rts.gameFramework.utility.m();
    public static final n u = new n();

    public static void a(l l2, ab ab2, String string2, String string3, d d2, String string4, boolean bl2) throws bo {
        boolean bl3 = ab2.a(string2, string3 + "takeResources_includeUnitsInTransport", (Boolean)false);
        boolean bl4 = ab2.a(string2, string3 + "takeResources_includeParent", (Boolean)false);
        LogicBoolean logicBoolean = ab2.b(l2, string2, string3 + "takeResources_includeReference", null);
        float f2 = ab2.a(string2, string3 + "takeResources_includeUnitsWithinRange", Float.valueOf(-1.0f)).floatValue();
        boolean bl5 = ab2.a(string2, string3 + "takeResources_searchOnly", (Boolean)false);
        b b2 = com.corrodinggames.rts.game.units.custom.d_.b.a(l2, ab2, string2, string3 + "takeResources", true);
        if (bl5 && b2 != null && !b2.c()) {
            throw new bo("[" + string2 + "]takeResources not supported with takeResources_searchOnly");
        }
        boolean bl6 = ab2.a(string2, string3 + "takeResources_saveFirstUnitToCustomTarget1", (Boolean)false);
        boolean bl7 = ab2.a(string2, string3 + "takeResources_saveFirstUnitToCustomTarget2", (Boolean)false);
        if (!bl3 && !bl4 && f2 < 0.0f && logicBoolean == null) {
            if (b2 != null && !b2.c()) {
                throw new bo("[" + string2 + "]takeResources requires an include (eg: takeResources_includeUnitsWithinRange, takeResources_includeUnitsInTransport) otherwise no results would be found");
            }
            if (bl5) {
                throw new bo("[" + string2 + "]takeResources_searchOnly requires an include (eg: takeResources_includeUnitsWithinRange) otherwise no results would be found");
            }
            return;
        }
        m m2 = new m();
        d2.ac.add(m2);
        m2.b = bl3;
        m2.d = f2;
        m2.c = bl4;
        m2.f = logicBoolean;
        m2.a = b2;
        m2.s = ab2.a(string2, string3 + "takeResources_directTransferStoppingAtZero", (Boolean)m2.s);
        m2.e = (q)ab2.a(string2, "takeResources_includeUnitsWithinRange_team", com.corrodinggames.rts.game.q.a, q.class);
        m2.g = ab2.a(l2, string2, string3 + "takeResources_excludeUnitsWithoutTags", (h)null);
        m2.j = UnitReference.parseUnitReferenceFromConf(l2, ab2, string2, string3 + "takeResources_excludeUnitsWithoutCustomTarget1EqualTo", null);
        if (m2.s) {
            m2.h = false;
        }
        m2.h = ab2.a(string2, string3 + "takeResources_excludeUnitsWithoutAllResources", (Boolean)m2.h);
        if (bl5) {
            m2.k = 200;
            m2.q = true;
            m2.r = true;
        }
        m2.k = ab2.b(string2, string3 + "takeResources_maxUnits", m2.k);
        m2.l = ab2.a(l2, string2, string3 + "takeResources_triggerActionIfAnyCollected", (u)null);
        m2.m = ab2.a(l2, string2, string3 + "takeResources_triggerActionIfNoneCollected", (u)null);
        m2.n = ab2.a(l2, string2, string3 + "takeResources_triggerActionForEach", (u)null);
        m2.o = bl6;
        m2.p = bl7;
        m2.q = ab2.a(string2, string3 + "takeResources_discardCollected", (Boolean)m2.q);
        m2.r = ab2.a(string2, string3 + "takeResources_keepResourcesOnTarget", (Boolean)m2.r);
        if (!(!bl5 || m2.q && m2.r)) {
            throw new bo("[" + string2 + "]takeResources_searchOnly shortcut expects takeResources_discardCollected and takeResources_keepResourcesOnTarget to be true");
        }
        m2.i = com.corrodinggames.rts.game.units.custom.d_.b.a(l2, ab2, string2, string3 + "takeResources_excludeUnitsWithTheseResources", true);
        if (m2.i != null && m2.i.c()) {
            m2.i = null;
        }
        if (m2.s) {
            if (m2.a.e()) {
                throw new bo("[" + string2 + "]takeResources_directTransferStoppingAtZero:true only supports custom resources right now");
            }
            if (m2.h) {
                throw new bo("[" + string2 + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_excludeUnitsWithoutAllResources:true");
            }
            if (m2.r) {
                throw new bo("[" + string2 + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_keepResourcesOnTarget:true");
            }
            if (m2.q) {
                throw new bo("[" + string2 + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_discardCollected:true");
            }
        }
    }

}

