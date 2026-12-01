package com.corrodinggames.rts.game.units.custom;

strictfp enum n {
    move,
    attack,
    idle,
    created,
    underConstruction,
    underConstructionWithLinkedBuiltTime,
    queuedUnits,
    repair,
    reclaim;

    public static final n a = move;
    public static final n b = attack;
    public static final n c = idle;
    public static final n d = created;
    public static final n e = underConstruction;
    public static final n f = underConstructionWithLinkedBuiltTime;
    public static final n g = queuedUnits;
    public static final n h = repair;
    public static final n i = reclaim;

    public static n a(String string2) {
        try {
            return n.valueOf(string2);
        } catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }
}
