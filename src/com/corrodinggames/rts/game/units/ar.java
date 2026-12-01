package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.units.custom.be;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.h;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.m.e;
import java.util.ArrayList;

public enum ar implements as {
    extractor(true),
    landFactory(true),
    airFactory(true),
    seaFactory(true),
    commandCenter(true),
    turret(true),
    antiAirTurret(true),
    builder(false),
    tank(false),
    hoverTank(false),
    artillery(false),
    helicopter(false),
    airShip(false),
    gunShip(false),
    missileShip(false),
    gunBoat(false),
    megaTank(false),
    laserTank(false),
    hovercraft(false),
    ladybug(false),
    battleShip(false),
    tankDestroyer(false),
    heavyTank(false),
    heavyHoverTank(false),
    laserDefence(true),
    dropship(false),
    tree(false),
    repairbay(true),
    NukeLaucher(true),
    AntiNukeLaucher(true),
    mammothTank(false),
    experimentalTank(false),
    experimentalLandFactory(true),
    crystalResource(false),
    wall_v(true),
    fabricator(true),
    attackSubmarine(false),
    builderShip(false),
    amphibiousJet(false),
    supplyDepot(true),
    experimentalHoverTank(false),
    turret_artillery(true),
    turret_flamethrower(true),
    fogRevealer(false),
    spreadingFire(false),
    antiAirTurretT2(true),
    turretT2(true),
    turretT3(true),
    damagingBorder(false),
    zoneMarker(false),
    editorOrBuilder(false),
    dummyNonUnitWithTeam(false);

    public static final ar a = extractor;
    public static final ar b = landFactory;
    public static final ar c = airFactory;
    public static final ar d = seaFactory;
    public static final ar e = commandCenter;
    public static final ar f = turret;
    public static final ar g = antiAirTurret;
    public static final ar h = builder;
    public static final ar i = tank;
    public static final ar j = hoverTank;
    public static final ar k = artillery;
    public static final ar l = helicopter;
    public static final ar m = airShip;
    public static final ar n = gunShip;
    public static final ar o = missileShip;
    public static final ar p = gunBoat;
    public static final ar q = megaTank;
    public static final ar r = laserTank;
    public static final ar s = hovercraft;
    public static final ar t = ladybug;
    public static final ar u = battleShip;
    public static final ar v = tankDestroyer;
    public static final ar w = heavyTank;
    public static final ar x = heavyHoverTank;
    public static final ar y = laserDefence;
    public static final ar z = dropship;
    public static final ar A = tree;
    public static final ar B = repairbay;
    public static final ar C = NukeLaucher;
    public static final ar D = AntiNukeLaucher;
    public static final ar E = mammothTank;
    public static final ar F = experimentalTank;
    public static final ar G = experimentalLandFactory;
    public static final ar H = crystalResource;
    public static final ar I = wall_v;
    public static final ar J = fabricator;
    public static final ar K = attackSubmarine;
    public static final ar L = builderShip;
    public static final ar M = amphibiousJet;
    public static final ar N = supplyDepot;
    public static final ar O = experimentalHoverTank;
    public static final ar P = turret_artillery;
    public static final ar Q = turret_flamethrower;
    public static final ar R = fogRevealer;
    public static final ar S = spreadingFire;
    public static final ar T = antiAirTurretT2;
    public static final ar U = turretT2;
    public static final ar V = turretT3;
    public static final ar W = damagingBorder;
    public static final ar X = zoneMarker;
    public static final ar Y = editorOrBuilder;
    public static final ar Z = dummyNonUnitWithTeam;

    public static ArrayList ae = new ArrayList();
    com.corrodinggames.rts.game.units.a_.z aa = new com.corrodinggames.rts.game.units.a_.z(this);
    at[] af;
    private final boolean building;

    ar(boolean building) {
        this.building = building;
    }

    public static as a(String name) {
        return a(name, true);
    }

    public static as a(String name, boolean checkCustom) {
        if (checkCustom) {
            as custom = com.corrodinggames.rts.game.units.custom.l.m(name);
            if (custom != null) {
                return custom;
            }
        }
        for (ar v : values()) {
            if (v.name().equalsIgnoreCase(name)) {
                return v;
            }
        }
        l custom2 = com.corrodinggames.rts.game.units.custom.l.n(name);
        return custom2 != null ? custom2 : null;
    }

    @Override public am a() { return new y(false); }
    @Override public int c() { return 0; }
    @Override public com.corrodinggames.rts.game.units.a_.z d() { return this.aa; }
    @Override public String e() { return this.name(); }
    @Override public String f() { return ""; }
    @Override public int g() { return 1; }

    @Override
    public void h() {
        this.af = new at[3];
        for (int i = 0; i < 3; i++) {
            this.af[i] = new at();
        }
    }

    @Override
    public ArrayList a(int tech) {
        if (this.af == null) {
            this.h();
        }
        if (tech > 3) {
            throw new RuntimeException("Tech level:" + tech + " greater than maxTechLevel");
        }
        return this.af[tech - 1].a;
    }

    @Override public String i() { return this.name(); }
    @Override public boolean j() { return this.building; }
    @Override public boolean k() { return this.building; }
    @Override public boolean l() { return false; }
    @Override public boolean m() { return false; }
    @Override public boolean n() { return false; }
    @Override public ao o() { return this.building ? ao.BUILDING : ao.LAND; }
    @Override public boolean p() { return false; }
    @Override public be q() { return null; }
    @Override public int b(int level) { return 0; }
    @Override public com.corrodinggames.rts.game.units.custom.d_.b u() { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
    @Override public com.corrodinggames.rts.game.units.custom.d_.b d(int level) { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
    @Override public String v() { return this.name(); }
    @Override public boolean w() { return false; }
    @Override public h x() { return null; }
    @Override public boolean y() { return true; }
    @Override public e z() { return null; }
    @Override public int a(am u) { return 0; }
    @Override public b B() { return null; }
    @Override public boolean C() { return false; }
    @Override public float D() { return 1f; }
}
