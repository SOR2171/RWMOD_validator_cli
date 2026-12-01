package com.corrodinggames.rts.game.units;
import com.corrodinggames.rts.gameFramework.w;
import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.Paint$Style;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;

public abstract class am extends w {
    public am() { this(false); }
    public am(boolean b) { super(b); }
    public float br;
    public int bs = -9999;
    public am bt = null;
    public am bu = null;
    public am bv = null;
    public VariableScope bw;
    public com.corrodinggames.rts.game.units.custom.d_.b bx;
    public com.corrodinggames.rts.game.units.custom.d_.b by;
    public int bz = -9999;
    public int bA = -9999;
    public int bB = -9999;
    public int bC;
    public boolean bD;
    public static final com.corrodinggames.rts.gameFramework.utility.u bE = new com.corrodinggames.rts.gameFramework.utility.u();
    public static HashMap bF = new HashMap();
    public static HashMap bG = new HashMap();
    public static HashMap bH = new HashMap();
    public static final Paint bI = new Paint();
    public static final Paint bJ = new Paint();
    public boolean bL;
    public boolean bM = false;
    public boolean bN = false;
    public boolean bO = false;
    public boolean bP = false;
    public am bQ = null;
    public am bR;
    public float bS;
    public boolean bT = true;
    public int bU = 1;
    public boolean bV = false;
    public long bW = 0L;
    public com.corrodinggames.rts.game.n bX = com.corrodinggames.rts.game.n.i;
    public boolean bY;
    public float bZ = 0.0F;
    public float ca = 0.0F;
    public boolean cb = false;
    public float cc = 0.0F;
    public float cd = 0.0F;
    public float ce = 0.0F;
    public float cf = 0.0F;
    public float cg;
    public float ch;
    public boolean ci;
    public float cj;
    public float ck;
    public float cl;
    public float cm = 1.0F;
    public float cn = 1.0F;
    public boolean co = false;
    public boolean cp = false;
    public boolean cq = false;
    public boolean cr = false;
    public boolean cs = false;
    public boolean ct = false;
    public float cu;
    public float cv;
    public float cw;
    public float cx;
    public float cy;
    public float cz;
    public float cA;
    public float cB;
    public float cC;
    public float cD;
    public int cE;
    public int cF;
    public boolean cG;
    public int cH = -9999;
    public boolean cI;
    public float cJ = 0.0F;
    public boolean cK = true;
    public ap[] cL = new ap[32];
    public boolean cM;
    public am cN = null;
    public y cO = null;
    public com.corrodinggames.rts.game.units.custom.b_.n cP = null;
    public int cQ = -9999;
    public boolean cR;
    public int cS;
    public int cT;
    public int cU;
    public float cV;
    public static final Paint cW = new Paint();
    public static final Paint cX = new Paint();
    public static final Paint cY = new Paint();
    public static final Paint cZ = new Paint();
    public static final Paint da = new Paint();
    public static final Paint db = new Paint();
    public static final Paint dc = new Paint();
    public static final Paint dd = new Paint();
    public static final Paint de = new Paint();
    public static final Paint df = new Paint();
    public static final Paint dg = new Paint();
    public static final Paint dh = new Paint();
    public static final Paint di = new Paint();
    public static final Paint dj = new Paint();
    public static final Paint dk = new Paint();
    public int dl = -1;
    public int dm = -1;
    public int dn = -99;
    public float _do;
    public float dp;
    public float dq = 70.0F;
    public static final RectF du = new RectF();
    public static final Rect dv = new Rect();
    public as dz;
    public com.corrodinggames.rts.game.units.custom.c_.c dI = new com.corrodinggames.rts.game.units.custom.c_.c();
    public void a(com.corrodinggames.rts.gameFramework.j_.as var1) throws IOException {}
    public void a(com.corrodinggames.rts.gameFramework.j_.k var1) throws IOException {}
    public static com.corrodinggames.rts.gameFramework.m.e a(com.corrodinggames.rts.gameFramework.m.e var0) { return null; }
    public static com.corrodinggames.rts.gameFramework.m.e a(com.corrodinggames.rts.gameFramework.m.e img, int w, int h) { return img; }
    public static am[] bF() { return bE.a(); }
    public static void bG() {}
    public static void bH() {}
    public boolean bI() { return false; }
    public boolean bJ() { return false; }
    public static HashMap bK() { return null; }
    public static void bL() {}
    public static am a(as type) { return type != null ? type.a() : null; }
    public static am b(as var0) { return null; }
    public static am c(as type) { return a(type); }
    public static am d(as var0) { return null; }
    public static int bM() { return 0; }
    public void a() {}
    public float bN() { return 1f; }
    public int s(am var1) { return 0; }
    public boolean bO() { return false; }
    public boolean bP() { return false; }
    public float bQ() { return 0f; }
    public void o(float var1) {}
    public void bS() {}
    public void O(int var1) {}
    public static void a(Paint var0) {}
    public static void a(Paint var0, boolean var1) {}
    public float d(boolean var1) { return 0f; }
    public final boolean bT() { return true; }
    public float x() { return 0f; }
    public boolean bU() { return false; }
    public float bV() { return 0f; }
    public float bW() { return 0f; }
    public boolean bX() { return false; }
    public int bY() { return 0; }
    public int bZ() { return 0; }
    public void a(float var1, boolean var2) {}
    public void d(float var1) {}
    public void p(float var1) {}
    public void ca() {}
    public void O() {}
    public void cb() {}
    public void e(float var1) {}
    public boolean c(float var1) { return false; }
    public Rect cc() { return null; }
    public Rect cd() { return null; }
    public Rect ce() { return null; }
    public com.corrodinggames.rts.gameFramework.m.e v() { return null; }
    public boolean f(float var1) { return false; }
    public boolean a(com.corrodinggames.rts.gameFramework.l var1) { return false; }
    public boolean c_() { return false; }
    public final boolean cf() { return false; }
    public boolean d(com.corrodinggames.rts.game.n var1) { return false; }
    public boolean cg() { return false; }
    public void f_() {}
    public void a(float var1) {}
    public float b(am var1, float var2, com.corrodinggames.rts.game.f var3) { return 0f; }
    public boolean J() { return false; }
    public float a(am var1, float var2, com.corrodinggames.rts.game.f var3) { return 0f; }
    public am q(float var1) { return null; }
    public void ch() {}
    public void n() {}
    public boolean e() { return false; }
    public void bt() {}
    public void bu() {}
    public void ci() {}
    public void cj() {}
    public void bv() {}
    public boolean a(RectF var1) { return false; }
    public final boolean c(float var1, float var2, float var3) { return false; }
    public boolean t(am var1) { return false; }
    public final void P(int var1) {}
    public void e(com.corrodinggames.rts.game.n var1) {}
    public void b(com.corrodinggames.rts.game.n var1) { this.bX = var1; }
    public final void Q(int var1) {}
    public ArrayList N() { return new ArrayList(); }
    public int V() { return 1; }
    public void a(com.corrodinggames.rts.game.units.a_.s var1, boolean var2) {}
    public void a(com.corrodinggames.rts.game.units.a_.s var1, boolean var2, PointF var3, am var4) {}
    public void b(com.corrodinggames.rts.game.units.a_.s var1, boolean var2) {}
    public void a(com.corrodinggames.rts.game.units.a_.s var1) {}
    public com.corrodinggames.rts.game.units.a_.s a(com.corrodinggames.rts.game.units.a_.c var1) { return null; }
    public boolean ck() { return false; }
    public boolean cl() { return false; }
    public com.corrodinggames.rts.game.units.a_.c cm() { return null; }
    public float cn() { return 0f; }
    public boolean co() { return false; }
    public void a(ArrayList var1) {}
    public com.corrodinggames.rts.game.units.a_.c cp() { return null; }
    public com.corrodinggames.rts.game.units.a_.s e(as var1) { return null; }
    public final int cq() { return 0; }
    public boolean c(am var1, boolean var2) { return false; }
    public boolean d(am var1, boolean var2) { return false; }
    public boolean e(am var1, boolean var2) { return false; }
    public boolean cr() { return false; }
    public float cs() { return 0f; }
    public abstract ao h();
    public abstract boolean i();
    public boolean ct() { return false; }
    public abstract boolean Q();
    public abstract boolean aj();
    public abstract boolean ak();
    public boolean cu() { return false; }
    public boolean cv() { return false; }
    public boolean P() { return false; }
    public int cw() { return 0; }
    public abstract boolean s_();
    public int y() { return 100; }
    public float f(as var1) { return 0f; }
    public int u(am var1) { return 0; }
    public int v(am var1) { return 0; }
    public boolean w(am var1) { return false; }
    public boolean x(am var1) { return false; }
    public float b(am var1) { return 0f; }
    public float c(am var1) { return 0f; }
    public boolean y(am var1) { return true; }
    public float z(am var1) { return 1f; }
    public float cx() { return 0f; }
    public float cy() { return 0f; }
    public com.corrodinggames.rts.game.units.custom.e_.f cz() { return null; }
    public com.corrodinggames.rts.game.units.custom.e_.f cA() { return null; }
    public abstract as r();
    public String cB() { return c(); }
    public static String f(am var0, boolean var1) { return ""; }
    public static String A(am u) { return u == null ? "null" : u.r().i(); }
    public String c() { return r() != null ? r().i() : "unit"; }
    public String cC() { return ""; }
    public float cD() { return 1f; }
    public RectF cE() { return null; }
    public RectF cF() { return null; }
    public boolean cG() { return false; }
    public Rect a_(boolean var1) { return null; }
    public Rect a(boolean var1, int var2) { return null; }
    public Rect a(boolean var1, int var2, int var3) { return null; }
    public boolean a(am var1, float var2) { return false; }
    public void a_(String var1) {}
    public final boolean cH() { return false; }
    public boolean cI() { return false; }
    public boolean cJ() { return false; }
    public boolean cK() { return false; }
    public int bw() { return 0; }
    public int cL() { return 0; }
    public com.corrodinggames.rts.game.units.custom.d_.b cM() { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
    public com.corrodinggames.rts.game.units.custom.d_.b cN() { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
    public PointF a(float var1, float var2, float var3, float var4, float var5) { return new PointF(); }
    public boolean l() { return false; }
    public boolean o() { return false; }
    public boolean p() { return false; }
    public boolean cO() { return false; }
    public void f(com.corrodinggames.rts.game.n var1) { this.bX = var1; }
    public void B(am var1) {}
    public void cP() {}
    public float g() { return 1; }
    public int cQ() { return 0; }
    public com.corrodinggames.rts.game.units.custom.h cR() { return null; }
    public boolean g(am var1, boolean var2) { return false; }
    public boolean h(am var1, boolean var2) { return false; }
    public int cS() { return 0; }
    public boolean c(y var1) { return false; }
    public int d(y var1) { return 0; }
    public int e(y var1) { return 0; }
    public int bl() { return 0; }
    public boolean u() { return false; }
    public boolean cT() { return false; }
    public boolean cU() { return false; }
    public boolean t() { return false; }
    public boolean cV() { return false; }
    public boolean cW() { return false; }
    public boolean d(am var1) { return false; }
    public void g(com.corrodinggames.rts.game.n var1) {}
    public void cX() {}
    public PointF cY() { return new PointF(); }
    public float cZ() { return 0f; }
    public float da() { return 0f; }
    public float db() { return 0f; }
    public Point a(com.corrodinggames.rts.game.b.b var1, Point var2) { return null; }
    public RectF a(com.corrodinggames.rts.game.b.b var1, RectF var2) { return null; }
    public void dc() {}
    public boolean dd() { return false; }
    public boolean q() { return false; }
    public com.corrodinggames.rts.game.units.custom.h de() { return null; }
    public com.corrodinggames.rts.game.units.custom.e_.f df() { return null; }
    public double a(com.corrodinggames.rts.game.units.custom.e_.a var1) { return 0.0; }
    public com.corrodinggames.rts.game.units.custom.c_.c dg() { return this.dI; }
    public com.corrodinggames.rts.game.units.custom.h dh() { return null; }
    public float bd() { return 0f; }
    public void di() {}
    public void dj() {}
    public boolean dk() { return false; }
    public boolean dl() { return false; }
    public boolean dm() { return false; }
    public final com.corrodinggames.rts.game.units.custom.b_.n dn() { return null; }
    public String toString() { return ""; }
    public void r(float var1) {}
    public final void a(com.corrodinggames.rts.game.units.custom.af var1) {}
    public final void a(com.corrodinggames.rts.game.units.custom.af var1, am var2) {}
    public void a(com.corrodinggames.rts.game.units.custom.af var1, am var2, com.corrodinggames.rts.game.units.custom.h var3, VariableScope var4) {}
    public void h(float var1) {}
    public int a(com.corrodinggames.rts.game.units.custom.g var1) { return 0; }
    public com.corrodinggames.rts.gameFramework.utility.m e(boolean var1) { return new com.corrodinggames.rts.gameFramework.utility.m(); }
    public boolean a(int var1, int var2) { return false; }
    public void c(boolean var1) {}
    public float _do() { return 0f; }
    public boolean dp() { return false; }
    public void bC() {}
    public final com.corrodinggames.rts.game.units.custom.d_.b dq() { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
    public final am dr() { return null; }
    public boolean ew;
    public void T(int n) {}
    public void U(int n) {}
    public void V(int n) {}
    public void W(int n) {}
    public void f(float var1, float var2) {}
}
