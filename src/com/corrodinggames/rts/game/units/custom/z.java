/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.ay;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.l$1;
import java.util.ArrayList;

public strictfp class z {
    public String a;
    public ay[] b;
    final /* synthetic */ l c;

    public boolean a() {
        return this.b != null && this.b.length != 0;
    }

    public boolean b() {
        return this.b != null && (this.b.length != 0 || this.b == l.gf);
    }

    private z(l l2, String string2) {
        this.c = l2;
        this.a = string2;
        l2.gc.add(this);
    }

    public void c() throws bo {
        String[] stringArray;
        if (this.a == null || this.a.equals("")) {
            this.b = l.ge;
            return;
        }
        if (this.a.equalsIgnoreCase("NONE")) {
            this.b = l.gf;
            return;
        }
        ArrayList<ay> arrayList = new ArrayList<ay>();
        for (String string2 : stringArray = this.a.split(",")) {
            string2 = string2.trim();
            String[] stringArray2 = string2.split("\\*");
            String string3 = stringArray2[0];
            int n2 = 1;
            if (stringArray2.length >= 2) {
                n2 = Integer.parseInt(stringArray2[1]);
            }
            ay ay2 = this.c.d(string3);
            for (int i2 = 0; i2 < n2; ++i2) {
                arrayList.add(ay2);
            }
        }
        this.b = arrayList.toArray(l.ge);
    }



    /* synthetic */ z(l l2, String string2, l$1 l$1) {
        this(l2, string2);
    }
}

