/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.a_.a_;

import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$CachedWriter;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryNames;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryWriter;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableDefinition;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableName;
import com.corrodinggames.rts.gameFramework.utility.ab;

public class h
extends a {
    VariableScope$CachedWriter a;
    boolean b;
    LogicBoolean c;
    LogicBoolean d;
    VariableScope$MemoryNames e;

    public static void a(l l2, ab ab2, String string2, String string3, d d2, String string4, boolean bl2) throws bo {
        boolean bl3 = ab2.a(string2, string3 + "swapCustomTarget1And2", (Boolean)false);
        LogicBoolean logicBoolean = ab2.b(l2, string2, string3 + "setCustomTarget1", null);
        LogicBoolean logicBoolean2 = ab2.b(l2, string2, string3 + "setCustomTarget2", null);
        VariableScope$MemoryWriter variableScope$MemoryWriter = null;
        String string5 = ab2.b(string2, string3 + "setUnitMemory", (String)null);
        if (string5 != null) {
            variableScope$MemoryWriter = VariableScope.createMemoryWriter(string5, l2, string2, string3 + "setUnitMemory");
        }
        String string6 = ab2.b(string2, string3 + "shrinkArrays", (String)null);
        VariableScope$MemoryNames variableScope$MemoryNames = null;
        if (string6 != null) {
            variableScope$MemoryNames = VariableScope.createMemoryNameList(string6, l2, null, string2, string3 + "shrinkArrays");
            for (VariableScope$VariableName variableScope$VariableName : variableScope$MemoryNames.names) {
                VariableScope$VariableDefinition variableScope$VariableDefinition = l2.r.get(variableScope$VariableName);
                if (variableScope$VariableDefinition == null) {
                    throw new bo("Failed to find defined memory: " + variableScope$VariableName, string2, string3 + "shrinkArrays");
                }
                if (!LogicBoolean$ReturnType.isArrayType(variableScope$VariableDefinition.type)) {
                    throw new bo("Memory: " + variableScope$VariableName + " is type: " + (Object)((Object)variableScope$VariableDefinition.type) + " expected an array type", string2, string3 + "shrinkArrays");
                }
                if (variableScope$VariableDefinition.type == LogicBoolean$ReturnType.numberArray || variableScope$VariableDefinition.type == LogicBoolean$ReturnType.unitArray) continue;
                throw new bo("Memory: " + variableScope$VariableName + " is type: " + (Object)((Object)variableScope$VariableDefinition.type) + " only number and unit arrays are supported by shrinkArrays", string2, string3 + "shrinkArrays");
            }
        }
        if (bl3 || logicBoolean != null || logicBoolean2 != null || variableScope$MemoryWriter != null || variableScope$MemoryNames != null) {
            h h2 = new h();
            h2.a = variableScope$MemoryWriter;
            h2.b = bl3;
            h2.c = logicBoolean;
            h2.d = logicBoolean2;
            h2.e = variableScope$MemoryNames;
            d2.ac.add(h2);
        }
    }


}

