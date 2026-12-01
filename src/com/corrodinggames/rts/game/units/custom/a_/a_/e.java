/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.b_.n;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.bp;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.utility.ab;
import java.util.ArrayList;

public class e
extends a {
    public bp a;
    public ArrayList<n> b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;

    public static void a(l l2, ab ab2, String string2, String string3, d d2, String string4, boolean bl2) throws bo {
        bp bp2 = bp.a(l2, ab2, string2, string3 + "attachments_addNewUnits");
        int n2 = ab2.b(string2, string3 + "attachments_deleteNumUnits", 0);
        boolean bl3 = ab2.a(string2, string3 + "attachments_disconnect", (Boolean)false);
        boolean bl4 = ab2.a(string2, string3 + "attachments_unload", (Boolean)false);
        boolean bl5 = ab2.a(string2, string3 + "disconnectFromParent", (Boolean)false);
        if (!bp2.b() || n2 != 0 || bl5 || bl3 || bl4) {
            e e2 = new e();
            e2.a = bp2;
            String string5 = ab2.b(string2, "attachments_onlyOnSlots", (String)null);
            if (string5 != null) {
                String[] stringArray;
                for (String string6 : stringArray = string5.split(",")) {
                    if ((string6 = string6.trim()).equals("")) continue;
                    n n3 = l2.i(string6);
                    if (e2.b == null) {
                        e2.b = new ArrayList();
                    }
                    if (n3 == null) {
                        throw new bo("[" + string2 + "]attachments_onlyOnSlots: Could not find attachment slot with name: " + string6);
                    }
                    e2.b.add(n3);
                }
            }
            e2.c = n2;
            e2.f = bl5;
            e2.d = bl3;
            e2.e = bl4;
            d2.ac.add(e2);
        }
    }

}

