/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.bq;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.j;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.v;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.al;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.util.ArrayList;

public class bp {
    m<bq> a;


    public static bp a(l l2, ab ab2, String string2, String string3) throws bo {
        String string4 = ab2.b(string2, string3, (String)null);
        return bp.a(l2, string4, string2, string3, false);
    }

    public static bp b(l l2, ab ab2, String string2, String string3) throws bo {
        String string4 = ab2.b(string2, string3, (String)null);
        return bp.a(l2, string4, string2, string3, true);
    }

    public static bp a(l l2, String string2, String string3, String string4, boolean bl2) throws bo {
        if (l2 == null) {
            throw new RuntimeException("meta==null");
        }
        return bp.b(l2, string2, string3, string4, bl2);
    }

    public static bp b(l l2, String string2, String string3, String string4, boolean bl2) throws bo {
        int n2;
        bp bp2 = new bp();
        if (string2 == null || "".equals(string2) || "NONE".equalsIgnoreCase(string2)) {
            return bp2;
        }
        ArrayList<String> arrayList = al.a(string2, ",", false);
        for (String string5 : arrayList) {
            String[] stringArray;
            if ("".equals(string5 = string5.trim())) continue;
            String string6 = string5;
            String string7 = null;
            if (string5.contains("(") && string5.contains(")")) {
                stringArray = al.b(string5, "(");
                if (stringArray == null) {
                    throw new bo("[" + string3 + "]" + string4 + " UnitList: Unexpected format for '" + string6 + "' of " + string2);
                }
                string5 = stringArray[0];
                string7 = stringArray[1].trim();
            }
            stringArray = string5.split("\\*");
            string5 = stringArray[0];
            int n3 = 1;
            if (stringArray.length >= 2) {
                n3 = Integer.parseInt(stringArray[1]);
            }
            v v2 = new v();
            v2.a = string4;
            v2.b = string3;
            v2.c = string5;
            if (l2 != null) {
                l2.p.add(v2);
            } else {
                v2.a();
            }
            bq bq2 = new bq(v2);
            if (bp2.a == null) {
                bp2.a = new m();
            }
            bq2.d = n3;
            if (string7 != null) {
                if (!string7.endsWith(")")) {
                    throw new bo("[" + string3 + "]" + string4 + " UnitList: Expected ')' in '" + string6 + "' of " + string2);
                }
                string7 = string7.substring(0, string7.length() - 1);
                ArrayList<String> arrayList2 = al.a(string7, ",", false, false);
                for (String string8 : arrayList2) {
                    if (string8.trim().equals("")) continue;
                    String[] stringArray2 = al.b(string8, "=");
                    if (stringArray2 == null) {
                        throw new RuntimeException("[" + string3 + "]" + string4 + " UnitList: Unexpected key format for '" + string6 + "' of " + string2);
                    }
                    String string9 = stringArray2[0].trim();
                    String string10 = stringArray2[1].trim();
                    if (string9.equalsIgnoreCase("neutralTeam")) {
                        bq2.e = ab.g(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("setToTeamOfLastAttacker")) {
                        bq2.g = ab.g(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("aggressiveTeam")) {
                        bq2.f = ab.g(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("spawnChance")) {
                        bq2.h = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("maxSpawnLimit")) {
                        bq2.i = ab.i(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("techLevel")) {
                        bq2.m = ab.i(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("gridAlign")) {
                        bq2.j = ab.g(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("skipIfOverlapping")) {
                        bq2.k = ab.g(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("falling")) {
                        bq2.l = ab.g(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("transportedUnitsToTransfer")) {
                        bq2.w = (short)ab.i(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("alwaysStartDirAtZero")) {
                        bq2.n = ab.g(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("alwayStartDirAtZero")) {
                        bq2.n = ab.g(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetX")) {
                        bq2.o = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetY")) {
                        bq2.p = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetRandomXY")) {
                        float f2;
                        bq2.s = f2 = ab.h(string3, string4, string10);
                        bq2.t = f2;
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetRandomX")) {
                        bq2.s = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetRandomY")) {
                        bq2.t = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetHeight")) {
                        bq2.q = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetRandomDir")) {
                        bq2.u = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetDir")) {
                        bq2.r = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("addResources")) {
                        if (l2 == null) {
                            throw new bo("[" + string3 + "]" + string4 + " addResources not supported from here");
                        }
                        try {
                            bq2.v = b.b(l2, string10);
                            continue;
                        }
                        catch (bo bo2) {
                            bo2.printStackTrace();
                            throw new bo("[" + string3 + "]" + string4 + " addResources:" + bo2.getMessage());
                        }
                    }
                    if (string9.equalsIgnoreCase("spawnSource")) {
                        bq2.b = ab.a(string10, l2, string3, string4, null);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("copyWaypointsFrom")) {
                        bq2.c = ab.a(string10, l2, string3, string4, null);
                        continue;
                    }
                    throw new bo("[" + string3 + "]" + string4 + " UnitList: Unknown parameter '" + string9 + "' for '" + string6 + "' of " + string2);
                }
                if (bq2.g && bq2.e) {
                    throw new bo("[" + string3 + "]" + string4 + " Cannot set setToTeamOfLastAttacker and neutralTeam at same time in " + string2);
                }
                if (bq2.f && bq2.e) {
                    throw new bo("[" + string3 + "]" + string4 + " Cannot set aggressiveTeam and neutralTeam at same time in " + string2);
                }
                if (bq2.f && bq2.g) {
                    throw new bo("[" + string3 + "]" + string4 + " Cannot set aggressiveTeam and setToTeamOfLastAttacker at same time in " + string2);
                }
            }
            bp2.a.add(bq2);
        }
        if (bl2 && (n2 = bp2.a()) > 1) {
            throw new bo("[" + string3 + "]" + string4 + " Too many units: " + n2 + ", only single unit is allowed here");
        }
        return bp2;
    }

    public int a() {
        if (this.a == null || this.a.size() == 0) {
            return 0;
        }
        int n2 = 0;
        for (bq bq2 : this.a) {
            n2 += bq2.d;
        }
        return n2;
    }

    public boolean b() {
        return this.a == null || this.a.size() == 0;
    }




}

