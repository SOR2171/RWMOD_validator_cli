/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.b_;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.custom.b_.a;
import com.corrodinggames.rts.game.units.custom.b_.d;
import com.corrodinggames.rts.game.units.custom.b_.e;
import com.corrodinggames.rts.game.units.custom.b_.f;
import com.corrodinggames.rts.game.units.custom.b_.g;
import com.corrodinggames.rts.game.units.custom.b_.i;
import com.corrodinggames.rts.game.units.custom.bn;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.j;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import com.corrodinggames.rts.gameFramework.m.aa;
import com.corrodinggames.rts.gameFramework.m.ag;
import com.corrodinggames.rts.gameFramework.m.y;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.al;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public strictfp class c
extends a {
    static Paint a = new Paint();
    static ag b = new ag();
    m c = new m();
    m d = new m();
    m e = new m();
    m f = new m();
    m g = new m();
    boolean h;
    static final PointF i = new PointF();
    static final g j = new g("");
    static final Rect k = new Rect();
    static final RectF l = new RectF();

    private static d c(l l2, String string2) {
        for (d d2 : l2.q) {
            if (!string2.equalsIgnoreCase(d2.a)) continue;
            return d2;
        }
        return null;
    }

    public static g a(l l2, String string2) {
        if (string2 == null || string2.equals("")) {
            return null;
        }
        if (string2.equalsIgnoreCase("NONE")) {
            return null;
        }
        g g2 = new g(string2);
        l2.a(g2);
        return g2;
    }

    /*
     * WARNING - void declaration
     */
    public static void a(l l2, ab ab2) throws bo {
        c c2 = null;
        String string2 = "decal_";
        m<String> m2 = ab2.e(string2);
        for (String string3 : m2) {
            String string4;
            Object object;
            boolean bl2;
            Object object3;
            Serializable serializable;
            Object object4;
            Integer n2;
            LogicBoolean logicBoolean;
            l2.a("1.15p9", 115009, string3, "decals");
            String string5 = string3.substring(string2.length());
            d d2 = new d();
            d2.a = string5;
            if (string5.contains(",")) {
                throw new bo("[" + string3 + "]Decal name: '" + string5 + "' cannot have ','");
            }
            if (string5.contains(" ")) {
                throw new bo("[" + string3 + "]Decal name: '" + string5 + "' cannot have spaces");
            }
            if (string5.contains("(")) {
                throw new bo("[" + string3 + "]Decal name: '" + string5 + "' cannot have '('");
            }
            d2.G = (f)ab2.a(string3, "layer", com.corrodinggames.rts.game.units.custom.b_.f.d, f.class);
            d2.H = ab2.a(string3, "order", Float.valueOf(0.0f)).floatValue();
            d2.c = ab2.a(string3, "onlyWhenSelectedByOwnPlayer", (Boolean)false);
            d2.d = ab2.a(string3, "onlyWhenSelectedByEnemyPlayer", (Boolean)false);
            d2.e = ab2.a(string3, "onlyWhenSelectedByAllyNotOwnPlayer", (Boolean)false);
            d2.f = ab2.a(string3, "onlyWhenSelectedByAnyPlayer", (Boolean)false);
            int n3 = 0;
            if (d2.c) {
                ++n3;
            }
            if (d2.d) {
                ++n3;
            }
            if (d2.e) {
                ++n3;
            }
            if (d2.f) {
                ++n3;
            }
            if (n3 >= 2) {
                throw new bo("[" + string3 + "]Doesn't make sense to set more than one onlyWhenSelectedBy* to true at a time.");
            }
            d2.b = n3 > 0;
            d2.g = ab2.a(string3, "includeParentsSelection", (Boolean)false);
            d2.h = (q)ab2.a(string3, "onlyTeam", q.f, q.class);
            d2.i = ab2.a(string3, "onlyPlayersWithUnitControl", (Boolean)false);
            d2.j = ab2.a(string3, "onlyWithZoomLevelOrMore", Float.valueOf(0.0f)).floatValue();
            boolean bl3 = false;
            if (d2.G == com.corrodinggames.rts.game.units.custom.b_.f.e) {
                bl3 = true;
            }
            d2.k = ab2.a(string3, "onlyWhileActive", (Boolean)false);
            d2.l = ab2.a(string3, "onlyWhileAlive", (Boolean)bl3);
            d2.m = ab2.a(string3, "onlyInPreview", (Boolean)false);
            d2.n = ab2.a(string3, "onlyOnNonPreview", (Boolean)false);
            if (d2.m && d2.n) {
                throw new bo("[" + string3 + "]decal with both onlyInPreview and onlyOnNonPreview will never be visible");
            }
            if (d2.j > 5.0f) {
                throw new bo("[" + string3 + "]decal with onlyWithZoomLevelOrMore:" + d2.j + " will never be visible");
            }
            if (d2.j < 0.0f) {
                throw new bo("[" + string3 + "]onlyWithZoomLevelOrMore:" + d2.j + " cannot be less than zero");
            }
            Integer n4 = ab2.b(string3, "onlyOnBodyFrameOf", (Integer)null);
            if (n4 != null) {
                d2.o = n4;
                if (d2.o < 0) {
                    throw new bo("[" + string3 + "]onlyOnBodyFrameOf cannot be: " + d2.o);
                }
            }
            if ((logicBoolean = ab2.c(l2, string3, "imageScale", null)) != null) {
                if (LogicBoolean.isStaticNumber(logicBoolean)) {
                    d2.p = LogicBoolean.getKnownStaticNumber(logicBoolean);
                } else {
                    d2.q = true;
                    d2.r = logicBoolean;
                }
            }
            LogicBoolean logicBoolean2 = ab2.c(l2, string3, "imageScaleX", null);
            LogicBoolean logicBoolean3 = ab2.c(l2, string3, "imageScaleY", null);
            if (logicBoolean2 != null || logicBoolean3 != null) {
                d2.q = true;
                d2.s = logicBoolean2;
                d2.t = logicBoolean3;
            }
            if ((n2 = ab2.b(string3, "total_frames", (Integer)null)) != null) {
                d2.J = n2;
                if (d2.J < 1) {
                    throw new bo("[" + string3 + "] TOTAL_FRAMES cannot be: " + d2.J + " (must be 1 or more)");
                }
            }
            d2.M = ab2.a(string3, "frame_verticalOrdering", (Boolean)false);
            d2.K = ab2.b(string3, "frame_width", -1);
            d2.L = ab2.b(string3, "frame_height", -1);
            if (d2.K != -1 && d2.J != -1) {
                throw new bo("[" + string3 + "]TOTAL_FRAMES and frame_width cannot be both set");
            }
            if (d2.L != -1 && d2.L <= 0) {
                throw new bo("[" + string3 + "]frame_height cannot be: " + d2.L);
            }
            if (d2.K != -1 && d2.K <= 0) {
                throw new bo("[" + string3 + "]frame_width cannot be: " + d2.K);
            }
            if (d2.J != -1 && d2.J <= 0) {
                throw new bo("[" + string3 + "]TOTAL_FRAMES cannot be: " + d2.J);
            }
            if (d2.L != -1 || d2.K != -1 || d2.J != -1) {
                d2.I = true;
            }
            boolean bl4 = ab2.a(string3, "teamColors", (Boolean)false);
            com.corrodinggames.rts.gameFramework.m.e e2 = l2.a(ab2, string3, "image");
            if (e2 != null) {
                object4 = new e();
                ((e)object4).a = e2;
                if (((e)object4).a != null && bl4) {
                    ((e)object4).b = l2.a(e2, l2.ac);
                }
                ((e)object4).a(d2);
                d2.v = (e)object4;
                d2.u = true;
            }
            if ((object4 = ab2.b(string3, "imageStack", (String)null)) != null && !((String)object4).equals("")) {
                d2.u = true;
                ArrayList<e> stackList = new ArrayList<>();
                for (String string6 : ((String)object4).split(",")) {
                    Object object2;
                    String[] stringArray;
                    String string7 = string6.trim();
                    String strPart = string7;
                    bl2 = bl4;
                    object = null;
                    if (string7.contains("(") && string7.contains(")")) {
                        stringArray = al.b(string7, "(");
                        if (stringArray == null) {
                            throw new bo("[" + string3 + "]imageStack: Unexpected format for: " + (String)object4);
                        }
                        strPart = stringArray[0];
                        object = stringArray[1].trim();
                    }
                    stringArray = strPart.split("\\*");
                    String string9 = stringArray[0];
                    int n5 = 1;
                    if (stringArray.length >= 2) {
                        n5 = Integer.parseInt(stringArray[1]);
                    }
                    if (object != null) {
                        if (!((String)object).endsWith(")")) {
                            throw new bo("[" + string3 + "]imageStack: Missing ')' in: " + (String)object4);
                        }
                        object = ((String)object).substring(0, ((String)object).length() - 1);
                        object2 = al.a((String)object, ",", false, false);
                        Iterator iterator = ((ArrayList)object2).iterator();
                        while (iterator.hasNext()) {
                            String string10 = (String)iterator.next();
                            if (string10.trim().equals("")) continue;
                            String[] stringArray2 = al.b(string10, "=");
                            if (stringArray2 == null) {
                                throw new RuntimeException("[" + string3 + "]imageStack: Unexpected key format for: " + (String)object4);
                            }
                            String string11 = stringArray2[0].trim();
                            String string12 = stringArray2[1].trim();
                            if (string11.equalsIgnoreCase("teamColors")) {
                                bl2 = ab.g(string3, "imageStack", string12);
                                continue;
                            }
                            if (string11.equalsIgnoreCase("teamColor")) {
                                bl2 = ab.g(string3, "imageStack", string12);
                                continue;
                            }
                            throw new RuntimeException("[" + string3 + "]imageStack: Unknown parameter: " + string11);
                        }
                    }
                    object2 = new e();
                    ((e)object2).a = l2.a(l2.F, string9, l2.ab, string3, "imageStack");
                    if (((e)object2).a == null) {
                        throw new bo("[" + string3 + "]failed to load image " + string9);
                    }
                    if (bl2) {
                        ((e)object2).b = l2.a(((e)object2).a, l2.ac);
                    }
                    ((e)object2).a(d2);
                    for (int i2 = 0; i2 < n5; ++i2) {
                        stackList.add((e)object2);
                    }
                }
                if (stackList.size() > 0) {
                    d2.w = stackList.toArray(new e[0]);
                }
            }
            d2.x = ab2.a(string3, "stack_hOffset", Float.valueOf(1.0f)).floatValue();
            d2.y = ab2.b(string3, "stack_frameOffset", 0);
            d2.A = ab2.c(l2, string3, "stack_indexStart", null);
            d2.B = ab2.c(l2, string3, "stack_indexCount", null);
            serializable = ab2.a(string3, "stack_drawInReverseOrder", (Boolean)null);
            if (serializable != null && ((Boolean)serializable).booleanValue() || serializable == null && d2.x < 0.0f) {
                d2.z = true;
            }
            d2.N = ab2.a(l2, string3, "frame", null, LogicBoolean$ReturnType.number);
            d2.O = ab2.b(string3, "addBodyFrameMultipliedBy", 0);
            d2.F = ab2.a(l2, string3, "isVisible", (LogicBoolean)null);
            d2.R = ab2.a(string3, "xOffsetRelative", Float.valueOf(0.0f)).floatValue();
            d2.S = ab2.a(string3, "yOffsetRelative", Float.valueOf(0.0f)).floatValue();
            d2.W = ab2.c(l2, string3, "xOffsetAbsolute", null);
            d2.X = ab2.c(l2, string3, "yOffsetAbsolute", null);
            if (LogicBoolean.isStaticNumber(d2.W)) {
                d2.T = LogicBoolean.getKnownStaticNumber(d2.W);
                d2.W = null;
            }
            if (LogicBoolean.isStaticNumber(d2.X)) {
                d2.U = LogicBoolean.getKnownStaticNumber(d2.X);
                d2.X = null;
            }
            d2.V = ab2.a(string3, "hOffset", Float.valueOf(0.0f)).floatValue();
            d2.aa = ab2.a(string3, "dirOffset", Float.valueOf(0.0f)).floatValue();
            d2.ab = ab2.a(string3, "pivotOffset", Float.valueOf(0.0f)).floatValue();
            d2.Y = ab2.a(string3, "alwaysStartDirAtZero", "alwayStartDirAtZero", (Boolean)false);
            d2.Z = ab2.a(string3, "alwaysStartHeightAtZero", (Boolean)false);
            if (d2.R != 0.0f) {
                // empty if block
            }
            d2.ac = ab2.b(l2, string3, "basePosition", null);
            d2.ad = ab2.b(l2, string3, "drawLineTo", null);
            object3 = ab2.b(string3, "basePositionFromLegEnd", (String)null);
            String stringArray = null;
            if (object3 != null || stringArray != null) {
                String stringArray3;
                if (object3 != null && stringArray != null) {
                    throw new bo("[" + string3 + "]basePositionFromLegEnd and basePositionFromLegMiddle cannot be used at the same time");
                }
                if (stringArray != null) {
                    stringArray3 = stringArray;
                    d2.af = true;
                } else {
                    stringArray3 = (String)object3;
                }
                d2.ae = l2.b(stringArray3);
                if (d2.ae == -1) {
                    throw new bo("[" + string3 + "]basePositionFromLeg* failed to find: " + stringArray3);
                }
            }
            if ((string4 = ab2.b(string3, "basePositionFromTurret", (String)null)) != null) {
                bn bn2 = l2.e(string4);
                if (bn2 == null) {
                    throw new bo("[" + string3 + "]basePositionFromTurret failed to find: " + string4);
                }
                d2.ag = bn2.e;
            }
            if (d2.ae != -1 && d2.ag != -1) {
                throw new bo("[" + string3 + "]basePositionFromTurret and basePositionFromLeg cannot be used at the same time");
            }
            if ((d2.ae != -1 || d2.ag != -1) && d2.ac != null) {
                throw new bo("[" + string3 + "]basePositionFromTurret/basePositionFromLeg cannot be used at the same time as basePosition");
            }
            d2.C = l2.a(ab2, string3, "image_shadow");
            d2.D = ab2.a(string3, "shadowOffsetX", Float.valueOf(1.0f)).floatValue();
            d2.E = ab2.a(string3, "shadowOffsetY", Float.valueOf(1.0f)).floatValue();
            d2.P = ab2.a(string3, "color", Integer.valueOf(-1));
            d2.Q = ab2.a(string3, "lineWidth", Float.valueOf(1.0f)).floatValue();
            float f2 = 1.0f;
            LogicBoolean object22 = ab2.c(l2, string3, "alpha", null);
            if (object22 != null) {
                if (LogicBoolean.isStaticNumber(object22)) {
                    float f3 = LogicBoolean.getKnownStaticNumber(object22);
                    if (f3 < 0.0f || f3 > 1.0f) {
                        throw new bo("[" + string3 + "]alpha should be between 0-1");
                    }
                    f2 = f3;
                } else {
                    d2.ai = object22;
                }
            }
            if (d2.P != -1 || d2.Q != 1.0f || f2 != 1.0f) {
                int n6;
                d2.ah = new ag();
                d2.ah.b(d2.P);
                if (d2.P != -1) {
                    aa.a(d2.ah);
                }
                if ((n6 = (int)((float)d2.ah.f() * f2)) < 0) {
                    n6 = 0;
                }
                if (n6 > 255) {
                    n6 = 255;
                }
                d2.ah.c(n6);
                d2.ah.a(d2.Q);
            }
            bl2 = true;
            if (LogicBoolean.isStaticFalse(d2.F)) {
                bl2 = false;
            }
            if (d2.ad == null && !d2.u) {
                bl2 = false;
            }
            if (f2 == 0.0f) {
                bl2 = false;
            }
            l2.q.add(d2);
            if (!bl2) continue;
            if (c2 == null) {
                c2 = new c();
                l2.b(c2);
            }
            if (!d2.b) {
                c2.h = true;
            }
            if (d2.C != null && d2.G != com.corrodinggames.rts.game.units.custom.b_.f.a) {
                c2.c.add(d2);
            }
            if ((object = d2.G == com.corrodinggames.rts.game.units.custom.b_.f.c ? c2.f : (d2.G == com.corrodinggames.rts.game.units.custom.b_.f.b ? c2.e : (d2.G == com.corrodinggames.rts.game.units.custom.b_.f.e ? c2.g : (d2.G == com.corrodinggames.rts.game.units.custom.b_.f.a ? c2.c : (d2.G == com.corrodinggames.rts.game.units.custom.b_.f.f ? null : c2.d))))) == null) continue;
            ((m)object).add(d2);
            Collections.sort((m)object);
        }
    }

    @Override
    public void b(j j2, float f2) {
        com.corrodinggames.rts.gameFramework.l l2 = com.corrodinggames.rts.gameFramework.l.B();
    }










    static /* synthetic */ d b(l l2, String string2) {
        return com.corrodinggames.rts.game.units.custom.b_.c.c(l2, string2);
    }
}

