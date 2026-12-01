package com.corrodinggames.rts.game.units.custom;

public strictfp enum ad {
    emptyResourcePools_asNeutral,
    emptyOrOccupiedResourcePools_asNeutral,
    mapCenter_asNeutral,
    mapCenter_eachActiveTeam,
    spawnPoint_eachActiveTeam;

    public static final ad a = emptyResourcePools_asNeutral;
    public static final ad b = emptyOrOccupiedResourcePools_asNeutral;
    public static final ad c = mapCenter_asNeutral;
    public static final ad d = mapCenter_eachActiveTeam;
    public static final ad e = spawnPoint_eachActiveTeam;
}
