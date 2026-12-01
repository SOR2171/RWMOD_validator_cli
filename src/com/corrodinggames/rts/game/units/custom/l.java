/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom;

import android.graphics.Rect;
import com.corrodinggames.rts.game.units.a_.c;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.as;
import com.corrodinggames.rts.game.units.at;
import com.corrodinggames.rts.game.units.b;
import com.corrodinggames.rts.game.units.custom.a_.g;
import com.corrodinggames.rts.game.units.custom.aa;
import com.corrodinggames.rts.game.units.custom.ad;
import com.corrodinggames.rts.game.units.custom.ag;
import com.corrodinggames.rts.game.units.custom.ay;
import com.corrodinggames.rts.game.units.custom.az;
import com.corrodinggames.rts.game.units.custom.ba;
import com.corrodinggames.rts.game.units.custom.bb;
import com.corrodinggames.rts.game.units.custom.be;
import com.corrodinggames.rts.game.units.custom.bh;
import com.corrodinggames.rts.game.units.custom.bl;
import com.corrodinggames.rts.game.units.custom.bn;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.bp;
import com.corrodinggames.rts.game.units.custom.e_.a;
import com.corrodinggames.rts.game.units.custom.e_.d;
import com.corrodinggames.rts.game.units.custom.e_.f;
import com.corrodinggames.rts.game.units.custom.h;
import com.corrodinggames.rts.game.units.custom.j;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$CachedWriter;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableMapping;
import com.corrodinggames.rts.game.units.custom.m;
import com.corrodinggames.rts.game.units.custom.n;
import com.corrodinggames.rts.game.units.custom.o;
import com.corrodinggames.rts.game.units.custom.r;
import com.corrodinggames.rts.game.units.custom.s;
import com.corrodinggames.rts.game.units.custom.t;
import com.corrodinggames.rts.game.units.custom.u;
import com.corrodinggames.rts.game.units.custom.v;
import com.corrodinggames.rts.game.units.custom.x;
import com.corrodinggames.rts.game.units.custom.z;
import com.corrodinggames.rts.game.units.e.i;
import com.corrodinggames.rts.gameFramework.m.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public strictfp final class l
implements as {
    public static final Rect a = new Rect();
    public static l b;
    public static final ArrayList<l> c;
    public static ArrayList<l> d;
    public static ArrayList<l> e;
    public static final HashMap<as, l> f;
    public static ArrayList<l> g;
    public final com.corrodinggames.rts.gameFramework.utility.m<com.corrodinggames.rts.game.units.custom.b_.a> h = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public final com.corrodinggames.rts.gameFramework.utility.m<com.corrodinggames.rts.game.units.custom.b_.a> i = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public final com.corrodinggames.rts.gameFramework.utility.m<d> j = new com.corrodinggames.rts.gameFramework.utility.m<>();
    final com.corrodinggames.rts.gameFramework.utility.m<aa> k = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public final com.corrodinggames.rts.gameFramework.utility.m<com.corrodinggames.rts.game.units.custom.c_.a> l = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public final com.corrodinggames.rts.gameFramework.utility.m m = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m n = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m o = new com.corrodinggames.rts.gameFramework.utility.m();
    final com.corrodinggames.rts.gameFramework.utility.m<v> p = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public final com.corrodinggames.rts.gameFramework.utility.m<com.corrodinggames.rts.game.units.custom.b_.d> q = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public final VariableScope$VariableMapping r = new VariableScope$VariableMapping();
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public boolean A = true;
    public boolean B;
    public Rect C;
    public String D;
    public String E;
    public String F;
    public boolean G = true;
    public int H;
    public com.corrodinggames.rts.gameFramework.i.b J;
    public String K;
    public String L;
    public String M;
    public com.corrodinggames.rts.gameFramework.utility.m<String> N = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public h O;
    public String Q;
    public int R;
    public int S;
    public ad T;
    public int U = 1;
    public int V = Integer.MAX_VALUE;
    public int W = -1;
    public int X = -1;
    public int Y;
    public LogicBoolean Z;
    public boolean aa;
    public boolean ab;
    public com.corrodinggames.rts.game.o ac;
    public e ad = null;
    public boolean ae = true;
    public int af;
    public int ag;
    public int ah;
    public int ai;
    public float aj;
    public boolean ak;
    public e al = null;
    public boolean am;
    public e an = null;
    public e ao = null;
    public e ap = null;
    public boolean aq;
    public e[] ar = new e[10];
    public e[] as;
    public e[] at = null;
    public e au = null;
    public boolean av = false;
    public e aw;
    public ba[] ax = null;
    public boolean ay = false;
    public boolean az = false;
    public final com.corrodinggames.rts.gameFramework.utility.m<com.corrodinggames.rts.game.units.custom.b_.n> aA = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public boolean aB;
    public bb aC;
    public bb aD;
    public String aE;
    public boolean aF;
    public float aG = 1.0f;
    public boolean aH;
    public boolean aI;
    public boolean aJ;
    public boolean aK;
    public float aL;
    public boolean aM;
    public boolean aN;
    public boolean aO;
    public boolean aP;
    public boolean aQ;
    public boolean aR;
    public h aS;
    public boolean aT;
    public boolean aU;
    public boolean aV;
    public boolean aW;
    public int aX = -1;
    public boolean aY;
    public int aZ = -1;
    public boolean ba;
    public float bb;
    public float bc;
    public float bd = 1.0f;
    public float be;
    public float bf;
    public boolean bg;
    public float bh;
    public boolean bi;
    public boolean bj;
    public boolean bk;
    public boolean bl;
    public int bm;
    public boolean bn;
    public float bo;
    public float bp;
    public int bq;
    public boolean br;
    public boolean bs;
    public com.corrodinggames.rts.game.units.ab bt;
    public boolean bu;
    public boolean bv;
    public z bw;
    public z bx;
    public z by;
    public bl bz;
    public int bA = -1;
    public int bB = -1;
    public bp bC;
    public boolean bD;
    public boolean bE;
    public boolean bF;
    public boolean bG;
    public float bH = 1.0f;
    public float bI = 1.0f;
    boolean bJ;
    boolean bK;
    boolean bL;
    boolean bM;
    boolean bN;
    z bO;
    z bP;
    boolean bQ;
    float bR;
    boolean bS;
    float bT;
    z bU;
    z bV;
    boolean bW;
    float bX;
    z bY;
    z bZ;
    public float ca = 60.0f;
    public s cb = com.corrodinggames.rts.game.units.custom.s.a;
    public boolean cd;
    public boolean ce;
    public boolean cf;
    public boolean cg;
    public com.corrodinggames.rts.game.units.custom.d_.b ch;
    public com.corrodinggames.rts.game.units.custom.d_.b ci;
    public com.corrodinggames.rts.game.units.custom.d_.b cj;
    public float ck = 0.001f;
    public int cl;
    public boolean cm;
    public boolean cn;
    public com.corrodinggames.rts.game.units.custom.d_.b co = com.corrodinggames.rts.game.units.custom.d_.b.a;
    public f cp = com.corrodinggames.rts.game.units.custom.e_.f.a;
    public f cq = com.corrodinggames.rts.game.units.custom.e_.f.a;
    public int cr;
    public float cs;
    public VariableScope$CachedWriter ct = null;
    public float cu = 1.0f;
    public com.corrodinggames.rts.game.units.custom.d_.b cv = com.corrodinggames.rts.game.units.custom.d_.b.a;
    public com.corrodinggames.rts.game.units.custom.d_.b cw = com.corrodinggames.rts.game.units.custom.d_.b.a;
    public LogicBoolean cx;
    public boolean cy;
    public boolean cz;
    public boolean cA;
    public boolean cB;
    public boolean cC;
    public boolean cD;
    public boolean cE;
    public float cF;
    public int cG;
    public h cH;
    public int cI = -2;
    public float cJ;
    public float cK;
    public com.corrodinggames.rts.game.units.custom.as cL = new com.corrodinggames.rts.game.units.custom.as(true);
    public boolean cM;
    public float cN;
    public boolean cO;
    public float cP;
    public float cQ;
    public boolean cR;
    public float cS;
    public bb cT;
    public boolean cU;
    public float cV;
    public int cW;
    public Rect cX = new Rect();
    public Rect cY = new Rect();
    public Rect cZ = new Rect();
    public float da;
    public float db;
    public boolean dc;
    public int dd;
    public float de;
    public int df;
    public int dg;
    public int dh;
    public float di;
    public float dj;
    public Float dk;
    public float dl;
    public boolean dm;
    public Float dn;
    public bl _do;
    public bl dp;
    public bl dq;
    com.corrodinggames.rts.gameFramework.utility.m<com.corrodinggames.rts.game.units.custom.f> dr = new com.corrodinggames.rts.gameFramework.utility.m<>();
    com.corrodinggames.rts.game.units.custom.f ds = new com.corrodinggames.rts.game.units.custom.f("moving");
    com.corrodinggames.rts.game.units.custom.f dt = new com.corrodinggames.rts.game.units.custom.f("idle");
    com.corrodinggames.rts.game.units.custom.f du = new com.corrodinggames.rts.game.units.custom.f("attack");
    com.corrodinggames.rts.game.units.custom.f dv;
    com.corrodinggames.rts.game.units.custom.f dw;
    com.corrodinggames.rts.game.units.custom.f dx;
    com.corrodinggames.rts.game.units.custom.f dy;
    com.corrodinggames.rts.game.units.custom.f dz;
    com.corrodinggames.rts.game.units.custom.f dA;
    public boolean dB;
    public boolean dC;
    public boolean dD;
    public boolean dE;
    public bn dF;
    public int dG;
    public float dH;
    m dI;
    public float dJ;
    public Boolean dK;
    public boolean dL;
    public float dM;
    public float dN;
    public float dO;
    public boolean dP;
    public boolean dQ;
    public boolean dR;
    public float dS = 0.0f;
    public float dT;
    public float dU = -1.0f;
    public float dV = 0.03f;
    public float dW = 0.06f;
    public boolean dX;
    public boolean dY;
    public int dZ;
    public float ea;
    public float eb;
    public b ec;
    public float ed;
    public float ee;
    public boolean ef;
    public boolean eg;
    public boolean eh;
    public boolean ei;
    public float ej;
    public float ek;
    public float el;
    public int em = -1;
    public int en = -1;
    public float eo;
    public boolean ep;
    public LogicBoolean eq;
    public LogicBoolean er;
    public LogicBoolean es;
    public LogicBoolean et;
    public boolean eu;
    public h ev;
    public h ew;
    public boolean ex;
    public boolean ey;
    public float ez;
    public boolean eA;
    public int eB;
    public boolean eC;
    public boolean eD;
    public boolean eE;
    public boolean eF;
    public float eG;
    public boolean eH;
    public boolean eI;
    public boolean eJ = false;
    public boolean eK = false;
    public boolean eL = false;
    public int eM = 0;
    public float eN;
    public boolean eO;
    public h eP;
    public com.corrodinggames.rts.gameFramework.utility.m eQ = new com.corrodinggames.rts.gameFramework.utility.m();
    public boolean eR;
    public boolean eS;
    public boolean eT;
    public LogicBoolean eU;
    public LogicBoolean eV;
    public LogicBoolean eW;
    public boolean eX;
    public float eY;
    public int eZ = 1;
    public static LogicBoolean fa;
    public static LogicBoolean fb;
    public LogicBoolean fc;
    public LogicBoolean fd;
    public boolean fe = true;
    public be ff;
    public ao fg;
    public ao fh;
    public boolean fi;
    public boolean fj;
    public boolean fk;
    public h fl;
    public int fm;
    public h fn;
    public h fo;
    public boolean fp;
    public boolean fq;
    public boolean fr;
    public boolean fs;
    public boolean ft;
    public boolean fu;
    public h fv;
    public boolean fw;
    public int fx;
    public int fy;
    public float fz;
    public int fA;
    public float fB;
    public float fC;
    public float fD;
    public int fE;
    public int fF;
    public boolean fG;
    public h fH;
    public String fI;
    public boolean fJ;
    public float fK = -1.0f;
    public com.corrodinggames.rts.gameFramework.utility.m<as> fL = new com.corrodinggames.rts.gameFramework.utility.m<>();
    public boolean fM;
    public boolean fN;
    public h fO;
    public boolean fP;
    public bn[] fQ = null;
    public bh[] fR;
    ArrayList<bn> fS = new ArrayList<>();
    ArrayList<bh> fT = new ArrayList<>();
    boolean fU = false;
    bn fV = null;
    com.corrodinggames.rts.gameFramework.utility.m fW = new com.corrodinggames.rts.gameFramework.utility.m();
    boolean fX;
    r[] fY;
    r[] fZ;
    r[] ga;
    com.corrodinggames.rts.gameFramework.utility.m gb = new com.corrodinggames.rts.gameFramework.utility.m();
    ArrayList gc = new ArrayList();
    ArrayList<ay> gd = new ArrayList<>();
    static final ay[] ge;
    static final ay[] gf;
    ArrayList<p> gg = new ArrayList<>();
    ArrayList<com.corrodinggames.rts.game.units.custom.a_.d> gh = new ArrayList<>();
    public boolean gi;
    int gj = -1;
    String gk;
    HashMap gm;
    at[] gn;
    com.corrodinggames.rts.game.units.a_.z go = new com.corrodinggames.rts.game.units.a_.z(this);
    com.corrodinggames.rts.gameFramework.utility.m<u> gp = new com.corrodinggames.rts.gameFramework.utility.m<>();
    com.corrodinggames.rts.gameFramework.utility.m gq = new com.corrodinggames.rts.gameFramework.utility.m();
    public boolean gr;
    public boolean gs;
    public com.corrodinggames.rts.gameFramework.utility.m<String> gt = new com.corrodinggames.rts.gameFramework.utility.m<>();

    public String b() {
        String string2 = this.D;
        if (this.J != null) {
            String string3 = this.J.q;
            if (string2.startsWith(string3)) {
                if ((string2 = string2.substring(string3.length())).startsWith("/")) {
                    string2 = string2.substring(1);
                }
                if (string2.startsWith("\\")) {
                    string2 = string2.substring(1);
                }
            }
            string2 = string2 + " (in mod " + this.J.a() + ")";
        }
        return string2;
    }

    public o a(String string2, o o2) {
        if (string2 != null) {
            o o3 = new o(this);
            o3.a = string2;
            o3.a();
            return o3;
        }
        if (o2 != null) {
            o o4 = new o(this);
            o4.a = o2.a;
            o4.a();
            return o4;
        }
        return null;
    }

    com.corrodinggames.rts.game.units.custom.f a(n n2, com.corrodinggames.rts.game.units.custom.f f2, boolean bl2) throws bo {
        com.corrodinggames.rts.game.units.custom.f f3 = this.a(n2);
        if (f3 != null) {
            if (bl2 && f2 != null && f2.a()) {
                throw new bo("Cannot define animation " + n2.name() + " on graphics and with onAction at same time");
            }
            return f3;
        }
        return f2;
    }

    public static String a(String string2) {
        string2 = string2.toLowerCase(Locale.ROOT);
        if ((string2 = string2.trim()).startsWith("arm_")) {
            string2 = "arm" + string2.substring("arm_".length());
        }
        if (string2.startsWith("leg_")) {
            string2 = "leg" + string2.substring("leg_".length());
        }
        return string2;
    }

    public int b(String string2) {
        string2 = com.corrodinggames.rts.game.units.custom.l.a(string2);
        com.corrodinggames.rts.gameFramework.l.e("name:" + string2);
        for (int i2 = 0; i2 < this.ax.length; ++i2) {
            com.corrodinggames.rts.gameFramework.l.e("checking:" + this.ax[i2].b);
            if (!string2.equals(this.ax[i2].b)) continue;
            com.corrodinggames.rts.gameFramework.l.e("got");
            return i2;
        }
        return -1;
    }

    com.corrodinggames.rts.game.units.custom.f a(n n2) {
        for (com.corrodinggames.rts.game.units.custom.f f2 : this.dr) {
            if (!f2.a(n2)) continue;
            return f2;
        }
        return null;
    }

    public void a(t t2) {
        this.gb.add(t2);
    }

    public z a(String string2, z z2) throws bo {
        if (string2 == null && z2 != null) {
            return z2;
        }
        z z3 = new z(this, string2, null);
        z3.c();
        return z3;
    }

    public z c(String string2) {
        z z2 = new z(this, string2, null);
        return z2;
    }

    public ay d(String string2) throws bo {
        boolean bl2 = false;
        boolean bl3 = false;
        String string3 = string2.toUpperCase();
        if (string3.startsWith("CUSTOM:")) {
            string2 = string2.substring("CUSTOM:".length());
            string2 = string2.trim();
            bl2 = true;
        }
        if (string3.startsWith("CUSTOM|")) {
            string2 = string2.substring("CUSTOM|".length());
            string2 = string2.trim();
            bl2 = true;
        }
        if (string3.startsWith("BUILTIN:") || string3.startsWith("BUILTIN|")) {
            string2 = string2.substring("BUILTIN:".length());
            string2 = string2.trim();
            bl3 = true;
        }
        if (bl2) {
            for (ay ay2 : this.gd) {
                if (!string2.equalsIgnoreCase(ay2.name)) continue;
                return ay2;
            }
            throw new bo("Failed to find custom effect with the name:" + string2);
        }
        if (string2.contains(":")) {
            throw new bo("Unknown effect format:" + string2 + " expected built-in effect or CUSTOM:");
        }
        if (string2.contains("|")) {
            throw new bo("Unknown effect format:" + string2 + " expected built-in effect or CUSTOM|");
        }
        if (!bl3) {
            for (ay ay3 : this.gd) {
                if (!string2.equalsIgnoreCase(ay3.name)) continue;
                return ay3;
            }
        }
        if ("small".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.a);
        }
        if ("medium".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.b);
        }
        if ("large".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.c);
        }
        if ("smoke".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.d);
        }
        if ("shockwave".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.e);
        }
        if ("largeExplosion".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.f);
        }
        if ("smallExplosion".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.g);
        }
        if ("resourcePoolSmoke".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.h);
        }
        if ("none".equalsIgnoreCase(string2)) {
            return new ay(com.corrodinggames.rts.game.units.custom.az.i);
        }
        throw new bo("Failed to find built-in or custom effect with the name:" + string2);
    }



    @Override
    public int c() {
        return this.ch.a();
    }





    @Override
    public int g() {
        return this.cl;
    }

    @Override
    public am a() {
        return com.corrodinggames.rts.game.units.custom.l.a(false, this);
    }


    @Override
    public String e() {
        if (this.gj != com.corrodinggames.rts.gameFramework.h.a.c || this.gk == null) {
            this.gj = com.corrodinggames.rts.gameFramework.h.a.c;
            String string2 = this.aC != null ? this.aC.b() : this.M;
            String string3 = this.M;
            if (this.aE != null) {
                string3 = this.aE;
            }
            this.gk = com.corrodinggames.rts.gameFramework.h.a.a("units." + string3 + ".name", string2, new Object[0]);
        }
        return this.gk;
    }


    @Override
    public boolean j() {
        return this.aH;
    }




    public boolean l() {
        return this.fp;
    }




    public void a(ArrayList arrayList, int n2) {
        if (this.eM != 0 && this.eT) {
            arrayList.add(com.corrodinggames.rts.game.units.e.i.i);
            arrayList.add(com.corrodinggames.rts.game.units.e.i.j);
        }
    }

    @Override
    public void h() {
        this.gm = null;
        this.gn = new at[3];
        for (int i2 = 1; i2 <= 3; ++i2) {
            at at2 = new at();
            this.a(at2.a, i2);
            this.gn[i2 - 1] = at2;
        }
    }

    @Override
    public ArrayList<com.corrodinggames.rts.game.units.a_.s> a(int n2) {
        if (this.gn == null) {
            com.corrodinggames.rts.gameFramework.l l2 = com.corrodinggames.rts.gameFramework.l.B();
            boolean bl2 = d.contains(this);
            throw new RuntimeException("specialActionLists==null for:" + this.M + " t:" + n2 + " networked:" + l2.N() + " replay:" + l2.cb.j() + " sandbox:" + l2.bv + " active: " + bl2);
        }
        return this.gn[n2 - 1].a;
    }

    public void r() {
        ArrayList<com.corrodinggames.rts.game.units.a_.s> arrayList = this.a(this.cl);
        if (arrayList.size() > 4) {
            this.gm = new HashMap();
            int n2 = arrayList.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                com.corrodinggames.rts.game.units.a_.s s2 = arrayList.get(i2);
                if (this.gm.get(s2.N()) != null) continue;
                this.gm.put(s2.N(), s2);
            }
        }
    }

    public com.corrodinggames.rts.game.units.a_.s a(c c2) {
        if (this.gm != null) {
            return (com.corrodinggames.rts.game.units.a_.s)this.gm.get(c2);
        }
        ArrayList arrayList = this.a(this.cl);
        int n2 = arrayList.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            com.corrodinggames.rts.game.units.a_.s s2 = (com.corrodinggames.rts.game.units.a_.s)arrayList.get(i2);
            if (!s2.d(c2)) continue;
            return s2;
        }
        return null;
    }

    @Override
    public String i() {
        return this.M;
    }

    @Override
    public String v() {
        return this.M;
    }



    public v a(String string2, String string3, String string4) {
        if (string2 == null) {
            return null;
        }
        v v2 = new v();
        v2.a = string3;
        v2.b = string4;
        v2.c = string2;
        this.p.add(v2);
        return v2;
    }

    public x b(String string2, String string3, String string4) {
        x x2 = new x();
        x2.a = string3;
        x2.b = string4;
        x2.c = "(known unit:)" + this.i();
        x2.d = this;
        x2.e = true;
        x2.g = string2;
        this.p.add(x2);
        return x2;
    }

    public u c(String string2, String string3, String string4) {
        if (string2 == null || string2.trim().equals("")) {
            return null;
        }
        u u2 = new u();
        u2.c = string3;
        u2.d = string4;
        for (String string5 : com.corrodinggames.rts.gameFramework.f.c(string2, ',')) {
            string5 = string5.trim();
            u2.a.add(string5);
        }
        this.gp.add(u2);
        return u2;
    }

    public static v a(as as2) {
        if (as2 == null) {
            return null;
        }
        v v2 = new v();
        v2.a = "known";
        v2.d = as2;
        v2.e = true;
        return v2;
    }




    public bn e(String string2) {
        for (bn bn2 : this.fS) {
            if (!bn2.a.equalsIgnoreCase(string2)) continue;
            return bn2;
        }
        return null;
    }

    public bh f(String string2) {
        for (bh bh2 : this.fT) {
            if (!bh2.bh.equalsIgnoreCase(string2)) continue;
            return bh2;
        }
        return null;
    }

    public com.corrodinggames.rts.game.units.custom.a_.d g(String string2) {
        for (com.corrodinggames.rts.game.units.custom.a_.d d2 : this.gh) {
            if (d2.c == null || !d2.c.equalsIgnoreCase(string2)) continue;
            return d2;
        }
        return null;
    }

    public com.corrodinggames.rts.game.units.a_.s h(String string2) {
        ArrayList<com.corrodinggames.rts.game.units.a_.s> arrayList = this.a(this.cl);
        for (com.corrodinggames.rts.game.units.a_.s s2 : arrayList) {
            if (!(s2 instanceof g)) continue;
            g g2 = (g)s2;
            if (!g2.a.c.equalsIgnoreCase(string2)) continue;
            return g2;
        }
        return null;
    }

    public void a(com.corrodinggames.rts.game.units.custom.b_.a a2) {
        if (!this.h.contains(a2)) {
            this.h.add(a2);
        }
    }

    public void b(com.corrodinggames.rts.game.units.custom.b_.a a2) {
        if (!this.i.contains(a2)) {
            this.i.add(a2);
        }
    }

    public void a(com.corrodinggames.rts.game.units.custom.d_.b b2) {
        if (b2 != null && b2.b != 0) {
            if (this.gs) {
                com.corrodinggames.rts.gameFramework.l.g("usesCreditResources:" + b2);
            }
            this.gr = true;
        }
    }

    public com.corrodinggames.rts.game.units.custom.b_.n i(String string2) {
        for (com.corrodinggames.rts.game.units.custom.b_.n n2 : this.aA) {
            if (!n2.b().equalsIgnoreCase(string2)) continue;
            return n2;
        }
        return null;
    }

    public a j(String string2) {
        a a2 = com.corrodinggames.rts.game.units.custom.e_.a.a(string2);
        if (a2 != null) {
            return a2;
        }
        return this.k(string2);
    }

    public a k(String string2) {
        for (d d2 : this.j) {
            if (!d2.a.equalsIgnoreCase(string2)) continue;
            return d2.b;
        }
        return null;
    }

    public d a(a a2) {
        for (d d2 : this.j) {
            if (d2.b != a2) continue;
            return d2;
        }
        return null;
    }

    public com.corrodinggames.rts.game.units.custom.c_.a a(com.corrodinggames.rts.game.units.custom.g g2) {
        for (com.corrodinggames.rts.game.units.custom.c_.a a2 : this.l) {
            if (a2.g != g2) continue;
            return a2;
        }
        return null;
    }

    public com.corrodinggames.rts.game.units.custom.c_.a l(String string2) {
        for (com.corrodinggames.rts.game.units.custom.c_.a a2 : this.l) {
            if (!a2.g.a.equals(string2)) continue;
            return a2;
        }
        return null;
    }


    public String t() {
        if (this.J != null) {
            return this.J.a();
        }
        return null;
    }



    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */

    public void b(as as2) {
        if (!this.fL.contains(as2) && as2 != this) {
            this.fL.add(as2);
        }
        if (as2 instanceof l) {
            for (as as3 : ((l)as2).fL) {
                if (this.fL.contains(as3) || as2 == this) continue;
                this.fL.add(as3);
            }
        }
    }



    public e[] a(e e2, com.corrodinggames.rts.game.o o2) {
        boolean bl2 = false;
        if ((this.J != null || this.eE) && !com.corrodinggames.rts.gameFramework.l.B().bQ.disableModLazyLoad) {
            bl2 = true;
        }
        if (this.cy && this.cz || this.cE) {
            bl2 = true;
        }
        e[] eArray = com.corrodinggames.rts.game.n.a(e2, o2, bl2);
        for (int i2 = 0; i2 < eArray.length; ++i2) {
            if (!bl2 || this.J == null || !this.eE || i2 != 1) continue;
            eArray[i2].w();
        }
        com.corrodinggames.rts.game.units.custom.ag.a(eArray);
        return eArray;
    }

    public e a(com.corrodinggames.rts.gameFramework.utility.ab ab2, String string2, String string3) {
        return this.a(ab2, string2, string3, this.ab);
    }

    public e a(com.corrodinggames.rts.gameFramework.utility.ab ab2, String string2, String string3, boolean bl2) {
        String string4 = ab2.b(string2, string3, (String)null);
        return this.a(this.F, string4, bl2, string2, string3);
    }

    public e a(String string2, String string3, boolean bl2, String string4, String string5) {
        e e2 = com.corrodinggames.rts.game.units.custom.ag.a(string2, string3, bl2, this, string4, string5);
        return e2;
    }

    public static as m(String string2) {
        for (as as2 : f.keySet()) {
            if (!as2.i().equals(string2)) continue;
            return (as)f.get(as2);
        }
        return null;
    }


    public static l n(String string2) {
        for (l l2 : d) {
            if (!string2.equals(l2.M)) continue;
            return l2;
        }
        for (l l2 : d) {
            if (!l2.N.contains(string2)) continue;
            return l2;
        }
        return null;
    }

    public static String E() {
        String string2 = "";
        for (l l2 : d) {
            string2 = string2 + l2.M + ", ";
        }
        for (l l2 : d) {
            for (String string3 : l2.N) {
                string2 = string2 + string3 + ", ";
            }
        }
        return string2;
    }

    public static j a(boolean bl2, l l2) {
        j j2 = new j(bl2, l2);
        return j2;
    }

    public void o(String string2) {
        if (com.corrodinggames.rts.gameFramework.utility.ag.i(string2)) {
            return;
        }
        aa aa2 = new aa(string2);
        this.k.add(aa2);
    }

    public void p(String string2) {
        com.corrodinggames.rts.game.units.custom.ag.a(this.i(), (Exception)new bo(string2), (as)this);
    }

    public void q(String string2) {
        String string3 = "Warning (on " + this.b() + "): " + string2;
        com.corrodinggames.rts.gameFramework.l.b(string3);
        this.gt.add(string2);
        if (this.J == null) {
            com.corrodinggames.rts.gameFramework.l.B().a(string3, 1);
            if (com.corrodinggames.rts.gameFramework.l.aT) {
                com.corrodinggames.rts.gameFramework.l.e("Crashing on allowed unit warning because automated testing is active");
                throw new RuntimeException(string3);
            }
        }
    }

    public void r(String string2) {
        String string3 = "Warning (on " + this.b() + "): " + string2;
        com.corrodinggames.rts.gameFramework.l.b(string3);
        this.gt.add(string2);
        if (this.J == null) {
            com.corrodinggames.rts.gameFramework.l.B().a(string3, 1);
            if (com.corrodinggames.rts.gameFramework.l.aT) {
                com.corrodinggames.rts.gameFramework.l.e("Crashing on allowed unit warning because automated testing is active");
                throw new RuntimeException(string3);
            }
        } else {
            this.J.b(string3);
        }
    }




    public void a(String string2, int n2, String string3, String string4) throws bo {
        if (this.J == null) {
            return;
        }
        if (this.J.w >= n2) {
            return;
        }
        if (!this.J.r) {
            return;
        }
        if (this.J.v == null) {
            throw new bo("[" + string3 + "] minVersion of " + string2 + " is required to be set in mod-info.txt at the root of this mod to use " + string4);
        }
        try {
            com.corrodinggames.rts.gameFramework.i.a.a(string2, this.J.v);
        }
        catch (bo bo2) {
            throw new bo("[" + string3 + "]" + string4 + " " + bo2.getMessage() + " to be set as minVersion in mod-info.txt");
        }
        this.J.w = n2;
    }

    public static as s(String string2) {
        return com.corrodinggames.rts.game.units.custom.l.a(string2, true);
    }

    public static as a(String string2, boolean bl2) {
        as as2 = com.corrodinggames.rts.game.units.ar.a(string2, bl2);
        if (as2 == com.corrodinggames.rts.game.units.ar.Y) {
            return com.corrodinggames.rts.game.units.ar.h;
        }
        return as2;
    }

    static {
        c = new ArrayList();
        d = new ArrayList();
        e = null;
        f = new HashMap();
        g = new ArrayList();
        fa = LogicBoolean.create(null, "if not self.isOverLiquid() and not self.isMoving()");
        fb = LogicBoolean.create(null, "if not self.isOverLiquid()");
        ge = new ay[0];
        gf = new ay[0];
    }
}

