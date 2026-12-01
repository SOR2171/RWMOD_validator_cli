/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import android.graphics.PointF;
import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.a_.c;
import com.corrodinggames.rts.game.units.a_.s;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.game.units.ap;
import com.corrodinggames.rts.game.units.as;
import com.corrodinggames.rts.game.units.b;
import com.corrodinggames.rts.game.units.custom.a_.a;
import com.corrodinggames.rts.game.units.custom.a_.d;
import com.corrodinggames.rts.game.units.custom.a_.e;
import com.corrodinggames.rts.game.units.custom.a_.g;
import com.corrodinggames.rts.game.units.custom.ae;
import com.corrodinggames.rts.game.units.custom.af;
import com.corrodinggames.rts.game.units.custom.at;
import com.corrodinggames.rts.game.units.custom.b_.h;
import com.corrodinggames.rts.game.units.custom.bh;
import com.corrodinggames.rts.game.units.custom.bn;
import com.corrodinggames.rts.game.units.custom.e_.f;
import com.corrodinggames.rts.game.units.custom.k;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.m;
import com.corrodinggames.rts.game.units.custom.r;
import com.corrodinggames.rts.game.units.w;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.j_.ad;
import java.util.ArrayList;
import java.util.HashMap;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public strictfp class j
extends w {
    public int a;
    public final com.corrodinggames.rts.game.units.custom.e b = new com.corrodinggames.rts.game.units.custom.e(this);
    float c = 1.0f;
    public float f;
    boolean g;
    public boolean h = true;
    public boolean i = true;
    float j = 1.0f;
    boolean k = false;
    boolean n;
    public boolean p = true;
    public float u;
    public boolean v;
    public l x;
    public com.corrodinggames.rts.game.units.custom.as y;
    public l z;
    public final com.corrodinggames.rts.gameFramework.utility.m<am> B = new com.corrodinggames.rts.gameFramework.utility.m<am>();
    public com.corrodinggames.rts.gameFramework.utility.m<am> C = null;
    public float D;
    PointF[] E = null;
    PointF[] F = null;
    static final PointF H = new PointF();
    static final PointF I = new PointF();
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

















    public l dt() {
        return this.x;
    }





    @Override
    public boolean i() {
        if (this.x.fh == com.corrodinggames.rts.game.units.ao.d) {
            return this.eq >= 4.0f;
        }
        return false;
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



    public com.corrodinggames.rts.game.f a(am am2, float f2, float f3, int n2, bh bh2, int n3) {
        return null;
    }

    @Override
    public float m() {
        return this.y.i;
    }











    @Override
    public float z() {
        return this.y.j * this.j;
    }


















    @Override
    public boolean bi() {
        return this.x.dX;
    }








    @Override
    public boolean E() {
        return this.x.ey;
    }




    @Override
    public float B(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.j;
    }




    @Override
    public float b(int n2) {
        bn bn2 = this.x.fQ[n2];
        return bn2.m * this.y.e;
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
    public int bl() {
        if (this.x == null) {
            return 1;
        }
        return this.x.fQ.length;
    }


    @Override
    public com.corrodinggames.rts.gameFramework.utility.ai F(int n2) {
        return this.a(n2, false);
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
    public s a(c c2) {
        l l2 = this.z != null ? this.z : this.x;
        return l2.a(c2);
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










    public int a(com.corrodinggames.rts.game.units.custom.g g2) {
        return this.dL.a(g2);
    }















    @Override
    public boolean bI() {
        return this.x.aH;
    }



























    @Override
    public float bd() {
        return this.y.d;
    }



    @Override
    public boolean bX() {
        return this.v;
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
    public com.corrodinggames.rts.gameFramework.utility.m bz() {
        return this.B;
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

