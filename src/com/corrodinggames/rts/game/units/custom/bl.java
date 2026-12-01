/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.ag;
import com.corrodinggames.rts.game.units.custom.bm;
import com.corrodinggames.rts.game.units.custom.l;
import java.util.ArrayList;

public class bl {
    ArrayList<bm> a = new ArrayList<>();

    public void a(float f2) {
        for (bm bm2 : this.a) {
            bm2.b = f2;
        }
    }




    public static bl a(l l2, String string2) {
        return bl.a(l2, string2, null);
    }

    public static bl a(l l2, String string2, bl bl2) {
        if ((string2 == null || string2.equals("")) && bl2 != null) {
            return bl2;
        }
        bl bl3 = new bl(l2, string2);
        return bl3;
    }

    public bl() {
    }

    public bl(l l2, String string2) {
        String[] stringArray;
        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("NONE")) {
            return;
        }
        for (String string3 : stringArray = string2.split(",")) {
            bm bm2 = new bm(this);
            string3 = string3.trim();
            String string4 = "";
            if (string3.startsWith("ROOT:")) {
                string3 = string3.substring("ROOT:".length());
                string4 = string4 + "ROOT:";
            }
            if (string3.startsWith("SHARED:")) {
                string3 = string3.substring("SHARED:".length());
                string4 = string4 + "SHARED:";
            }
            String[] stringArray2 = string3.split(":");
            String string5 = null;
            String string6 = stringArray2[0].trim();
            if (stringArray2.length != 1) {
                if (stringArray2.length == 2) {
                    string5 = stringArray2[1].trim();
                } else {
                    throw new RuntimeException("Unknown sound format:" + string3);
                }
            }
            if (string5 != null) {
                try {
                    bm2.b = Float.parseFloat(string5);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new RuntimeException("Failed to parse volume float: '" + string5 + "' of sound: '" + string3 + "'");
                }
            }
            string6 = string4 + string6;
            bm2.a = ag.a(l2.F, string6, l2);
            if (bm2.a == null) continue;
            this.a.add(bm2);
        }
    }
}

