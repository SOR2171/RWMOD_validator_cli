/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import android.graphics.PointF;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.a_.s;
import com.corrodinggames.rts.game.units.au;
import com.corrodinggames.rts.game.units.av;
import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.a_.c;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.h;
import com.corrodinggames.rts.game.units.custom.j;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.u;
import com.corrodinggames.rts.game.units.custom.v;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.m;

public class b
extends a {
    public boolean a;
    public boolean b;
    public av c;
    public v d;
    public boolean e;
    public h f;
    public q g;
    public float h;
    public boolean i;
    public h j;
    public q k;
    public float l;
    public boolean m;
    public boolean n;
    public PointF o;
    public PointF p;
    public PointF q;
    public LogicBoolean r;
    public float s = -1.0f;
    public u t;
    public u u;
    public static au v = new au();
    public static final c w = new c();

    public static void a(l l2, ab ab2, String string2, String string3, d d2, String string4, boolean bl2) {
        boolean bl3;
        boolean bl4 = false;
        boolean bl5 = ab2.a(string2, string3 + "clearAllWaypoints", (Boolean)false);
        if (bl5) {
            bl4 = true;
        }
        if (bl3 = ab2.a(string2, string3 + "clearActiveWaypoint", (Boolean)false).booleanValue()) {
            bl4 = true;
        }
        av av2 = (av)ab2.a(string2, "addWaypoint_type", null, av.class);
        boolean bl6 = ab2.a(string2, string3 + "addWaypoint_prepend", (Boolean)false);
        h h2 = ab2.a(l2, string2, string3 + "addWaypoint_target_nearestUnit_tagged", (h)null);
        q q2 = (q)ab2.a(string2, "addWaypoint_target_nearestUnit_team", com.corrodinggames.rts.game.q.a, q.class);
        float f2 = ab2.a(string2, string3 + "addWaypoint_target_nearestUnit_maxRange", Float.valueOf(10000.0f)).floatValue();
        h h3 = ab2.a(l2, string2, string3 + "addWaypoint_target_randomUnit_tagged", (h)null);
        q q3 = (q)ab2.a(string2, "addWaypoint_target_randomUnit_team", com.corrodinggames.rts.game.q.a, q.class);
        float f3 = ab2.a(string2, string3 + "addWaypoint_target_randomUnit_maxRange", Float.valueOf(10000.0f)).floatValue();
        float f4 = ab2.b(string2, string3 + "addWaypoint_maxTime", Float.valueOf(-1.0f)).floatValue();
        u u2 = ab2.a(l2, string2, string3 + "addWaypoint_triggerActionIfFailed", (u)null);
        u u3 = ab2.a(l2, string2, string3 + "addWaypoint_triggerActionIfMatched", (u)null);
        PointF pointF = ab2.a(string2, string3 + "addWaypoint_position_offsetFromSelf", (PointF)null);
        PointF pointF2 = ab2.a(string2, string3 + "addWaypoint_position_relativeOffsetFromSelf", (PointF)null);
        PointF pointF3 = ab2.a(string2, string3 + "addWaypoint_position_randomOffsetFromSelf", (PointF)null);
        boolean bl7 = pointF != null || pointF2 != null || pointF3 != null;
        boolean bl8 = h2 != null;
        boolean bl9 = h3 != null;
        boolean bl10 = ab2.a(string2, string3 + "addWaypoint_position_fromAction", (Boolean)false);
        LogicBoolean logicBoolean = ab2.b(l2, string2, string3 + "addWaypoint_target_fromReference", null);
        if (logicBoolean != null) {
            bl4 = true;
            if (bl8 || bl9) {
                throw new RuntimeException("[" + string2 + "] addWaypoint_target_nearestUnit/randomUnit and addWaypoint_target_fromReference cannot be used together");
            }
            if (bl7) {
                throw new RuntimeException("[" + string2 + "] addWaypoint_position_offset* and addWaypoint_target_fromReference cannot be used together");
            }
            if (bl10) {
                throw new RuntimeException("[" + string2 + "] addWaypoint_position_fromAction and addWaypoint_target_fromReference cannot be used together");
            }
        }
        if (bl10) {
            bl4 = true;
            if (bl8 || bl9) {
                throw new RuntimeException("[" + string2 + "] addWaypoint_target_* and addWaypoint_position_fromAction cannot be used together");
            }
            if (bl7) {
                throw new RuntimeException("[" + string2 + "] addWaypoint_position_offset* and addWaypoint_position_fromAction cannot be used together");
            }
        }
        if ((bl8 || bl9 || bl7 || logicBoolean != null) && av2 == null) {
            throw new RuntimeException("[" + string2 + "] addWaypoint_type is required when using addWaypoint_*");
        }
        if (av2 != null) {
            bl4 = true;
            if (!(bl8 || bl9 || bl7 || bl10 || logicBoolean != null)) {
                throw new RuntimeException("[" + string2 + "] addWaypoint_target_nearestUnit_tagged, addWaypoint_position_offsetFromSelf or addWaypoint_target_fromReference is required when using addWaypoint_*");
            }
        }
        if (bl7) {
            bl4 = true;
            if (bl8 || bl9) {
                throw new RuntimeException("[" + string2 + "] addWaypoint_target_* and addWaypoint_position_* cannot be used together");
            }
            if (av2 != av.a && av2 != av.h) {
                throw new RuntimeException("[" + string2 + "] addWaypoint_position_* only supports position based waypoints (eg: move, attackMove)");
            }
        }
        if (bl8 && bl9) {
            throw new RuntimeException("[" + string2 + "] addWaypoint_target_nearestUnit_* and addWaypoint_target_randomUnit_* cannot be used together");
        }
        if (bl4) {
            b b2 = new b();
            b2.a = bl5;
            b2.b = bl3;
            if (av2 != null) {
                b2.c = av2;
                if (b2.c == av.c) {
                    b2.d = l2.a(ab2.b(string2, string3 + "addWaypoint_unitType", (String)null), string3 + "addWaypoint_unitType", string2);
                    if (b2.d == null) {
                        throw new RuntimeException("[" + string2 + "] addWaypoint_type: build requires addWaypoint_unitType");
                    }
                }
                b2.e = bl6;
                b2.f = h2;
                b2.g = q2;
                b2.h = f2;
                b2.j = h3;
                b2.k = q3;
                b2.l = f3;
                if (bl9) {
                    b2.i = true;
                }
                b2.m = ab2.a(string2, string3 + "addWaypoint_target_mapMustBeReachable", (Boolean)true);
                b2.o = pointF;
                b2.p = pointF2;
                b2.q = pointF3;
                b2.n = bl10;
                b2.r = logicBoolean;
                b2.s = f4;
                b2.t = u2;
                b2.u = u3;
            }
            d2.ac.add(b2);
        }
    }


}

