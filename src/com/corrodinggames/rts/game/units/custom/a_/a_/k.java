/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.bp;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.utility.ab;

public class k
extends a {
    public bp a;
    public bp b;

    public static void a(l l2, ab ab2, String string2, String string3, d d2, String string4, boolean bl2) throws bo {
        Object object;
        bp bp2 = bp.a(l2, ab2, string2, string3 + "produceUnits");
        if (!bp2.b()) {
            object = new k();
            ((k)object).a = bp2;
            d2.ac.add(object);
        }
        bp spawnBp = bp.a(l2, ab2, string2, string3 + "spawnUnits");
        if (!spawnBp.b()) {
            k k2 = new k();
            k2.b = spawnBp;
            d2.ac.add(k2);
        }
    }

}

