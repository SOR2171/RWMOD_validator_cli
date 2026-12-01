/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.a_.c;
import com.corrodinggames.rts.game.units.a_.s;
import com.corrodinggames.rts.game.units.ab;
import com.corrodinggames.rts.game.units.ag;
import com.corrodinggames.rts.game.units.ai;
import com.corrodinggames.rts.game.units.ak;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.game.units.ap;
import com.corrodinggames.rts.game.units.as;
import com.corrodinggames.rts.game.units.au;
import com.corrodinggames.rts.game.units.av;
import com.corrodinggames.rts.game.units.b;
import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.a_.e;
import com.corrodinggames.rts.game.units.custom.a_.g;
import com.corrodinggames.rts.game.units.custom.ae;
import com.corrodinggames.rts.game.units.custom.af;
import com.corrodinggames.rts.game.units.custom.at;
import com.corrodinggames.rts.game.units.custom.b_.h;
import com.corrodinggames.rts.game.units.custom.ba;
import com.corrodinggames.rts.game.units.custom.bh;
import com.corrodinggames.rts.game.units.custom.bn;
import com.corrodinggames.rts.game.units.custom.e_.f;
import com.corrodinggames.rts.game.units.custom.i;
import com.corrodinggames.rts.game.units.custom.k;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.custom.m;
import com.corrodinggames.rts.game.units.custom.r;
import com.corrodinggames.rts.game.units.d_.q;
import com.corrodinggames.rts.game.units.w;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.j_.ad;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public strictfp class j
extends w
implements ak,
com.corrodinggames.rts.game.units.d,
com.corrodinggames.rts.game.units.d_.l {
    public int a;
    public final com.corrodinggames.rts.game.units.custom.e b = new com.corrodinggames.rts.game.units.custom.e(this);
    float c = 1.0f;
    float d;
    float e;
    public float f;
    boolean g;
    public boolean h = true;
    public boolean i = true;
    float j = 1.0f;
    boolean k = false;
    boolean l;
    float m;
    boolean n;
    float o;
    public boolean p = true;
    float q;
    boolean r;
    float s;
    float t;
    public float u;
    public boolean v;
    float w;
    public l x;
    public com.corrodinggames.rts.game.units.custom.as y;
    public l z;
    public at[] A;
    public final com.corrodinggames.rts.gameFramework.utility.m<am> B = new com.corrodinggames.rts.gameFramework.utility.m<am>();
    public com.corrodinggames.rts.gameFramework.utility.m<am> C = null;
    public float D;
    PointF[] E = null;
    PointF[] F = null;
    com.corrodinggames.rts.game.f[] G;
    static final PointF H = new PointF();
    static final PointF I = new PointF();
    Paint J;
    protected static final PointF K = new PointF();
    protected static final com.corrodinggames.rts.gameFramework.utility.ai dK = new com.corrodinggames.rts.gameFramework.utility.ai();
    final com.corrodinggames.rts.game.units.d_.k dL = new com.corrodinggames.rts.game.units.d_.k(this);
    public static PointF dM;
    public static am dN;
    public static int dO;
    public float dP;
    public float dQ;
    public float dR;
    public float dS;
    public com.corrodinggames.rts.game.units.custom.b_.i[] dT = null;
    static ArrayList dU;
    public static com.corrodinggames.rts.gameFramework.utility.m dV;
    public static com.corrodinggames.rts.gameFramework.utility.m dW;
    public static com.corrodinggames.rts.gameFramework.utility.m dX;
    static boolean dY;
    static final HashMap dZ;
    static int ea;
    static String eb;
    static final PointF ec;
    com.corrodinggames.rts.game.units.custom.h ed;
    protected static final com.corrodinggames.rts.gameFramework.utility.ai ee;
    protected static final PointF ef;
    com.corrodinggames.rts.gameFramework.utility.m eg = new com.corrodinggames.rts.gameFramework.utility.m();

    public void K() {
        this.E = new PointF[6];
        this.F = new PointF[this.E.length];
        for (int i2 = 0; i2 < this.E.length; ++i2) {
            this.E[i2] = new PointF();
            this.F[i2] = new PointF();
        }
    }

    @Override
    public PointF[] b() {
        if (this.E == null) {
            this.K();
        }
        return this.E;
    }

    @Override
    public PointF[] e_() {
        if (this.E == null) {
            this.K();
        }
        return this.F;
    }

    @Override
    public void a(com.corrodinggames.rts.gameFramework.j_.as as2) throws IOException {
        as2.a(11);
        as2.a(this.e);
        as2.a(this.m);
        as2.a(this.n);
        as2.a(this.B.size());
        for (am am2 : this.B) {
            as2.a(am2);
        }
        as2.a(this.r);
        as2.a(this.o);
        as2.a(this.f);
        as2.a(this.s);
        as2.a(this.v);
        int n2 = 0;
        if (this.dT != null) {
            n2 = (byte)this.dT.length;
        }
        as2.c(n2);
        if (this.dT != null) {
            for (int i2 = 0; i2 < n2; ++i2) {
                com.corrodinggames.rts.game.units.custom.b_.i i3 = this.dT[i2];
                as2.a(i3.b);
                as2.a(i3.c);
                as2.a(i3.d);
                as2.a(i3.i);
                as2.a(i3.k);
                as2.a(i3.j);
                as2.a(i3.m);
                as2.a(i3.n);
            }
        }
        this.dL.a(as2);
        as2.a(this.z);
        as2.a(this.i);
        as2.a(this.h);
        boolean bl2 = this.ed != this.x.O;
        as2.a(bl2);
        if (bl2) {
            com.corrodinggames.rts.game.units.custom.g.a(this.ed, as2);
        }
        com.corrodinggames.rts.game.units.custom.as.a(this.y, this, as2);
        as2.a(this.q);
        super.a(as2);
    }

    @Override
    public void a(com.corrodinggames.rts.gameFramework.j_.k k2) throws IOException {
        if (k2.b() >= 32) {
            boolean bl2;
            as as2;
            int n2;
            int n3 = k2.f();
            this.e = k2.g();
            this.m = k2.g();
            this.n = k2.e();
            this.B.clear();
            int n4 = k2.f();
            for (n2 = 0; n2 < n4; ++n2) {
                am am2 = k2.o();
                if (am2 == null) continue;
                this.B.add(am2);
            }
            if (n3 >= 1) {
                this.r = k2.e();
            }
            if (n3 >= 2) {
                this.o = k2.g();
            }
            if (n3 >= 3) {
                this.f = k2.g();
                this.s = k2.g();
            }
            if (n3 >= 4) {
                this.v = k2.e();
            }
            if (n3 >= 5 && (n2 = (int)k2.d()) != 0) {
                this.du();
                if (this.dT == null) {
                    com.corrodinggames.rts.gameFramework.l.e("readIn: legs==null but leg data found in save, this might be due to missing or changed mods");
                }
                for (int i2 = 0; i2 < n2; ++i2) {
                    com.corrodinggames.rts.game.units.custom.b_.i i3;
                    if (this.dT == null) {
                        i3 = new com.corrodinggames.rts.game.units.custom.b_.i();
                    } else if (i2 >= this.dT.length) {
                        com.corrodinggames.rts.gameFramework.l.e("readIn: legs " + i2 + ">=" + this.dT.length);
                        i3 = new com.corrodinggames.rts.game.units.custom.b_.i();
                    } else {
                        i3 = this.dT[i2];
                    }
                    i3.b = k2.g();
                    i3.c = k2.g();
                    i3.d = k2.g();
                    i3.i = k2.g();
                    i3.k = k2.e();
                    i3.o = true;
                    i3.j = k2.e();
                    i3.m = k2.e();
                    i3.n = k2.e();
                }
            }
            if (n3 >= 6) {
                this.dL.a(k2);
            }
            if (n3 >= 7 && (as2 = k2.q()) != null) {
                if (as2 instanceof l) {
                    this.z = (l)as2;
                } else {
                    com.corrodinggames.rts.gameFramework.l.b("Got non CustomUnitMetadata object of:" + as2.i() + " loading real_meta");
                    this.z = com.corrodinggames.rts.game.units.custom.l.b;
                }
            }
            if (n3 >= 8) {
                this.i = k2.e();
                this.h = k2.e();
            }
            if (n3 >= 9 && (bl2 = k2.e())) {
                this.a(com.corrodinggames.rts.game.units.custom.g.a(k2), true);
            }
            if (n3 >= 10) {
                com.corrodinggames.rts.game.units.custom.as.a(this, k2, n3);
            }
            if (n3 >= 11) {
                this.q = k2.g();
            }
        }
        super.a(k2);
        if (this.dT != null) {
            this.dP = this.eo;
            this.dQ = this.ep;
            this.dR = this.eq;
            this.dS = this.cg;
        }
    }

    @Override
    public boolean cr() {
        return this.x.eM > 0;
    }

    @Override
    public int bB() {
        return this.B.size();
    }

    @Override
    public boolean bA() {
        return this.n;
    }

    @Override
    public boolean d(am am2, boolean bl2) {
        boolean bl3;
        if (this.x.eM == 0) {
            return false;
        }
        if (this.n) {
            return false;
        }
        if (this.cm < 1.0f) {
            return false;
        }
        if (!this.G(am2)) {
            return false;
        }
        if (am2 == this) {
            return false;
        }
        if (!(this.bX == am2.bX || bl2 || this.x.cB && this.bX == com.corrodinggames.rts.game.n.i)) {
            return false;
        }
        if (this.x.eP != null && !this.x.eP.a() && !com.corrodinggames.rts.game.units.custom.g.a(this.x.eP, am2.de())) {
            return false;
        }
        if (this.x.eQ.size() > 0) {
            bl3 = false;
            for (Object aoObj : this.x.eQ) {
                ao ao2 = (ao)aoObj;
                if (ao2 != am2.h()) continue;
                bl3 = true;
                break;
            }
            if (!bl3) {
                return false;
            }
        }
        bl3 = this.x.eR;
        return com.corrodinggames.rts.gameFramework.utility.y.a(am2, bl3, this.x.eS);
    }

    @Override
    public boolean e(am am2, boolean bl2) {
        if (!this.d(am2, bl2)) {
            return false;
        }
        this.C(am2);
        return true;
    }

    public void C(am am2) {
        am2.cN = this;
        this.B.add(am2);
        if (this.x.cC && this.bX == com.corrodinggames.rts.game.n.i) {
            this.e(am2.bX);
        }
        this.a(com.corrodinggames.rts.game.units.custom.af.l, am2);
        am2.a(com.corrodinggames.rts.game.units.custom.af.o, this);
        com.corrodinggames.rts.gameFramework.l l2 = com.corrodinggames.rts.gameFramework.l.B();
        l2.bS.l(am2);
    }

    public void D(am am2) {
        this.a(com.corrodinggames.rts.game.units.custom.af.m, am2);
        am2.a(com.corrodinggames.rts.game.units.custom.af.p, this);
        if (this.x.cD && this.B.size() == 0) {
            this.e(com.corrodinggames.rts.game.n.i);
        }
    }

    @Override
    public void e(am am2) {
        if (am2.cN == this) {
            this.B.remove(am2);
            am2.cN = null;
            this.D(am2);
        } else {
            com.corrodinggames.rts.gameFramework.l.g("Unit is not being transported");
        }
    }

    public void L() {
        if (this.x.eM == 0) {
            return;
        }
        this.n = true;
        this.m = 30.0f;
    }

    public void M() {
        if (this.x.eM == 0) {
            return;
        }
        this.n = false;
    }

    public boolean g(boolean bl2) {
        if (this.B.size() == 0) {
            return false;
        }
        boolean bl3 = this.B.size() % 2 == 0;
        am am2 = (am)this.B.remove(this.B.size() - 1);
        return this.b(am2, bl2, bl3);
    }

    public boolean a(am am2, boolean bl2, boolean bl3) {
        this.B.remove(am2);
        return this.b(am2, bl2, bl3);
    }

    private boolean b(am am2, boolean bl2, boolean bl3) {
        boolean bl4;
        float f2 = 180.0f;
        if (this.x.dk != null) {
            f2 = this.x.dk.floatValue();
        }
        float f3 = 70.0f;
        if (this.x.dn != null) {
            f3 = this.x.dn.floatValue();
        }
        float f4 = 7.0f;
        float f5 = this.x.di;
        float f6 = this.x.dj;
        float f7 = this.eo + com.corrodinggames.rts.gameFramework.f.k(this.cg + f2) * f6 - com.corrodinggames.rts.gameFramework.f.j(this.cg + f2) * f5;
        float f8 = this.ep + com.corrodinggames.rts.gameFramework.f.j(this.cg + f2) * f6 + com.corrodinggames.rts.gameFramework.f.k(this.cg + f2) * f5;
        f7 += com.corrodinggames.rts.gameFramework.f.k(this.cg + 90.0f) * (bl3 ? -f4 : f4);
        f8 += com.corrodinggames.rts.gameFramework.f.j(this.cg + 90.0f) * (bl3 ? -f4 : f4);
        if (!bl2 && !this.bI()) {
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(am2, f7, f8)) {
                f7 += 10.0f;
            }
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(am2, f7, f8)) {
                f7 -= 20.0f;
            }
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(am2, f7, f8)) {
                f7 -= 10.0f;
                f8 += 10.0f;
            }
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(am2, f7, f8)) {
                f8 -= 20.0f;
            }
        }
        if (!(bl2 || com.corrodinggames.rts.gameFramework.utility.y.a(am2, f7, f8) || this.bI())) {
            bl4 = false;
        } else {
            bl4 = true;
            boolean bl5 = false;
            com.corrodinggames.rts.game.units.custom.b_.n n2 = null;
            if (am2 instanceof y) {
                y y2 = (y)am2;
                if (y2.cO == this) {
                    n2 = y2.dn();
                    if (n2 == null) {
                        com.corrodinggames.rts.gameFramework.l.e("Unload, attachment data is null");
                    }
                    if (n2 != null) {
                        bl5 = n2.E;
                    }
                }
            }
            com.corrodinggames.rts.gameFramework.utility.y.a(am2, this);
            float f9 = this.cg + f2;
            if (!bl5) {
                am2.eo = f7;
                am2.ep = f8;
                am2.cg = f9;
                am2.cd = 0.0f;
                am2.cc = 0.0f;
                am2.bZ = 0.0f;
                am2.ca = 0.0f;
                am2.bZ += 0.1f;
            }
            am2.bR = this;
            am2.bS = 45.0f;
            if (bl5) {
                am2.bS = 85.0f;
            }
            if (am2 instanceof y) {
                y y3 = (y)am2;
                if (!bl5) {
                    y3.j(am2.cg);
                }
                if (!this.x.eW.read(this)) {
                    y3.az();
                    if (f3 != 0.0f) {
                        y3.d(am2.eo + com.corrodinggames.rts.gameFramework.f.k(f9 + (bl3 ? -f4 : f4)) * f3, am2.ep + com.corrodinggames.rts.gameFramework.f.j(f9 + (bl3 ? -f4 : f4)) * f3);
                    }
                    y3.ac = 0;
                } else {
                    y3.aH();
                }
            }
            if (!bl5) {
                if (!this.x.dm) {
                    am2.eq = this.eq;
                }
                am2.eq += this.x.dl;
            }
            if (am2 instanceof j) {
                ((j)am2).dF();
            }
        }
        if (!bl4) {
            this.B.add(am2);
        } else {
            this.D(am2);
        }
        return bl4;
    }

    @Override
    public int bY() {
        if (this.x.eM == 0 || !this.x.x) {
            return -1;
        }
        return this.dI();
    }

    @Override
    public int bZ() {
        if (this.x.eM == 0 || !this.x.x) {
            return -1;
        }
        return this.x.eM;
    }

    public void ds() {
        if (this.B.a > 0) {
            boolean bl2 = this.x.eV.read(this);
            this.h(bl2);
        }
    }

    public void h(boolean bl2) {
        for (am am2 : this.B) {
            am2.cN = null;
            am2.eo = this.eo + com.corrodinggames.rts.gameFramework.f.k(this.cg) * -9.0f;
            am2.ep = this.ep + com.corrodinggames.rts.gameFramework.f.j(this.cg) * -9.0f;
            if (!bl2) continue;
            am2.cj();
        }
        this.B.clear();
    }

    @Override
    public void bu() {
        if (!this.bV) {
            this.a(com.corrodinggames.rts.game.units.custom.af.c);
        }
        Object[] objectArray = this.x.h.a();
        for (int i2 = this.x.h.a - 1; i2 >= 0; --i2) {
            com.corrodinggames.rts.game.units.custom.b_.a a2 = (com.corrodinggames.rts.game.units.custom.b_.a)objectArray[i2];
            a2.b(this);
        }
        super.bu();
    }

    @Override
    public void a() {
        this.ds();
        Object[] objectArray = this.x.h.a();
        for (int i2 = this.x.h.a - 1; i2 >= 0; --i2) {
            com.corrodinggames.rts.game.units.custom.b_.a a2 = (com.corrodinggames.rts.game.units.custom.b_.a)objectArray[i2];
            a2.c(this);
        }
        com.corrodinggames.rts.game.n.a(this);
        this.dL.a(true);
        super.a();
    }

    public l dt() {
        return this.x;
    }

    @Override
    public boolean I() {
        if (this.x.aH) {
            return false;
        }
        if (this.g) {
            return false;
        }
        return this.cO == null;
    }

    @Override
    public boolean aR() {
        if (this.x.dP) {
            return false;
        }
        com.corrodinggames.rts.game.units.custom.b_.n n2 = this.dn();
        return n2 == null || n2.O;
    }

    @Override
    public boolean aS() {
        if (this.x.aH) {
            return false;
        }
        com.corrodinggames.rts.game.units.custom.b_.n n2 = this.dn();
        return n2 == null || n2.H;
    }

    @Override
    public ao h() {
        return this.x.fh;
    }

    @Override
    public boolean i() {
        if (this.x.fh == com.corrodinggames.rts.game.units.ao.d) {
            return this.eq >= 4.0f;
        }
        return false;
    }

    @Override
    public boolean Q() {
        return this.eq <= -1.0f;
    }

    @Override
    public boolean cv() {
        return this.h() == com.corrodinggames.rts.game.units.ao.e;
    }

    @Override
    public boolean ct() {
        return this.h() == com.corrodinggames.rts.game.units.ao.d;
    }

    @Override
    public com.corrodinggames.rts.gameFramework.m.e v() {
        if (this.bX.k == -1 || this.x.as == null) {
            return null;
        }
        return this.x.as[this.bX.R()];
    }

    @Override
    public com.corrodinggames.rts.gameFramework.m.e d() {
        if (this.bV && this.x.an != null) {
            return this.x.an;
        }
        return this.x.ar[this.bX.R()];
    }

    @Override
    public com.corrodinggames.rts.gameFramework.m.e k() {
        return this.x.ap;
    }

    @Override
    public boolean F() {
        return com.corrodinggames.rts.gameFramework.l.B().bQ.renderExtraShadows && (!this.bV || this.eq >= 1.0f) && this.eq >= -1.0f;
    }

    @Override
    public com.corrodinggames.rts.gameFramework.m.e d(int n2) {
        bn bn2 = this.x.fQ[n2];
        if (bn2.C != null && bn2.C.read(this)) {
            return null;
        }
        if (bn2.aE != null) {
            return bn2.aE[this.bX.R()];
        }
        if (bn2.aD != null) {
            return bn2.aD;
        }
        if (this.x.at != null) {
            return this.x.at[this.bX.R()];
        }
        return this.x.ao;
    }

    @Override
    public float h(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.aG;
    }

    @Override
    public float i(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.aH;
    }

    @Override
    public boolean e() {
        return false;
    }

    @Override
    public void bq() {
        if (!this.x.eJ) {
            super.bq();
        }
    }

    @Override
    public void U() {
        super.U();
        for (int i2 = 0; i2 < this.x.fQ.length; ++i2) {
            ap ap2 = this.cL[i2];
            com.corrodinggames.rts.gameFramework.l.e("Dir was:" + ap2.a + " for name:" + this.x.fQ[i2].a);
            com.corrodinggames.rts.gameFramework.l.e("lockDelay:" + ap2.d + " shootCooldown:" + ap2.e);
            com.corrodinggames.rts.gameFramework.l.e("updateAndShouldResetTurret:" + this.b(i2, 0.0f));
            float f2 = this.C(i2);
            com.corrodinggames.rts.gameFramework.l.e("idleDir:" + f2);
            float f3 = com.corrodinggames.rts.gameFramework.f.c(ap2.a, f2, 360.0f);
            com.corrodinggames.rts.gameFramework.l.e("diffDir:" + f3);
        }
    }

    public void a(l l2, boolean bl2, boolean bl3) {
        this.a(l2, bl2, bl3, null);
    }

    public void a(l l2, boolean bl2, boolean bl3, at[] atArray) {
        Object object;
        Object[] objectArray;
        com.corrodinggames.rts.game.units.custom.as as2;
        l l3;
        com.corrodinggames.rts.gameFramework.l l4;
        block52: {
            int n2;
            block51: {
                int n3;
                bn bn2;
                l4 = com.corrodinggames.rts.gameFramework.l.B();
                l3 = this.x;
                as2 = this.y;
                this.x = l2;
                this.dz = this.x;
                this.y = l2.cL;
                if (bl3) {
                    com.corrodinggames.rts.game.units.custom.as.a(this, as2, l3);
                } else if (atArray != null) {
                    com.corrodinggames.rts.game.units.custom.as.a(this, as2, atArray);
                }
                this.bS();
                if (!bl3) {
                    this.j(true);
                }
                if (bl2) break block51;
                if (l2.fQ.length <= 1) break block52;
                n2 = 1;
                if (l2.fQ.length != l3.fQ.length) {
                    n2 = 0;
                } else {
                    for (int i2 = 0; i2 < l2.fQ.length; ++i2) {
                        bn turCur = l2.fQ[i2];
                        bn2 = l3.fQ[i2];
                        if (turCur.a.equalsIgnoreCase(bn2.a)) continue;
                        n2 = 0;
                        break;
                    }
                }
                if (n2 != 0) break block52;
                ap[] apArray = new ap[l2.fQ.length];
                for (n3 = 0; n3 < l2.fQ.length; ++n3) {
                    bn2 = l2.fQ[n3];
                    object = l3.e(bn2.a);
                    if (object == null) continue;
                    apArray[bn2.e] = this.cL[((bn)object).e];
                    this.cL[((bn)object).e] = null;
                }
                for (n3 = 0; n3 < l2.fQ.length; ++n3) {
                    if (apArray[n3] != null) continue;
                    for (int i3 = 0; i3 < l2.fQ.length; ++i3) {
                        if (this.cL[i3] == null) continue;
                        apArray[n3] = this.cL[i3];
                        this.cL[i3] = null;
                        break;
                    }
                    if (apArray[n3] == null) {
                        apArray[n3] = new ap();
                    }
                    apArray[n3].a(this.cg);
                }
                this.cL = apArray;
                break block52;
            }
            for (n2 = 0; n2 < l2.fQ.length; ++n2) {
                float f2 = this.cg + this.B(n2);
                this.cL[n2].a(f2);
            }
        }
        if (this.x.ae) {
            this.V(this.x.af);
            this.W(this.x.ag);
        } else {
            this.T(this.x.af);
            this.U(this.x.ag);
        }
        this.ew = false;
        this.cj = this.x.cW;
        this.ck = this.x.dd;
        this.a = this.bV ? 0 : this.x.Y;
        this.g = false;
        if (bl2) {
            this.eq += this.x.dS;
        }
        float f3 = this.cv;
        this.cv = this.y.c;
        if (bl2) {
            this.o(this.cv);
        } else if (f3 == 0.0f) {
            this.o(this.cv);
        } else {
            this.o(this.cu / f3 * this.cv);
        }
        float f4 = this.cA;
        this.cA = this.y.g;
        if (this.x.cM) {
            if (this.cx > this.cA) {
                this.cx = this.cA;
            }
        } else {
            this.cx = bl2 ? this.cA : (f4 == 0.0f ? this.cA : this.cx / f4 * this.cA);
        }
        if (this.x.cO) {
            if (this.cB > this.y.d) {
                this.cB = this.y.d;
            }
        } else {
            this.cB = bl2 ? this.y.d * this.x.cS : (as2.d == 0.0f ? this.y.d : this.cB / as2.d * this.y.d);
        }
        if (this.bX == null) {
            this.M = this.x.ad;
        } else {
            this.S();
        }
        if (this.x.aH && bl2) {
            this.cg = -90.0f;
        }
        this.f_();
        if (!(bl2 || this.bx == null && this.by == null || com.corrodinggames.rts.game.units.custom.d_.b.b(this.x.ch, l3.ch) && com.corrodinggames.rts.game.units.custom.d_.b.b(this.x.cj, l3.cj))) {
            this.bx = null;
            this.by = null;
        }
        if (!bl2) {
            boolean bl4;
            boolean bl5 = bl4 = this.x.j() != l3.j();
            if (this.x.j()) {
                this.cd = 0.0f;
                this.cc = 0.0f;
                if (l3.j() && !this.x.cX.equals(l3.cX)) {
                    bl4 = true;
                }
            }
            if (bl4) {
                l4.bU.a(this);
            }
        }
        this.j = 1.0f;
        if (this.x.cI != -2) {
            // empty if block
        }
        if (!this.bV) {
            this.dF();
        }
        if (this.x.eF) {
            // empty if block
        }
        this.du();
        this.dg().a(this.x);
        if (!bl2) {
            int n4 = this.bl();
            for (int i4 = 0; i4 < n4; ++i4) {
                object = this.cL[i4];
                bn bn3 = this.x.fQ[i4];
                if (bn3 == null) continue;
                if (((ap)object).e > bn3.m) {
                    ((ap)object).e = bn3.m;
                }
                if (!(((ap)object).f > bn3.n)) continue;
                ((ap)object).f = bn3.n;
            }
        }
        if (!bl2) {
            if (!this.x.dc) {
                this.dL.b = null;
            }
            if (this.x.fg != l3.fg) {
                this.aH();
            }
        }
        if (this.x.cD && this.B.size() == 0) {
            this.b(com.corrodinggames.rts.game.n.i);
        }
        if (this.cG && !l4.bS.i(this)) {
            l4.bS.l(this);
        }
        if (!bl2) {
            int n5;
            objectArray = this.x.h.a();
            for (n5 = this.x.h.a - 1; n5 >= 0; --n5) {
                object = (com.corrodinggames.rts.game.units.custom.b_.a)objectArray[n5];
                ((com.corrodinggames.rts.game.units.custom.b_.a)object).a(this, l3);
            }
            if (this.cm >= 1.0f) {
                if (this.y.n > as2.n) {
                    this.c(false);
                }
            } else {
                int n6;
                n5 = l3.dh != -1 ? l3.dh : as2.n;
                int n7 = n6 = this.x.dh != -1 ? this.x.dh : this.y.n;
                if (n6 > n5) {
                    this.c(false);
                }
            }
        }
        if (this.i && this.x.dv != null) {
            this.b.a(this.x.dv, 7, true);
        }
    }

    @Override
    public void f_() {
        if (this.x.aH) {
            this.bT = false;
        } else if (!this.bV) {
            this.bT = true;
            if (this.x.eC) {
                this.bT = false;
            }
        } else {
            this.bT = false;
        }
        if (this.cO != null) {
            this.bT = false;
        }
    }

    public j(boolean bl2, l l2) {
        super(bl2);
        this.a(l2, true, false);
    }

    @Override
    public void a(float f2) {
        // stubbed runtime tick for headless validator
    }

    @Override
    public float cy() {
        int n2 = this.x.co.b;
        if (!this.p) {
            return 0.0f;
        }
        return (float)n2 * this.x.cs;
    }

    @Override
    public f cz() {
        if (!this.p) {
            return com.corrodinggames.rts.game.units.custom.e_.f.a;
        }
        return this.x.cp;
    }

    @Override
    public f cA() {
        if (!this.p) {
            return com.corrodinggames.rts.game.units.custom.e_.f.a;
        }
        return this.x.cq;
    }

    @Override
    public boolean a(int n2, am am2, boolean bl2, boolean bl3) {
        bn bn2 = this.x.fQ[n2];
        return this.a(bn2, n2, am2, bl2, bl3);
    }

    public final boolean a(bn bn2, int n2, float f2, float f3, boolean bl2) {
        com.corrodinggames.rts.gameFramework.l l2 = com.corrodinggames.rts.gameFramework.l.B();
        float f4 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, f2, f3);
        if (f4 > bn2.ae) {
            if (this.bX == l2.bs) {
                l2.bS.b("Location too far");
            }
            return false;
        }
        if (f4 < bn2.ah) {
            if (this.bX == l2.bs) {
                l2.bS.b("Location too close");
            }
            return false;
        }
        return true;
    }

    public final boolean a(bn bn2, int n2, am am2, boolean bl2, boolean bl3) {
        float f2;
        float f3;
        float f4;
        if (!bl2 && (bn2.I || bl3)) {
            f4 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, am2.eo, am2.ep);
            if (f4 > bn2.ae) {
                return false;
            }
            if (f4 < bn2.ah) {
                return false;
            }
        }
        if (!bn2.H) {
            return true;
        }
        if (bn2.ai != -1.0f && com.corrodinggames.rts.gameFramework.f.c(f3 = com.corrodinggames.rts.gameFramework.f.c(f4 = bn2.w != -1 ? this.cL[bn2.w].a + bn2.j : this.cg + bn2.j, f2 = com.corrodinggames.rts.gameFramework.f.d(this.eo, this.ep, am2.eo, am2.ep), 360.0f)) > bn2.ai) {
            return false;
        }
        if (bn2.N != null && !bn2.N.read(this)) {
            return false;
        }
        if (bn2.O != null && !com.corrodinggames.rts.game.units.custom.g.a(bn2.O, am2.de())) {
            return false;
        }
        if (bn2.P != null && com.corrodinggames.rts.game.units.custom.g.a(bn2.P, am2.de())) {
            return false;
        }
        if (am2.i()) {
            if (bn2.J != null) {
                return bn2.J.read(this);
            }
            return true;
        }
        if (am2.Q()) {
            if (bn2.L != null) {
                return bn2.L.read(this);
            }
            return true;
        }
        if (bn2.M != null && !bn2.M.read(this) && !am2.cH()) {
            return false;
        }
        if (bn2.K != null) {
            return bn2.K.read(this);
        }
        return true;
    }

    @Override
    public void a(am am2, int n2) {
        bn bn2 = this.x.fQ[n2];
        if (!bn2.B) {
            return;
        }
        if (!this.a(bn2, n2, am2, false, false)) {
            return;
        }
        for (int i2 = 0; i2 < this.x.fQ.length; ++i2) {
            bn bn3 = this.x.fQ[i2];
            if (bn3 == null || i2 == n2 || bn3.ao == null || bn3.ao != bn2 || !(this.cL[i2].e < 9000.0f - (this.b(n2) * 0.5f - bn3.n))) continue;
            this.cL[i2].e = 0.0f;
        }
        if (bn2.w != -1) {
            bn bn4 = this.x.fQ[bn2.w];
            if (!bn4.B && bn4.p != 0.0f) {
                this.cL[bn2.w].e = this.b(bn2.w) + this.t(bn2.w);
            }
        }
        this.b.a(this.x.du, 11, true);
        this.b(bn2);
        this.a(am2, -1.0f, -1.0f, n2, null, 0);
    }

    public boolean a(bn bn2) {
        if (bn2.u > 0.0f) {
            if (bn2.u > this.cB) {
                return false;
            }
            if (this.v) {
                return false;
            }
        }
        return bn2.v == null || bn2.v.b(this);
    }

    public void b(bn bn2) {
        if (bn2.u > 0.0f) {
            this.cB -= bn2.u;
            if (this.cB < bn2.u && this.x.cR) {
                this.v = true;
            }
        }
        if (bn2.v != null) {
            bn2.v.a(this);
        }
    }

    public static com.corrodinggames.rts.game.f a(am am2, int n2, bh bh2, float f2, float f3, float f4, float f5) {
        return null;
    }

    public static void a(com.corrodinggames.rts.game.f f2, am am2, int n2, bh bh2, float f3, float f4, float f5, float f6) {
        // stubbed runtime projectile helper
    }

    public com.corrodinggames.rts.game.f a(am am2, float f2, float f3, int n2, bh bh2, int n3) {
        return null;
    }

    @Override
    public float m() {
        return this.y.i;
    }

    @Override
    public int y() {
        if (this.y.o != -1) {
            return this.y.o;
        }
        return super.y();
    }

    @Override
    public int u(am am2) {
        int n2 = am2.r().a(this);
        if (this.x.aX != -1) {
            if (this.x.aY) {
                int n3 = (int)((float)this.x.aX + this.cj);
                if (am2 != null) {
                    n3 = (int)((float)n3 + am2.cj);
                }
                return n3 + n2;
            }
            return this.x.aX + n2;
        }
        return this.y() + n2;
    }

    @Override
    public int v(am am2) {
        int n2 = am2.r().a(this);
        if (this.x.aZ != -1) {
            if (this.x.ba) {
                int n3 = (int)((float)this.x.aZ + this.cj);
                if (am2 != null) {
                    n3 = (int)((float)n3 + am2.cj);
                }
                return n3 + n2;
            }
            return this.x.aZ + n2;
        }
        return this.y() + n2;
    }

    @Override
    public boolean w(am am2) {
        return this.x.ba;
    }

    @Override
    public boolean x(am am2) {
        return this.x.aY;
    }

    @Override
    public float cx() {
        return this.y.r;
    }

    @Override
    public float c(am am2) {
        return this.x.bb;
    }

    @Override
    public float z(am am2) {
        boolean bl2;
        float f2 = this.x.bc;
        boolean bl3 = bl2 = am2.g() > 0.0f;
        if (bl2) {
            f2 = am2.g() * this.x.bd;
        }
        return f2;
    }

    @Override
    public float f(am am2) {
        return this.x.be;
    }

    @Override
    public float b(am am2) {
        return this.x.bf;
    }

    @Override
    public float z() {
        return this.y.j * this.j;
    }

    @Override
    public float aZ() {
        return this.x.ej;
    }

    @Override
    public float ba() {
        return this.x.ek;
    }

    @Override
    public float A() {
        return this.y.k;
    }

    @Override
    public float c(int n2) {
        bn bn2 = this.x.fQ[n2];
        if (bn2.U != null) {
            return bn2.U.floatValue();
        }
        return this.x.eb;
    }

    @Override
    public float x(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.Q;
    }

    @Override
    public float w(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.V;
    }

    @Override
    public float y(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.W;
    }

    @Override
    public float B() {
        return this.x.eo;
    }

    @Override
    public float cD() {
        return this.x.bH * this.c;
    }

    @Override
    public float p(int n2) {
        return this.x.bI;
    }

    @Override
    public float d(boolean bl2) {
        if (!this.x.dB) {
            return 0.0f;
        }
        if (bl2 && this.x.dD) {
            return this.cL[this.x.dG].a + 90.0f;
        }
        if (this.x.dC) {
            return this.cL[this.x.dG].a + 90.0f;
        }
        return super.d(bl2);
    }

    @Override
    public PointF cY() {
        PointF pointF = H;
        l l2 = this.x;
        if (l2.dC && this.cL[l2.dG].e != 0.0f) {
            bn bn2 = l2.dF;
            if (bn2.p != 0.0f) {
                pointF.a(this.G(l2.dG));
                pointF.b(-this.eo, -this.ep);
                return pointF;
            }
        }
        pointF.a = 0.0f;
        pointF.b = 0.0f;
        return pointF;
    }

    @Override
    public PointF aP() {
        l l2 = this.x;
        PointF pointF = this.cY();
        com.corrodinggames.rts.game.units.custom.j.I.a = pointF.a + l2.cJ;
        com.corrodinggames.rts.game.units.custom.j.I.b = pointF.b + l2.cK;
        return I;
    }

    @Override
    public boolean c(float f2) {
        return false;
    }

    @Override
    public com.corrodinggames.rts.gameFramework.m.e T() {
        return this.x.au;
    }

    @Override
    public float C() {
        return this.x.dN;
    }

    @Override
    public float D() {
        return this.x.dO;
    }

    @Override
    public boolean bi() {
        return this.x.dX;
    }

    @Override
    public boolean bj() {
        return this.x.dY;
    }

    @Override
    public boolean l() {
        return this.x.ep;
    }

    @Override
    public boolean ag() {
        return this.x.er.read(this);
    }

    @Override
    public boolean af() {
        return this.x.eq.read(this);
    }

    @Override
    public boolean ae() {
        return this.x.es.read(this);
    }

    @Override
    public boolean ah() {
        if (this.x.et == null) {
            return true;
        }
        return this.x.et.read(this);
    }

    @Override
    public boolean k(am am2) {
        l l2 = this.x;
        if (l2.eu) {
            if (l2.ev != null && !com.corrodinggames.rts.game.units.custom.g.a(l2.ev, am2.de())) {
                return false;
            }
            if (l2.ew != null && com.corrodinggames.rts.game.units.custom.g.a(l2.ew, am2.de())) {
                return false;
            }
            if (l2.ex) {
                boolean bl2 = false;
                for (int i2 = 0; i2 < l2.fQ.length; ++i2) {
                    bn bn2 = l2.fQ[i2];
                    if (bn2.P != null && com.corrodinggames.rts.game.units.custom.g.a(bn2.P, am2.de()) || bn2.O != null && !com.corrodinggames.rts.game.units.custom.g.a(bn2.O, am2.de())) continue;
                    bl2 = true;
                    break;
                }
                if (!bl2) {
                    return false;
                }
            }
        }
        if (am2.i()) {
            return this.af();
        }
        if (am2.Q()) {
            return this.ae();
        }
        if (!this.ah() && !am2.cH()) {
            return false;
        }
        return this.ag();
    }

    @Override
    public boolean E() {
        return this.x.ey;
    }

    @Override
    public float g(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.X;
    }

    @Override
    public float z(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.ab;
    }

    @Override
    public float A(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.ah;
    }

    @Override
    public float B(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.j;
    }

    @Override
    public float C(int n2) {
        bn bn2 = this.x.fQ[n2];
        float f2 = bn2.w != -1 ? this.cL[bn2.w].a : this.cg;
        f2 = this.ci && (double)this.bc() > 0.95 ? (f2 += bn2.k) : (f2 += bn2.j);
        if (bn2.ar != 0.0f) {
            return 999.0f;
        }
        return f2;
    }

    @Override
    public boolean bm() {
        return this.x.dL;
    }

    @Override
    public float q(int n2) {
        bn bn2 = this.x.fQ[n2];
        if (!bn2.B) {
            return 0.0f;
        }
        bh bh2 = this.x.fR[bn2.a(this)];
        float f2 = 0.0f;
        if (!bh2.s) {
            f2 += (float)bh2.b;
        }
        f2 += (float)bh2.c;
        if (!bh2.aN) {
            f2 *= this.y.f;
        }
        return f2;
    }

    @Override
    public float b(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.m * this.y.e;
    }

    @Override
    public float e(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.n;
    }

    @Override
    public float f(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.o;
    }

    @Override
    public boolean s(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.s;
    }

    @Override
    public float t(int n2) {
        bn bn2 = this.x.fQ[n2];
        if (bn2.t == 0.0f || bn2.n == 0.0f) {
            return 0.0f;
        }
        return -(bn2.t * (this.cL[n2].f / bn2.n));
    }

    @Override
    public boolean r(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.B;
    }

    @Override
    public void b(am am2, int n2) {
        bn bn2 = this.x.fQ[n2];
        if (bn2.F != null) {
            PointF pointF = this.E(n2);
            bn2.F.a(pointF.a, pointF.b, this.eq, this.cL[n2].a, this);
        }
    }

    @Override
    public boolean u(int n2) {
        bn bn2 = this.x.fQ[n2];
        if (!this.a(bn2)) {
            return false;
        }
        return super.u(n2);
    }

    @Override
    public int s(am am2) {
        return this.x.eB;
    }

    @Override
    public boolean bO() {
        return this.x.eD;
    }

    @Override
    public boolean bP() {
        return this.x.eE;
    }

    @Override
    public float bN() {
        return this.y.b;
    }

    @Override
    public boolean cG() {
        return this.x.aq;
    }

    @Override
    public Rect a_(boolean bl2) {
        if (bl2 && !this.x.aq) {
            return super.a_(bl2);
        }
        if (this.bV) {
            return super.a_(bl2);
        }
        l l2 = this.x;
        int n2 = this.a;
        int n3 = 0;
        m m2 = l2.dI;
        if (this.b.a != null && this.b.a.k != null) {
            m2 = this.b.a.k;
        }
        if (m2 != null) {
            float f2;
            float f3 = m2.b;
            if (f3 < 0.0f) {
                f3 = -f3;
                f2 = -this.cg;
                if (m2.a) {
                    f2 = -this.cL[l2.dG].a;
                }
            } else {
                f2 = this.cg;
                if (m2.a) {
                    f2 = this.cL[l2.dG].a;
                }
            }
            int n4 = (int)((f2 - m2.e - f3 * 0.5f) / f3);
            int n5 = (int)(360.0f / f3);
            if ((n4 %= n5) < 0) {
                n4 += n5;
            }
            if (m2.c > 0) {
                n2 += n4 * m2.c;
            }
            if (m2.d > 0) {
                n3 += n4 * m2.d;
            }
        }
        if (n2 >= l2.V) {
            n3 += n2 / l2.V;
            n2 %= l2.V;
        }
        return super.a(bl2, n2, n3);
    }

    @Override
    public RectF cF() {
        RectF rectF = super.cF();
        if (this.x.ak) {
            rectF.a(this.x.ah, (float)this.x.ai - this.x.aj);
        }
        return rectF;
    }

    @Override
    public int bl() {
        if (this.x == null) {
            return 1;
        }
        return this.x.fQ.length;
    }

    @Override
    public int v(int n2) {
        return this.x.fQ[n2].x;
    }

    @Override
    public com.corrodinggames.rts.gameFramework.utility.ai F(int n2) {
        return this.a(n2, false);
    }

    @Override
    public PointF G(int n2) {
        com.corrodinggames.rts.gameFramework.utility.ai ai2 = this.a(n2, false);
        com.corrodinggames.rts.game.units.custom.j.K.a = ai2.a;
        com.corrodinggames.rts.game.units.custom.j.K.b = ai2.b;
        return K;
    }

    public com.corrodinggames.rts.gameFramework.utility.ai a(int n2, boolean bl2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        bn bn2 = this.x.fQ[n2];
        if (bn2.w == -1) {
            f6 = this.eo;
            f5 = this.ep;
            f4 = 0.0f;
            f3 = this.cg;
        } else {
            if (bl2) {
                throw new RuntimeException("Turret can not be attached to turret that is not attached to the body");
            }
            com.corrodinggames.rts.gameFramework.utility.ai ai2 = this.a(bn2.w, true);
            f6 = ai2.a;
            f5 = ai2.b;
            f4 = ai2.c;
            f3 = this.cL[bn2.w].a;
        }
        if (this.cL[n2].e > 0.0f && bn2.p != 0.0f) {
            float f7 = 0.0f;
            f2 = this.b(n2) + this.t(n2) - this.cL[n2].e;
            if (f2 < bn2.q) {
                f7 = f2 / bn2.q * bn2.p;
            } else if (f2 < bn2.q + bn2.r) {
                f7 = bn2.p - (f2 - bn2.q) / bn2.r * bn2.p;
            }
            if (f7 != 0.0f) {
                f6 += com.corrodinggames.rts.gameFramework.f.k(this.cL[n2].a) * f7;
                f5 += com.corrodinggames.rts.gameFramework.f.j(this.cL[n2].a) * f7;
            }
        }
        float f8 = bn2.f;
        f2 = bn2.g;
        float f9 = bn2.h;
        if (f8 != 0.0f || f2 != 0.0f) {
            float f10 = com.corrodinggames.rts.gameFramework.f.j(f3);
            float f11 = com.corrodinggames.rts.gameFramework.f.k(f3);
            f6 += f11 * f2 - f10 * f8;
            f5 += (f10 * f2 + f11 * f8) * bn2.i;
        }
        com.corrodinggames.rts.game.units.custom.j.dK.a = f6;
        com.corrodinggames.rts.game.units.custom.j.dK.b = f5;
        com.corrodinggames.rts.game.units.custom.j.dK.c = f4 += f9;
        return dK;
    }

    @Override
    public ArrayList N() {
        if (this.z != null) {
            return this.z.a(this.V());
        }
        return this.x.a(this.V());
    }

    @Override
    public s a(c c2) {
        l l2 = this.z != null ? this.z : this.x;
        return l2.a(c2);
    }

    @Override
    public int V() {
        return this.x.cl;
    }

    @Override
    public s e(as as2) {
        return this.dL.b(as2);
    }

    @Override
    public void a(s s2, boolean bl2, PointF pointF, am am2) {
        // stubbed runtime action exec
    }

    @Override
    public void a(s s2, boolean bl2) {
        this.a(s2, bl2, null, null);
    }

    @Override
    public void b(s s2, boolean bl2) {
        this.dL.a(s2, bl2);
    }

    @Override
    public void a(s s2) {
        this.dL.a(s2);
    }

    @Override
    public boolean a(s s2, float f2, float f3) {
        if (s2 instanceof g) {
            com.corrodinggames.rts.gameFramework.l l2 = com.corrodinggames.rts.gameFramework.l.B();
            g g2 = (g)s2;
            if (g2.a.ag != null && g2.a.ah == null) {
                if (g2.a.ag >= this.x.fQ.length) {
                    this.a("checkTargetedActionOrder: " + g2.a.ag + " larger than max turret size");
                    return true;
                }
                bn bn2 = this.x.fQ[g2.a.ag];
                boolean bl2 = true;
                if (!this.a(bn2, (int)g2.a.ag, f2, f3, bl2)) {
                    return false;
                }
                if (g2.a.al != null && com.corrodinggames.rts.gameFramework.utility.y.a(f2, f3, g2.a.al)) {
                    if (this.bX == l2.bs) {
                        l2.bS.b("Invalid map location (Must be passable by " + g2.a.al.name() + ")");
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void a(s s2, boolean bl2, float f2, float f3) {
        s s3;
        if (s2 instanceof g && (s3 = this.a(s2.N())) != null) {
            g g2 = (g)s3;
            Integer n2 = g2.a.ag;
            if (n2 != null && g2.a.ah == null && n2 < this.x.fQ.length) {
                bn bn2 = this.x.fQ[n2];
                if (bn2.ag > 0.0f) {
                    com.corrodinggames.rts.gameFramework.utility.y.b((am)this, bn2.ag, true);
                }
                com.corrodinggames.rts.gameFramework.utility.y.a((am)this, bn2.ad, true, true);
            }
            if (bl2 && g2.a.am != null) {
                g2.a.am.a(this, f2, f3);
            }
        }
        super.a(s2, bl2, f2, f3);
    }

    public boolean a(s s2, PointF pointF, am am2, int n2, int n3) {
        PointF pointF2 = null;
        am am3 = null;
        int n4 = 0;
        if (n2 > 0) {
            pointF2 = dM;
            am3 = dN;
            n4 = dO;
        }
        dM = pointF;
        dN = am2;
        dO = n3;
        boolean bl2 = this.a(s2, pointF, am2, n2);
        dM = pointF2;
        dN = am3;
        dO = n4;
        return bl2;
    }

    public boolean a(s s2, PointF objectArray, am am2, int n2) {
        return false;
    }

    public void b(com.corrodinggames.rts.game.units.d_.j j2) {
        s s2 = this.a(j2.j);
        if (s2 != null && s2 instanceof g) {
            g g2 = (g)s2;
            d d2 = g2.a;
            if (d2.ab != null) {
                com.corrodinggames.rts.game.units.custom.j.ec.a = this.eo;
                com.corrodinggames.rts.game.units.custom.j.ec.b = this.ep;
                PointF pointF = ec;
                am am2 = null;
                d2.ab.a(this, pointF, am2, 0, 0);
            }
        }
    }

    public boolean c(com.corrodinggames.rts.game.units.d_.j j2) {
        return true;
    }

    public void i(boolean bl2) {
        this.dL.a(bl2);
    }

    public void a(com.corrodinggames.rts.game.units.d_.j j2) {
        float f2;
        am am2;
        boolean bl2;
        s s2 = this.a(j2.j);
        if (s2 != null && (bl2 = this.a(s2, j2.h, j2.i, 0, 0))) {
            return;
        }
        float f3 = 0.0f;
        if (this.x.aH && this.x.dk != null) {
            f3 = this.cg + this.x.dk.floatValue();
            f3 += 90.0f;
        }
        if ((am2 = this.dL.a(j2, f2 = this.x.dn != null ? this.x.dn.floatValue() : (this.dL.b != null ? this.cj * 3.0f : this.cj * 2.0f), this.r, f3)) != null) {
            this.F(am2);
            com.corrodinggames.rts.game.n.c(am2);
            this.a(com.corrodinggames.rts.game.units.custom.af.e, am2);
        }
    }

    public void E(am am2) {
        float f2 = 0.0f;
        if (this.x.aH && this.x.dk != null) {
            f2 = this.cg + this.x.dk.floatValue();
            f2 += 90.0f;
        }
        am2.cg = 90.0f + f2;
        float f3 = 70.0f;
        if (this.x.dn != null) {
            f3 = this.x.dn.floatValue();
        }
        this.dL.a(am2, f3, this.r);
    }

    public void F(am am2) {
        am2.eo = this.eo + this.x.di;
        am2.ep = this.ep + this.x.dj;
        if (!this.x.aH) {
            float f2 = 180.0f;
            if (this.x.dk != null) {
                f2 = this.x.dk.floatValue();
            }
            float f3 = 70.0f;
            if (this.x.dn != null) {
                f3 = this.x.dn.floatValue();
            }
            float f4 = 7.0f;
            boolean bl2 = com.corrodinggames.rts.game.units.e.i.a(this, am2, this.r, f4, f2, f3, this.x.di, this.x.dj);
            if (!this.x.dm) {
                am2.eq = this.eq;
            }
            am2.eq += this.x.dl;
            if (am2 instanceof j) {
                ((j)am2).dF();
            }
            if ((this.i() || !bl2 || this.x.eU.read(this)) && this.cr()) {
                this.C(am2);
            }
        }
        this.r = !this.r;
    }

    @Override
    public com.corrodinggames.rts.game.units.custom.d_.b by() {
        com.corrodinggames.rts.gameFramework.utility.m m2 = this.dL.g();
        int n2 = m2.size();
        if (n2 == 0) {
            return com.corrodinggames.rts.game.units.custom.d_.b.a;
        }
        com.corrodinggames.rts.game.units.custom.d_.b b2 = new com.corrodinggames.rts.game.units.custom.d_.b();
        Object[] objectArray = m2.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            com.corrodinggames.rts.game.units.custom.d_.b b3;
            com.corrodinggames.rts.game.units.d_.j j2 = (com.corrodinggames.rts.game.units.d_.j)objectArray[i2];
            s s2 = this.a(j2.j);
            if (s2 == null || !(s2 instanceof g)) continue;
            g g2 = (g)s2;
            if (g2.a.ad != null) {
                b2.c += g2.a.ad.floatValue();
            }
            if (g2.a.ae != null && !(b3 = g2.a.ae).c()) {
                b2 = com.corrodinggames.rts.game.units.custom.d_.b.a(b2, b3);
            }
            if (g2.a.af == null || (b3 = g2.a.af).c()) continue;
            b2 = com.corrodinggames.rts.game.units.custom.d_.b.a(b2, b3);
        }
        return b2;
    }

    public boolean dA() {
        if (this.x.eM > 0) {
            return this.dI() > this.x.eM;
        }
        return false;
    }

    public int h(as as2) {
        return this.dL.a(as2);
    }

    public int f(boolean bl2) {
        return this.dL.a(com.corrodinggames.rts.game.units.a_.s.i, bl2, true);
    }

    @Override
    public int a(c c2, boolean bl2) {
        return this.dL.a(c2, bl2);
    }

    @Override
    public com.corrodinggames.rts.game.units.d_.j dw() {
        return this.dL.b();
    }

    @Override
    public com.corrodinggames.rts.game.units.custom.d_.b bD() {
        return this.dL.c();
    }

    public com.corrodinggames.rts.gameFramework.utility.m dx() {
        return this.dL.c;
    }

    public void dz() {
        this.dL.e = 1.0f;
    }

    public boolean dy() {
        return this.dL.a();
    }

    public int a(com.corrodinggames.rts.game.units.custom.g g2) {
        return this.dL.a(g2);
    }

    public void a(PointF pointF) {
        if (this.x.dc) {
            this.dL.b = pointF;
        }
    }

    @Override
    public float x() {
        if (!this.x.t) {
            return -1.0f;
        }
        return super.x();
    }

    @Override
    public boolean bU() {
        return this.x.u;
    }

    @Override
    public float bV() {
        if (this.bT() && !this.dL.a() && this.x.z) {
            return this.dL.e;
        }
        return super.bV();
    }

    @Override
    public float bW() {
        if (this.y.d > 0.0f && this.cB < this.y.d && this.x.v) {
            return this.cB / this.y.d;
        }
        if (this.cA > 0.0f && this.cx < this.cA && this.x.y) {
            return this.cx / this.cA;
        }
        if (this.y.d == 0.0f && this.cA == 0.0f) {
            if (this.x.em != -1 && this.cL[this.x.em].e > 0.0f) {
                return 1.0f - this.cL[this.x.em].e / this.b(this.x.em);
            }
            if (this.x.en != -1 && this.cL[this.x.en].f != 0.0f) {
                return this.cL[this.x.en].f / this.e(this.x.en);
            }
        }
        return super.bW();
    }

    @Override
    public boolean f(float f2) {
        return super.f(f2);
    }

    @Override
    public void p(float f2) {
        com.corrodinggames.rts.gameFramework.utility.m m2 = this.x.i;
        int n2 = m2.a;
        if (n2 > 0) {
            Object[] objectArray = this.x.i.a();
            for (int i2 = n2 - 1; i2 >= 0; --i2) {
                com.corrodinggames.rts.game.units.custom.b_.a a2 = (com.corrodinggames.rts.game.units.custom.b_.a)objectArray[i2];
                a2.f(this, f2);
            }
        }
        super.p(f2);
    }

    @Override
    public void e(float f2) {
        super.e(f2);
    }

    @Override
    public void ca() {
        if (this.dL.b != null) {
            com.corrodinggames.rts.gameFramework.l l2 = com.corrodinggames.rts.gameFramework.l.B();
            float f2 = (int)(this.eo - l2.cw);
            float f3 = (int)(this.ep - l2.cx);
            float f4 = (int)(this.dL.b.a - l2.cw);
            float f5 = (int)(this.dL.b.b - l2.cx);
            l2.bO.a(f2, f3, f4, f5, com.corrodinggames.rts.game.units.d_.i.y);
        }
    }

    @Override
    public void cb() {
        float f2;
        boolean bl2 = true;
        boolean bl3 = false;
        if (this.y.i > 70.0f && this.x.ep && this.x.dK == null || this.x.dK != null && this.x.dK.booleanValue()) {
            f2 = this.m();
            com.corrodinggames.rts.gameFramework.utility.y.a((am)this, f2, bl2);
            bl3 = true;
        } else if (this.x.aH && this.y.o > 50 && !this.x.ep) {
            f2 = this.y.o;
            com.corrodinggames.rts.gameFramework.utility.y.a((am)this, f2, bl2);
            bl3 = true;
        }
        if (this.x.o.size() != 0) {
            for (Object yObj : this.x.o) {
                com.corrodinggames.rts.game.units.custom.y y2 = (com.corrodinggames.rts.game.units.custom.y)yObj;
                com.corrodinggames.rts.gameFramework.utility.y.a((am)this, y2.a, bl2);
                bl3 = true;
            }
        }
        if (this.x.bF) {
            int n2 = this.bl();
            for (int i2 = 0; i2 < n2; ++i2) {
                bn bn2 = this.x.fQ[i2];
                if (bn2.ak == null || !(bn2.al > 0.0f)) continue;
                int n3 = 90;
                if (bl3) {
                    n3 = 40;
                }
                com.corrodinggames.rts.gameFramework.utility.y.a(this, bn2.al, Color.a(n3, 35, 235, 35), 1, bl2);
            }
        }
    }

    @Override
    public void d(float f2) {
        // stubbed runtime draw
    }

    @Override
    public float aM() {
        return this.x.dH;
    }

    @Override
    public Paint aN() {
        Paint paint = super.aN();
        return paint;
    }

    @Override
    public boolean aV() {
        return this.x.eF;
    }

    @Override
    public boolean bI() {
        return this.x.aH;
    }

    @Override
    public boolean q() {
        if (this.cO != null && this.cO.cm < 1.0f) {
            return true;
        }
        return this.x.aK;
    }

    private boolean H(am am2) {
        if (am2.q()) {
            return false;
        }
        if (am2 == this) {
            return false;
        }
        return am2.bI() ? this.x.aU : this.x.aV;
    }

    @Override
    public boolean a(am am2) {
        if (this.x.fo != null && !com.corrodinggames.rts.game.units.custom.g.a(this.x.fo, am2.de())) {
            return false;
        }
        return this.H(am2);
    }

    @Override
    public boolean l(am am2) {
        if (am2.g() != 0.0f && this.h(am2, true)) {
            return true;
        }
        if (this.x.fn != null && !com.corrodinggames.rts.game.units.custom.g.a(this.x.fn, am2.de())) {
            return false;
        }
        return this.H(am2);
    }

    @Override
    public void m(am am2) {
        if (this.x.bi) {
            com.corrodinggames.rts.gameFramework.ab ab2;
            au au2 = this.ar();
            if (au2 != null && (ab2 = au2.i) != null) {
                ab2.a(au2);
            }
            if (this.cG && am2 != null) {
                com.corrodinggames.rts.gameFramework.l.B().bS.k(am2);
            }
            this.ci();
        }
    }

    @Override
    public boolean al() {
        return this.x.bi;
    }

    @Override
    public boolean aj() {
        return this.x.fq;
    }

    @Override
    public boolean cu() {
        return this.x.fN;
    }

    @Override
    public boolean ak() {
        return this.x.fp;
    }

    @Override
    public boolean g(am am2, boolean bl2) {
        if (!this.h(am2, bl2)) {
            return false;
        }
        return !bl2 || !am2.c(this);
    }

    @Override
    public boolean h(am am2, boolean bl2) {
        if (!this.x.fk) {
            return false;
        }
        return this.x.fl == null || com.corrodinggames.rts.game.units.custom.g.a(this.x.fl, am2.de());
    }

    @Override
    public int cS() {
        return this.x.fm;
    }

    @Override
    public boolean bJ() {
        return this.x.fu;
    }

    @Override
    public void a(float f2, boolean bl2) {
        super.a(f2, bl2);
        if (!this.bV && this.ak()) {
            if (this.Y()) {
                if (!this.x.bW) {
                    com.corrodinggames.rts.game.units.e.b.b(f2, this);
                }
            } else if (!this.x.bS) {
                com.corrodinggames.rts.game.units.e.b.b(f2, this);
            }
        }
    }

    @Override
    public boolean o() {
        return this.x.cy;
    }

    @Override
    public boolean p() {
        return this.x.cz;
    }

    @Override
    public boolean cO() {
        return this.x.cA;
    }

    @Override
    public void f(n n2) {
        if (this.x.cE) {
            this.b(com.corrodinggames.rts.game.n.h);
            return;
        }
        if (this.x.cD && this.B.size() == 0) {
            this.b(com.corrodinggames.rts.game.n.i);
            return;
        }
        super.f(n2);
    }

    @Override
    public void B(am am2) {
        super.B(am2);
    }

    @Override
    public float g() {
        return this.x.cF;
    }

    @Override
    public int cQ() {
        return this.x.cG;
    }

    @Override
    public com.corrodinggames.rts.game.units.custom.h cR() {
        return this.x.cH;
    }

    @Override
    public void cP() {
        if (this.x.bh == 0.0f && this.g() > 0.0f) {
            com.corrodinggames.rts.game.n.b((am)this);
            this.cm = 1.0f;
            com.corrodinggames.rts.game.n.c(this);
        }
    }

    @Override
    public c cp() {
        if (this.x.eM != 0) {
            return com.corrodinggames.rts.game.units.e.i.i.N();
        }
        return super.cp();
    }

    @Override
    public float L(int n2) {
        return this.x.fQ[n2].af;
    }

    @Override
    public PointF K(int n2) {
        PointF pointF = super.K(n2);
        if (this.x.eA) {
            com.corrodinggames.rts.game.f f2;
            bn bn2 = this.x.fQ[n2];
            bh bh2 = this.x.fR[bn2.a(this)];
            if (bh2.M && this.G != null && (f2 = this.G[n2]) != null && !f2.ej) {
                pointF.a += f2.K;
                pointF.b += f2.L;
            }
        }
        return pointF;
    }

    @Override
    public float bd() {
        return this.y.d;
    }

    @Override
    public b be() {
        return this.x.ec;
    }

    @Override
    public boolean bf() {
        if (this.x.ef) {
            return false;
        }
        if (this.x.ec == com.corrodinggames.rts.game.units.b.d) {
            au au2 = this.ar();
            if (au2 != null && (au2.d() == com.corrodinggames.rts.game.units.av.h || au2.d() == com.corrodinggames.rts.game.units.av.j)) {
                return true;
            }
            return this.P == com.corrodinggames.rts.game.units.a.a;
        }
        return true;
    }

    @Override
    public boolean bX() {
        return this.v;
    }

    @Override
    public boolean bg() {
        return this.x.ei;
    }

    @Override
    public float bc() {
        return this.x.el;
    }

    @Override
    public void f(float f2, float f3) {
        super.f(f2, f3);
        this.a(com.corrodinggames.rts.game.units.custom.af.h);
        float f4 = this.cg;
        if (this.x.dE) {
            f4 = this.cL[this.x.dG].a;
        }
        this.dP = this.eo;
        this.dQ = this.ep;
        this.dR = this.eq;
        this.dS = f4;
    }

    public void du() {
        if (this.x.ax == null && this.dT == null) {
            return;
        }
        if (this.x.ax == null || this.x.ax.length == 0) {
            this.dT = null;
            return;
        }
        if (this.dT != null && this.dT.length == this.x.ax.length) {
            return;
        }
        this.dT = new com.corrodinggames.rts.game.units.custom.b_.i[this.x.ax.length];
        for (int i2 = 0; i2 < this.x.ax.length; ++i2) {
            com.corrodinggames.rts.game.units.custom.b_.i i3;
            this.dT[i2] = i3 = new com.corrodinggames.rts.game.units.custom.b_.i();
            i3.a = i2;
            i3.s = this.x.ax[i2].r;
        }
        float f2 = this.cg;
        if (this.x.dE) {
            f2 = this.cL[this.x.dG].a;
        }
        this.dP = this.eo;
        this.dQ = this.ep;
        this.dR = this.eq;
        this.dS = f2;
        this.dv();
        for (int i4 = 0; i4 < this.x.ax.length; ++i4) {
            this.dT[i4].m = true;
        }
    }

    public void dv() {
        com.corrodinggames.rts.game.units.custom.b_.h.a.b(this, 0.0f);
    }

    public void dB() {
        if (this.dT != null) {
            for (int i2 = 0; i2 < this.dT.length; ++i2) {
                this.dT[i2].n = true;
                this.dT[i2].m = true;
            }
            this.dv();
        }
    }

    @Override
    public int aT() {
        if (this.x.fV == null) {
            return -1;
        }
        return this.x.fV.e;
    }

    @Override
    public int s() {
        return this.y.n;
    }

    @Override
    public void c(boolean bl2) {
        l l2 = this.x;
        com.corrodinggames.rts.gameFramework.l l3 = com.corrodinggames.rts.gameFramework.l.B();
        if (this.cN != null || this.cO != null) {
            return;
        }
        int n2 = this.y.n;
        if (this.cm < 1.0f && l2.dh != -1) {
            n2 = l2.dh;
        }
        if (n2 > 0) {
            l3.bL.a(this.eo, this.ep, n2, this.bX, bl2);
        }
    }

    @Override
    public Rect cc() {
        return this.x.cX;
    }

    @Override
    public Rect ce() {
        return this.x.cZ;
    }

    @Override
    public Rect cd() {
        return this.x.cY;
    }

    @Override
    public boolean b(int n2, float f2) {
        bn bn2 = this.x.fQ[n2];
        if (bn2.as != 0.0f) {
            boolean bl2 = true;
            if (bn2.av != null && !bn2.av.read(this)) {
                bl2 = false;
            }
            if (bl2) {
                float f3;
                ap ap2 = this.cL[n2];
                float f4 = bn2.ar != 0.0f ? ap2.a : (!bn2.aq ? ap2.b : this.C(n2));
                ap2.k += f2;
                float f5 = f2 * bn2.au;
                if (ap2.l > 0.0f) {
                    if (ap2.l < Float.POSITIVE_INFINITY && (f3 = this.a(f5, f4 + ap2.l, n2)) == 0.0f) {
                        ap2.l = Float.POSITIVE_INFINITY;
                    }
                } else if (ap2.l > Float.NEGATIVE_INFINITY && (f3 = this.a(f5, f4 + ap2.l, n2)) == 0.0f) {
                    ap2.l = Float.NEGATIVE_INFINITY;
                }
                if (ap2.k > bn2.at) {
                    ap2.k = -com.corrodinggames.rts.gameFramework.f.a(this, 0, (int)bn2.aw);
                    f3 = bn2.as;
                    if (bn2.ax > 0.0f) {
                        f3 += com.corrodinggames.rts.gameFramework.f.b(this, 0.0f, bn2.ax, n2);
                    }
                    ap2.l = ap2.l > 0.0f ? -f3 : f3;
                }
                return false;
            }
        }
        if (bn2.ar != 0.0f) {
            this.cL[n2].a += bn2.ar * f2;
            if (this.cL[n2].a > 180.0f) {
                this.cL[n2].a -= 360.0f;
            }
            if (this.cL[n2].a < -180.0f) {
                this.cL[n2].a += 360.0f;
            }
            return false;
        }
        return bn2.aq;
    }

    @Override
    public int cw() {
        return this.x.eZ;
    }

    public ArrayList dC() {
        dU.clear();
        ArrayList arrayList = this.N();
        if (arrayList.size() != 0) {
            for (Object sObj : arrayList) {
                s s2 = (s)sObj;
                if (!(s2 instanceof g)) continue;
                g g2 = (g)s2;
                if (g2.c != com.corrodinggames.rts.game.units.custom.a_.e.c) continue;
                dU.add(g2);
            }
        }
        return dU;
    }

    @Override
    public c cm() {
        ArrayList arrayList = this.dC();
        if (arrayList.size() > 0) {
            return ((s)arrayList.get(0)).N();
        }
        return null;
    }

    @Override
    public void a(ArrayList arrayList) {
        arrayList.clear();
        ArrayList arrayList2 = this.dC();
        if (arrayList2.size() < 2) {
            return;
        }
        arrayList2.remove(0);
        for (Object sObj : arrayList2) {
            s s2 = (s)sObj;
            arrayList.add(s2.N());
        }
    }

    @Override
    public float cZ() {
        return this.x.da;
    }

    @Override
    public float da() {
        return this.x.db;
    }

    @Override
    public void bv() {
        com.corrodinggames.rts.game.n.a(this);
        this.dL.a(true);
        super.bv();
    }

    @Override
    public void dc() {
        this.eq = 170.0f;
        this.f = 1.5f;
        this.dB();
        super.dc();
    }

    @Override
    public boolean dd() {
        return this.x.cm;
    }

    @Override
    public int bp() {
        return this.x.bq;
    }

    @Override
    public void a(int n2, float f2) {
        this.cL[n2].a += f2;
        if (this.x.fU) {
            for (int i2 = 0; i2 < this.x.fQ.length; ++i2) {
                bn bn2 = this.x.fQ[i2];
                if (bn2.w != n2) continue;
                this.cL[i2].a += f2;
                this.cL[i2].a(2);
            }
        }
    }

    @Override
    public float db() {
        return super.db() + (float)this.x.dg;
    }

    @Override
    public float H(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.p;
    }

    @Override
    public float I(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.q;
    }

    @Override
    public float J(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.r;
    }

    @Override
    public float a(am am2, float f2, com.corrodinggames.rts.game.f f3) {
        return 0.0f;
    }

    @Override
    public float aU() {
        return this.x.dJ;
    }

    @Override
    public boolean ac() {
        if (!this.x.eh) {
            return false;
        }
        return super.ac();
    }

    @Override
    public boolean a(ag ag2) {
        if (ag2 == com.corrodinggames.rts.game.units.ag.a) {
            return this.x._do.a();
        }
        if (ag2 == com.corrodinggames.rts.game.units.ag.b) {
            return this.x.dp.a();
        }
        if (ag2 == com.corrodinggames.rts.game.units.ag.c) {
            return this.x.dq.a();
        }
        return false;
    }

    public void b(af af2) {
        l l2 = this.x;
        if (l2.gq.a == 0) {
            return;
        }
        Object[] objectArray = l2.gq.a();
        for (int i2 = l2.gq.a - 1; i2 >= 0; --i2) {
            ae ae2 = (ae)objectArray[i2];
            if (ae2.a != af2) continue;
            com.corrodinggames.rts.game.units.custom.j.ec.a = this.eo;
            com.corrodinggames.rts.game.units.custom.j.ec.b = this.ep;
            PointF pointF = ec;
            am am2 = null;
            this.a(ae2.b, pointF, am2, 0, 0);
        }
    }

    @Override
    public void a(af af2, am am2, com.corrodinggames.rts.game.units.custom.h h2, VariableScope variableScope) {
        l l2 = this.x;
        if (l2.gq.a == 0) {
            return;
        }
        Object[] objectArray = l2.gq.a();
        for (int i2 = l2.gq.a - 1; i2 >= 0; --i2) {
            ae ae2 = (ae)objectArray[i2];
            if (ae2.a != af2 || ae2.d != null && !com.corrodinggames.rts.game.units.custom.g.a(ae2.d, h2)) continue;
            k k2 = dX.size() > 0 ? (k)dX.b() : new k();
            k2.a = ae2;
            k2.b = this;
            k2.c = am2;
            k2.d = h2;
            k2.e = variableScope;
            dW.add(k2);
        }
    }

    public static void s(float f2) {
    }

    public static void dD() {
        if (com.corrodinggames.rts.game.units.custom.j.dW.a == 0) {
            return;
        }
        dW = new com.corrodinggames.rts.gameFramework.utility.m();
    }

    public static void a(float f2, int n2) {
        // stubbed runtime static effect
    }

    public static void dE() {
    }

    public void b(float f2, boolean bl2) {
        // stubbed runtime timer tick
    }

    public void a(float f2, r[] rArray) {
        l l2 = this.x;
        com.corrodinggames.rts.gameFramework.l l3 = com.corrodinggames.rts.gameFramework.l.B();
        boolean bl2 = false;
        for (int i2 = 0; i2 < rArray.length; ++i2) {
            String string2;
            Object object;
            r r2 = rArray[i2];
            long l4 = 0L;
            boolean bl3 = r2.a.read(this);
            if (!bl3) continue;
            if (l3.bl && l3.bn && this.cG) {
                object = null;
                if (r2.d != null) {
                    object = "" + r2.d.O();
                }
                string2 = "autoTrigger fired on: " + this.cB() + " details: " + r2.a.getDebugDetails(this);
                com.corrodinggames.rts.gameFramework.l.e(string2);
                l3.bS.i.a(string2, 2000);
            }
            com.corrodinggames.rts.game.units.custom.j.ec.a = this.eo;
            com.corrodinggames.rts.game.units.custom.j.ec.b = this.ep;
            object = ec;
            string2 = null;
            long l5 = 0L;
            this.a(r2.d, (PointF)object, (am)((Object)string2), 0, 0);
            this.w = this.x.ca;
            if (l2 == this.x) continue;
            return;
        }
    }

    @Override
    public com.corrodinggames.rts.game.units.custom.h de() {
        return this.ed;
    }

    public void a(com.corrodinggames.rts.game.units.custom.h h2, boolean bl2) {
        if (bl2) {
            this.ed = h2;
            return;
        }
        com.corrodinggames.rts.game.n.b((am)this);
        this.ed = h2;
        com.corrodinggames.rts.game.n.c(this);
    }

    public void j(boolean bl2) {
        this.a(this.x.O, bl2);
    }

    public void a(com.corrodinggames.rts.game.units.custom.h h2) {
        com.corrodinggames.rts.game.units.custom.h h3 = this.de();
        if (h3 == null || h3.b() == 0) {
            this.a(h2, false);
            return;
        }
        if (com.corrodinggames.rts.game.units.custom.g.b(h3, h2)) {
            return;
        }
        i i2 = new i(h3);
        if (i2.a(h2)) {
            this.a(i2.a(), false);
            return;
        }
    }

    public void b(com.corrodinggames.rts.game.units.custom.h h2) {
        com.corrodinggames.rts.game.units.custom.h h3 = this.de();
        if (h3 == null || h3.b() == 0) {
            return;
        }
        if (!com.corrodinggames.rts.game.units.custom.g.a(h2, h3)) {
            return;
        }
        i i2 = new i(h3);
        if (i2.b(h2)) {
            this.a(i2.a(), false);
            return;
        }
    }

    public final void dF() {
        if (this.x.fg == com.corrodinggames.rts.game.units.ao.d) {
            if (this.i()) {
                this.S(5);
            } else if (this.cr() && this.cl == 0.0f) {
                this.S(3);
            } else {
                this.S(2);
            }
        } else if (this.cl == 0.0f) {
            this.S(this.x.cI);
        } else {
            this.S(2);
        }
        this.en = 0;
    }

    @Override
    public boolean ck() {
        return this.x.gi;
    }

    public boolean f() {
        return this.x.fd.read(this);
    }

    public boolean j() {
        return true;
    }

    @Override
    public com.corrodinggames.rts.gameFramework.utility.ai D(int n2) {
        ap ap2 = this.cL[n2];
        bn bn2 = this.x.fQ[n2];
        float f2 = bn2.X;
        float f3 = bn2.Y;
        if (bn2.Z != 0.0f && ap2.m) {
            f3 += bn2.Z;
        }
        float f4 = this.E() ? this.cg : ap2.a;
        com.corrodinggames.rts.gameFramework.utility.ai ai2 = this.F(n2);
        float f5 = com.corrodinggames.rts.gameFramework.f.k(f4);
        float f6 = com.corrodinggames.rts.gameFramework.f.j(f4);
        float f7 = ai2.a;
        float f8 = ai2.b;
        float f9 = ai2.c;
        com.corrodinggames.rts.game.units.custom.j.ee.a = f7 += f5 * f2 - f6 * f3;
        com.corrodinggames.rts.game.units.custom.j.ee.b = f8 += f6 * f2 + f5 * f3;
        com.corrodinggames.rts.game.units.custom.j.ee.c = f9 + bn2.aa;
        return ee;
    }

    @Override
    public PointF E(int n2) {
        com.corrodinggames.rts.gameFramework.utility.ai ai2 = this.D(n2);
        com.corrodinggames.rts.game.units.custom.j.ef.a = ai2.a;
        com.corrodinggames.rts.game.units.custom.j.ef.b = ai2.b;
        return ef;
    }

    @Override
    public boolean cl() {
        return this.x.fJ;
    }

    @Override
    public float cn() {
        return this.x.fK;
    }

    @Override
    public void a(am am2, float f2, int n2) {
        if (this.x.dz != null) {
            this.b.a(this.x.dz, 5);
        }
        if (this.x.bS) {
            this.U = com.corrodinggames.rts.gameFramework.f.a(this.U, f2);
            if (this.U == 0.0f) {
                this.U = this.x.bT;
                if (this.x.bU != null) {
                    ap ap2 = this.cL[n2];
                    PointF pointF = this.E(n2);
                    this.x.bU.a(pointF.a, pointF.b, this.eq, ap2.a, this);
                }
                if (this.x.bV != null) {
                    this.x.bV.a(am2.eo, am2.ep, am2.eq, am2.cg, am2);
                }
            }
        } else {
            super.a(am2, f2, n2);
        }
    }

    @Override
    public void b(am am2, float f2, int n2) {
        if (this.x.dA != null) {
            this.b.a(this.x.dA, 5);
        }
        if (this.x.bW) {
            this.U = com.corrodinggames.rts.gameFramework.f.a(this.U, f2);
            if (this.U == 0.0f) {
                this.U = this.x.bX;
                if (this.x.bY != null) {
                    ap ap2 = this.cL[n2];
                    PointF pointF = this.E(n2);
                    this.x.bY.a(pointF.a, pointF.b, this.eq, ap2.a, this);
                }
                if (this.x.bZ != null) {
                    this.x.bZ.a(am2.eo, am2.ep, am2.eq, am2.cg, am2);
                }
            }
        } else {
            super.b(am2, f2, n2);
        }
    }

    @Override
    public boolean cg() {
        return this.y.m;
    }

    public boolean dG() {
        Object object;
        if (this.x.Z != null && !this.x.Z.read(this)) {
            return false;
        }
        if (!this.y.m) {
            object = com.corrodinggames.rts.gameFramework.l.B();
            if (((com.corrodinggames.rts.gameFramework.l)object).bs.c(this.bX) && !((com.corrodinggames.rts.gameFramework.l)object).bs.b()) {
                return false;
            }
        }
        return (object = this.dn()) == null || ((com.corrodinggames.rts.game.units.custom.b_.n)object).o;
    }

    @Override
    public boolean t() {
        com.corrodinggames.rts.game.units.custom.b_.n n2 = this.dn();
        if (n2 != null && n2.m) {
            return true;
        }
        return this.x.aM;
    }

    @Override
    public boolean cV() {
        com.corrodinggames.rts.game.units.custom.b_.n n2 = this.dn();
        if (n2 != null && n2.n) {
            return true;
        }
        return this.x.aN;
    }

    @Override
    public boolean d(am am2) {
        l l2 = this.x;
        if (l2.aS != null && !com.corrodinggames.rts.game.units.custom.g.a(l2.aS, am2.de())) {
            return false;
        }
        if (this.dH()) {
            return false;
        }
        return !l2.aO;
    }

    @Override
    public boolean cW() {
        return this.x.aT;
    }

    @Override
    public boolean cT() {
        if (this.x.aO) {
            return true;
        }
        return this.u() || this.cm < 1.0f && this.x.bh <= 0.0f;
    }

    @Override
    public com.corrodinggames.rts.game.units.custom.h dh() {
        return this.x.P;
    }

    @Override
    public float am() {
        return this.x.eG;
    }

    @Override
    public boolean an() {
        return super.an() || this.x.eF;
    }

    @Override
    public boolean a(com.corrodinggames.rts.gameFramework.l l2) {
        if (!l2.cO.b(this.eo, this.ep)) {
            if (!this.x.B) {
                return false;
            }
            boolean bl2 = false;
            if (this.x.C != null) {
                com.corrodinggames.rts.game.units.custom.l.a.a(this.x.C);
                com.corrodinggames.rts.game.units.custom.l.a.a((int)this.eo, (int)this.ep);
                if (l2.cQ.b(com.corrodinggames.rts.game.units.custom.l.a)) {
                    bl2 = true;
                }
            }
            if (l2.cO.b(this.eo, this.ep - this.eq)) {
                bl2 = true;
            }
            if (!bl2) {
                return false;
            }
        }
        if (this.cN != null) {
            return false;
        }
        if (this.cP != null && this.cP.I) {
            return false;
        }
        if (!this.d(l2.bs)) {
            return false;
        }
        return this.dG();
    }

    public y a(com.corrodinggames.rts.game.units.custom.b_.n n2) {
        y y2 = com.corrodinggames.rts.game.units.custom.b_.m.a(this, n2);
        return y2;
    }

    @Override
    public com.corrodinggames.rts.game.units.custom.b_.n a(short s2) {
        com.corrodinggames.rts.game.units.custom.b_.n n2 = com.corrodinggames.rts.game.units.custom.b_.m.a(this, s2);
        return n2;
    }

    @Override
    public boolean a(y y2, com.corrodinggames.rts.game.units.custom.b_.n n2) {
        if (y2 == this) {
            return false;
        }
        if (n2 == null) {
            com.corrodinggames.rts.gameFramework.l.b("attachRequest: No attachedSlotData");
            return false;
        }
        y y3 = com.corrodinggames.rts.game.units.custom.b_.m.a(this, n2);
        if (y3 != null) {
            com.corrodinggames.rts.gameFramework.l.b("attachRequest: a unit is already in slot (parent:" + this.cB() + " slot:" + n2.b() + " existing:" + y3.cC() + ")");
            return false;
        }
        com.corrodinggames.rts.gameFramework.l l2 = com.corrodinggames.rts.gameFramework.l.B();
        com.corrodinggames.rts.game.units.custom.b_.m.a(this, n2, y2);
        y2.cO = this;
        y2.cP = n2;
        y2.cQ = l2.by;
        y2.bT = false;
        return true;
    }

    @Override
    public boolean b(y y2) {
        if (y2.cO != this) {
            com.corrodinggames.rts.gameFramework.l.b("deattachRequest: unit is not attached");
            return false;
        }
        com.corrodinggames.rts.game.units.custom.b_.n n2 = y2.cP;
        if (n2 == null) {
            com.corrodinggames.rts.gameFramework.l.b("deattachRequest: unit has no attachedSlotData");
            return false;
        }
        y y3 = com.corrodinggames.rts.game.units.custom.b_.m.a(this, n2);
        if (y3 == null) {
            com.corrodinggames.rts.gameFramework.l.b("deattachRequest: Failed, no unit in slot");
            com.corrodinggames.rts.gameFramework.l.g("deattachRequest");
            return false;
        }
        if (y2 != y3) {
            String string2 = "null";
            if (y3 != null) {
                string2 = y3.cB();
            }
            com.corrodinggames.rts.gameFramework.l.b("deattachRequest: unit and slot don't match - requested:" + y2.cB() + " current:" + string2);
            return false;
        }
        if (this.B.remove(y2)) {
            this.D(y2);
        }
        com.corrodinggames.rts.game.units.custom.b_.m.a(this, n2, null);
        y2.cO = null;
        y2.cP = null;
        y2.f_();
        this.a(com.corrodinggames.rts.game.units.custom.af.r, this);
        return true;
    }

    public boolean dH() {
        com.corrodinggames.rts.game.units.custom.b_.n n2 = this.dn();
        return n2 != null && !n2.l;
    }

    @Override
    public boolean J() {
        if (this.dH()) {
            return true;
        }
        return this.x.aP;
    }

    @Override
    public void di() {
        l l2 = this.x;
        if (!l2.cv.c()) {
            l2.cv.a(this);
        }
        if (!l2.cw.c() && this.cm >= 1.0f) {
            l2.cw.a(this);
        }
        super.di();
    }

    @Override
    public void dj() {
        l l2 = this.x;
        if (!l2.cv.c()) {
            l2.cv.h(this);
        }
        if (!l2.cw.c() && this.cm >= 1.0f) {
            l2.cw.h(this);
        }
        super.dj();
    }

    @Override
    public void a(au au2) {
        av av2;
        this.a(com.corrodinggames.rts.game.units.custom.af.j);
        com.corrodinggames.rts.game.units.custom.b_.n n2 = this.dn();
        if (n2 != null && n2.H && ((av2 = au2.d()) == com.corrodinggames.rts.game.units.av.h || av2 == com.corrodinggames.rts.game.units.av.a)) {
            this.bx();
        }
    }

    @Override
    public boolean c_() {
        l l2 = this.x;
        if (!l2.aR) {
            com.corrodinggames.rts.gameFramework.l l3 = com.corrodinggames.rts.gameFramework.l.B();
            if (l3.bs.c(this.bX)) {
                return false;
            }
        }
        return l2.aQ;
    }

    @Override
    public boolean dk() {
        return this.x.aa;
    }

    @Override
    public boolean dl() {
        return this.x.eK;
    }

    @Override
    public boolean dm() {
        return this.x.eL;
    }

    public boolean G(am am2) {
        int n2 = this.dI();
        int n3 = am2.cw();
        if (this.x.eO) {
            n3 = 1;
        }
        return n2 + n3 <= this.x.eM;
    }

    public int dI() {
        int n2 = 0;
        if (this.x.eO) {
            n2 += this.B.size();
        } else if (this.B.a > 0) {
            for (am am2 : this.B) {
                n2 += am2.cw();
            }
        }
        return n2;
    }

    @Override
    public void e(n n2) {
        if (this.bX == n2) {
            return;
        }
        super.e(n2);
        if (this.B != null && !this.x.eX) {
            for (am am2 : this.B) {
                am2.e(n2);
            }
        }
        if (this.C != null) {
            for (am am2 : this.C) {
                com.corrodinggames.rts.game.units.custom.b_.n n3;
                if (am2 == null || (n3 = am2.dn()) == null || n3.z) continue;
                am2.e(n2);
            }
        }
        this.a(com.corrodinggames.rts.game.units.custom.af.k);
    }

    @Override
    public com.corrodinggames.rts.game.units.custom.d_.b cN() {
        return this.x.ci;
    }

    @Override
    public void ch() {
        if (this.x.bs) {
            if (this.cu <= -1.0f) {
                this.cu = -1.0f;
            }
            return;
        }
        super.ch();
    }

    @Override
    public com.corrodinggames.rts.gameFramework.utility.m bz() {
        return this.B;
    }

    @Override
    public com.corrodinggames.rts.gameFramework.utility.m e(boolean bl2) {
        this.eg.clear();
        if (this.x.aA.a > 0) {
            com.corrodinggames.rts.game.units.custom.b_.m.a(this, this.eg, bl2);
        }
        if (this.eg.a > 0) {
            return this.eg;
        }
        return null;
    }

    @Override
    public float _do() {
        return this.x.de;
    }

    @Override
    public boolean dp() {
        return this.x.A;
    }

    public void dJ() {
        if (this.y.a) {
            this.y = this.y.b();
        }
    }

    @Override
    public /* synthetic */ as r() {
        return this.dt();
    }

    static {
        dU = new ArrayList();
        dV = new com.corrodinggames.rts.gameFramework.utility.m();
        dW = new com.corrodinggames.rts.gameFramework.utility.m();
        dX = new com.corrodinggames.rts.gameFramework.utility.m();
        for (int i2 = 0; i2 < 10; ++i2) {
            dX.add(new k());
        }
        dY = true;
        dZ = new HashMap();
        ea = 0;
        eb = "";
        ec = new PointF();
        ee = new com.corrodinggames.rts.gameFramework.utility.ai();
        ef = new PointF();
    }
}

