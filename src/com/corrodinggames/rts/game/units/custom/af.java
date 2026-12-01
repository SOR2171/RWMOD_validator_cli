package com.corrodinggames.rts.game.units.custom;

public strictfp enum af {
    created,
    completeAndActive,
    destroyed,
    killedAnyUnit,
    queuedUnitFinished,
    queueItemAdded,
    queueItemCancelled,
    teleported,
    touchTargetSuccess,
    newWaypointGivenByPlayer,
    teamChanged,
    transportingNewUnit,
    transportUnloadedOrRemovedUnit,
    tookDamage,
    enteredTransport,
    leftTransport,
    newMessage,
    attachmentRemoved;

    public static final af a = created;
    public static final af b = completeAndActive;
    public static final af c = destroyed;
    public static final af d = killedAnyUnit;
    public static final af e = queuedUnitFinished;
    public static final af f = queueItemAdded;
    public static final af g = queueItemCancelled;
    public static final af h = teleported;
    public static final af i = touchTargetSuccess;
    public static final af j = newWaypointGivenByPlayer;
    public static final af k = teamChanged;
    public static final af l = transportingNewUnit;
    public static final af m = transportUnloadedOrRemovedUnit;
    public static final af n = tookDamage;
    public static final af o = enteredTransport;
    public static final af p = leftTransport;
    public static final af q = newMessage;
    public static final af r = attachmentRemoved;
}
