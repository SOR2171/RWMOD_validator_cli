/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.d_.c;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.utility.ab;

public class a
extends com.corrodinggames.rts.game.units.custom.a_.a {
    com.corrodinggames.rts.game.units.custom.e_.a a;
    double b = -1.7976931348623157E308;
    com.corrodinggames.rts.game.units.custom.e_.a c;
    float d = 1.0f;
    c e;
    c f;

    public static void a(l l2, ab ab2, String string2, String string3, d d2, String string4, boolean bl2) throws bo {
        Object object;
        com.corrodinggames.rts.game.units.custom.e_.a a2 = ab2.a(l2, string2, string3 + "resourceAmount", null, true);
        if (a2 != null) {
            object = new a();
            ((a)object).a = a2;
            ((a)object).b = ab2.a(string2, string3 + "resourceAmount_setValue", -1.7976931348623157E308);
            ((a)object).c = ab2.a(l2, string2, string3 + "resourceAmount_addOtherResource", null, true);
            ((a)object).d = ab2.a(string2, string3 + "resourceAmount_multiplyBy", Float.valueOf(1.0f)).floatValue();
            d2.ac.add(object);
        }
        c addRes = com.corrodinggames.rts.game.units.custom.d_.c.a(l2, ab2, string2, string3 + "addResourcesWithLogic", null);
        c c2 = com.corrodinggames.rts.game.units.custom.d_.c.a(l2, ab2, string2, string3 + "setResourcesWithLogic", null);
        if (addRes != null || c2 != null) {
            a a3 = new a();
            a3.f = c2;
            a3.e = addRes;
            d2.ac.add(a3);
        }
    }

}

