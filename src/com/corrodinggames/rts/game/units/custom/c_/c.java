/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.c_;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.units.custom.c_.a;
import com.corrodinggames.rts.game.units.custom.c_.e;
import com.corrodinggames.rts.game.units.custom.c_.f;
import com.corrodinggames.rts.game.units.custom.g;
import com.corrodinggames.rts.game.units.custom.l;

public strictfp class c {
    static final Rect a = new Rect();
    static final RectF b = new RectF();
    static final Paint c = new Paint();
    com.corrodinggames.rts.gameFramework.utility.m d = new com.corrodinggames.rts.gameFramework.utility.m();
    static Paint e = new Paint();
    public static f f;

    public void a(l l2) {
        Object[] objectArray = this.d.a();
        for (int i2 = this.d.a - 1; i2 >= 0; --i2) {
            e e2 = (e)objectArray[i2];
            a a2 = l2.a(e2.a.g);
            if (a2 != null) {
                e2.a = a2;
                while (e2.b.size() > e2.a.d) {
                    e2.b.remove(e2.b.size() - 1);
                }
                continue;
            }
            this.d.remove(i2);
        }
    }

    public e a(a a2, boolean bl2) {
        int n2 = this.d.a;
        Object[] objectArray = this.d.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            if (e2.a != a2) continue;
            return e2;
        }
        if (bl2) {
            e e3 = new e(a2);
            this.d.add(e3);
            return e3;
        }
        return null;
    }

    public int a(a a2) {
        e e2 = this.a(a2, false);
        if (e2 == null) {
            return 0;
        }
        return e2.b.a;
    }




    static {
        e.a(255, 0, 0, 200);
        f = new f();
    }
}

