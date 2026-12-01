package com.corrodinggames.rts.game.units.f;

import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public abstract class i {
    public abstract void setup(y u, float f);
    public abstract int excludeTeam(y u);
    public abstract n onlyEnemiesOfTeam(y u);
    public n onlyTeam(y u) { return null; }
    public abstract void callback(y u, float f, am target);
}
