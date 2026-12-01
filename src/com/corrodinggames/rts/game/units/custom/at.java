/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.as;
import com.corrodinggames.rts.game.units.custom.j;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import java.util.Locale;

public abstract class at {
    int a;
    String b;

    public at(int n2, String string2) {
        this.a = n2;
        this.b = string2.toLowerCase(Locale.ROOT);
    }

    public LogicBoolean$ReturnType a() {
        return LogicBoolean$ReturnType.number;
    }

    public abstract double a(j var1, as var2);

    public abstract void a(j var1, double var2);


    public abstract boolean b();
}

