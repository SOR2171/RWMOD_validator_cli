/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$CachedWriter$WriterElement;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$EmptyVariableScope;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryNames;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryWriter;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryWriterFactory;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryWriterFactory$MemoryWriterElement;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryWriterFactory$MemoryWriterElementIndex;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableData;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableDataNull;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableDefinition;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableMapping;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableName;
import com.corrodinggames.rts.game.units.t;

public class VariableScope {
    public static final VariableScope emptyVariableScope = new VariableScope$EmptyVariableScope();
    static final VariableScope$VariableName[] emptyNames = new VariableScope$VariableName[0];
    static final VariableScope$VariableData[] emptyData = new VariableScope$VariableData[0];
    VariableScope$VariableName[] variableNames = emptyNames;
    VariableScope$VariableData[] variableData = emptyData;
    public static final VariableScope$VariableDataNull variableDataNull = new VariableScope$VariableDataNull();



    public VariableScope$VariableData getDataObjectRaw(VariableScope$VariableName variableScope$VariableName) {
        for (int i2 = 0; i2 < this.variableData.length; ++i2) {
            if (this.variableNames[i2] != variableScope$VariableName) continue;
            return this.variableData[i2];
        }
        return variableDataNull;
    }





    am getUnit(VariableScope$VariableName variableScope$VariableName) {
        return this.getDataObjectRaw(variableScope$VariableName).readUnit(null);
    }

    LogicBoolean getAsLogicBoolean(VariableScope$VariableName variableScope$VariableName) {
        return this.getDataObjectRaw(variableScope$VariableName);
    }


    double getNumber(VariableScope$VariableName variableScope$VariableName) {
        return this.getDataObjectRaw(variableScope$VariableName).readNumber(null);
    }

    String getString(VariableScope$VariableName variableScope$VariableName) {
        return this.getDataObjectRaw(variableScope$VariableName).readString(null);
    }

    boolean getBoolean(VariableScope$VariableName variableScope$VariableName) {
        return this.getDataObjectRaw(variableScope$VariableName).read(null);
    }




    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */



    public static LogicBoolean$ReturnType getUserType(String string2) {
        LogicBoolean$ReturnType logicBoolean$ReturnType = null;
        if (string2.equals("boolean")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.bool;
        } else if (string2.equals("bool")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.bool;
        } else if (string2.equals("unit")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.unit;
        } else if (string2.equals("number")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.number;
        } else if (string2.equals("float")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.number;
        } else if (string2.equals("text")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.string;
        } else if (string2.equals("string")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.string;
        } else if (string2.equals("number[]")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.numberArray;
        } else if (string2.equals("float[]")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.numberArray;
        } else if (string2.equals("bool[]")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.boolArray;
        } else if (string2.equals("boolean[]")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.boolArray;
        } else if (string2.equals("unit[]")) {
            logicBoolean$ReturnType = LogicBoolean$ReturnType.unitArray;
        }
        return logicBoolean$ReturnType;
    }

    public static VariableScope$MemoryWriter createGenericKeyValueWriter(String string2, l l2, String string3, String string4) {
        try {
            VariableScope$MemoryWriter variableScope$MemoryWriter = new VariableScope$MemoryWriter();
            VariableScope$VariableMapping variableScope$VariableMapping = null;
            variableScope$MemoryWriter.addWriterElements(string2, new VariableScope$MemoryWriterFactory(l2, variableScope$VariableMapping));
            return variableScope$MemoryWriter;
        }
        catch (bo bo2) {
            throw new RuntimeException("[" + string3 + "]" + string4 + ": " + bo2.getMessage(), bo2);
        }
    }

    public static VariableScope$MemoryWriter createMemoryWriter(String string2, l l2, String string3, String string4) {
        try {
            VariableScope$MemoryWriter variableScope$MemoryWriter = new VariableScope$MemoryWriter();
            variableScope$MemoryWriter.addWriterElements(string2, new VariableScope$MemoryWriterFactory(l2));
            return variableScope$MemoryWriter;
        }
        catch (bo bo2) {
            throw new RuntimeException("[" + string3 + "]" + string4 + ": " + bo2.getMessage(), bo2);
        }
    }

    public static VariableScope$MemoryNames createMemoryNameList(String string2, l l2, LogicBoolean$ReturnType logicBoolean$ReturnType, String string3, String string4) {
        try {
            VariableScope$MemoryWriter variableScope$MemoryWriter = new VariableScope$MemoryWriter();
            VariableScope$MemoryWriterFactory variableScope$MemoryWriterFactory = new VariableScope$MemoryWriterFactory(l2);
            variableScope$MemoryWriterFactory.noValues = true;
            variableScope$MemoryWriter.addWriterElements(string2, variableScope$MemoryWriterFactory);
            VariableScope$MemoryNames variableScope$MemoryNames = new VariableScope$MemoryNames();
            for (VariableScope$CachedWriter$WriterElement variableScope$CachedWriter$WriterElement : variableScope$MemoryWriter.writers) {
                if (!(variableScope$CachedWriter$WriterElement instanceof VariableScope$MemoryWriterFactory$MemoryWriterElement)) {
                    throw new bo("Unexpected element reading: " + string2, string3, string4);
                }
                VariableScope$MemoryWriterFactory$MemoryWriterElement variableScope$MemoryWriterFactory$MemoryWriterElement = (VariableScope$MemoryWriterFactory$MemoryWriterElement)variableScope$CachedWriter$WriterElement;
                if (variableScope$MemoryWriterFactory$MemoryWriterElement instanceof VariableScope$MemoryWriterFactory$MemoryWriterElementIndex) {
                    throw new bo("Expected memory name without an index got: " + string2, string3, string4);
                }
                if (logicBoolean$ReturnType != null) {
                    VariableScope$VariableDefinition variableScope$VariableDefinition = l2.r.get(variableScope$MemoryWriterFactory$MemoryWriterElement.name);
                    if (variableScope$VariableDefinition == null) {
                        throw new bo("Failed to find defined memory: " + string2, string3, string4);
                    }
                    if (variableScope$VariableDefinition.type != logicBoolean$ReturnType) {
                        throw new bo("Memory: " + string2 + " is type: " + (Object)((Object)variableScope$VariableDefinition.type) + " expected: " + (Object)((Object)logicBoolean$ReturnType), string3, string4);
                    }
                }
                variableScope$MemoryNames.names.add(variableScope$MemoryWriterFactory$MemoryWriterElement.name);
            }
            return variableScope$MemoryNames;
        }
        catch (bo bo2) {
            throw new RuntimeException("[" + string3 + "]" + string4 + ": " + bo2.getMessage(), bo2);
        }
    }

    public static boolean isMarker(am am2) {
        if (am2 == null) {
            return false;
        }
        return am2 instanceof t;
    }

}

