/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.f;
import com.corrodinggames.rts.game.units.custom.bj;
import com.corrodinggames.rts.game.units.custom.bk;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.j;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.x;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.al;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.util.ArrayList;

public class bi {
    m<bk> a;
    public static final bj b = new bj();

    public static bi a(l l2, ab ab2, String string2, String string3, bi bi2) throws bo {
        String string4 = ab2.b(string2, string3, (String)null);
        if (string4 == null) {
            return bi2;
        }
        return bi.a(l2, string4, string2, string3, false);
    }

    public static bi a(l l2, String string2, String string3, String string4, boolean bl2) throws bo {
        if (l2 == null) {
            throw new RuntimeException("meta==null");
        }
        return bi.b(l2, string2, string3, string4, bl2);
    }

    public static bi b(l l2, String string2, String string3, String string4, boolean bl2) throws bo {
        int n2;
        bi bi2 = new bi();
        if (string2 == null || "".equals(string2) || "NONE".equalsIgnoreCase(string2)) {
            return bi2;
        }
        if (l2 == null) {
            throw new bo("meta required");
        }
        ArrayList<String> arrayList = al.a(string2, ",", false);
        for (String string5 : arrayList) {
            String[] stringArray;
            if ("".equals(string5 = string5.trim())) continue;
            String string6 = string5;
            String string7 = null;
            if (string5.contains("(") && string5.contains(")")) {
                stringArray = string5.split("\\(");
                if (stringArray.length != 2) {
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
            x x2 = l2.b(string5, string4, string3);
            bk bk2 = new bk(x2);
            if (bi2.a == null) {
                bi2.a = new m();
            }
            bk2.b = n3;
            if (string7 != null) {
                String[] stringArray2;
                if (!string7.endsWith(")")) {
                    throw new bo("[" + string3 + "]" + string4 + " UnitList: Expected ')' in '" + string6 + "' of " + string2);
                }
                string7 = string7.substring(0, string7.length() - 1);
                for (String string8 : stringArray2 = string7.split("\\,")) {
                    if (string8.trim().equals("")) continue;
                    String[] stringArray3 = string8.split("\\=");
                    if (stringArray3.length != 2) {
                        throw new RuntimeException("[" + string3 + "]" + string4 + " UnitList: Unexpected key format for '" + string6 + "' of " + string2);
                    }
                    String string9 = stringArray3[0].trim();
                    String string10 = stringArray3[1].trim();
                    if (string9.equalsIgnoreCase("spawnChance")) {
                        bk2.c = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("maxSpawnLimit")) {
                        bk2.d = ab.i(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("recursionLimit")) {
                        bk2.n = ab.i(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetX") || string9.equalsIgnoreCase("xOffsetAbsolute")) {
                        bk2.e = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetY") || string9.equalsIgnoreCase("yOffsetAbsolute")) {
                        bk2.f = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("xOffsetRelative")) {
                        bk2.i = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("yOffsetRelative")) {
                        bk2.j = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetRandomXY")) {
                        float f2;
                        bk2.k = f2 = ab.h(string3, string4, string10);
                        bk2.l = f2;
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetRandomX")) {
                        bk2.k = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetRandomY")) {
                        bk2.l = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetHeight")) {
                        bk2.g = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetRandomDir")) {
                        bk2.m = ab.h(string3, string4, string10);
                        continue;
                    }
                    if (string9.equalsIgnoreCase("offsetDir")) {
                        bk2.h = ab.h(string3, string4, string10);
                        continue;
                    }
                    throw new bo("[" + string3 + "]" + string4 + " ProjectileList: Unknown parameter '" + string9 + "' for '" + string6 + "' of " + string2);
                }
            }
            bi2.a.add(bk2);
        }
        if (bl2 && (n2 = bi2.a()) > 1) {
            throw new bo("[" + string3 + "]" + string4 + " Too many units: " + n2 + ", only single unit is allowed here");
        }
        return bi2;
    }

    public int a() {
        if (this.a == null || this.a.size() == 0) {
            return 0;
        }
        int n2 = 0;
        for (bk bk2 : this.a) {
            n2 += bk2.b;
        }
        return n2;
    }


}

