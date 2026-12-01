package com.corrodinggames.rts.game.units;
import com.corrodinggames.rts.gameFramework.w;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.w;
import java.util.HashMap;

public abstract class am extends w {
    public am() { this(false); }
    public am(boolean b) { super(b); }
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
    public static final com.corrodinggames.rts.gameFramework.utility.u bE = new com.corrodinggames.rts.gameFramework.utility.u();
    public static HashMap bF = new HashMap();
    public static HashMap bG = new HashMap();
    public static HashMap bH = new HashMap();
    public static final Paint bI = new Paint();
    public static final Paint bJ = new Paint();
    public boolean bM = false;
    public boolean bN = false;
    public boolean bO = false;
    public boolean bP = false;
    public am bQ = null;
    public boolean bT = true;
    public int bU = 1;
    public boolean bV = false;
    public long bW = 0L;
    public com.corrodinggames.rts.game.n bX = com.corrodinggames.rts.game.n.i;
    public float bZ = 0.0F;
    public float ca = 0.0F;
    public boolean cb = false;
    public float cc = 0.0F;
    public float cd = 0.0F;
    public float ce = 0.0F;
    public float cf = 0.0F;
    public float cg;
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
    public float cx;
    public float cA;
    public float cB;
    public int cE;
    public int cF;
    public boolean cG;
    public int cH = -9999;
    public float cJ = 0.0F;
    public boolean cK = true;
    public ap[] cL = new ap[32];
    public am cN = null;
    public y cO = null;
    public com.corrodinggames.rts.game.units.custom.b_.n cP = null;
    public int cQ = -9999;
    public int cU;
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
    public float dq = 70.0F;
    public static final RectF du = new RectF();
    public static final Rect dv = new Rect();
    public as dz;
    public com.corrodinggames.rts.game.units.custom.c_.c dI = new com.corrodinggames.rts.game.units.custom.c_.c();
    public static com.corrodinggames.rts.gameFramework.m.e a(com.corrodinggames.rts.gameFramework.m.e img, int w, int h) { return img; }
    public boolean bI() { return false; }
    public static void bL() {}
    public static am a(as type) { return type != null ? type.a() : null; }
    public void o(float var1) {}
    public void bS() {}
    public boolean bX() { return false; }
    public void f_() {}
    public void ci() {}
    public void b(com.corrodinggames.rts.game.n var1) { this.bX = var1; }
    public com.corrodinggames.rts.game.units.a_.s a(com.corrodinggames.rts.game.units.a_.c var1) { return null; }
    public boolean cr() { return false; }
    public abstract as r();
    public String cB() { return c(); }
    public static String A(am u) { return u == null ? "null" : u.r().i(); }
    public String c() { return r() != null ? r().i() : "unit"; }
    public String cC() { return ""; }
    public final boolean cH() { return false; }
    public boolean cI() { return false; }
    public boolean cJ() { return false; }
    public boolean cK() { return false; }
    public int cL() { return 0; }
    public int bl() { return 0; }
    public com.corrodinggames.rts.game.units.custom.h de() { return null; }
    public com.corrodinggames.rts.game.units.custom.e_.f df() { return null; }
    public double a(com.corrodinggames.rts.game.units.custom.e_.a var1) { return 0.0; }
    public com.corrodinggames.rts.game.units.custom.c_.c dg() { return this.dI; }
    public float bd() { return 0f; }
    public final com.corrodinggames.rts.game.units.custom.b_.n dn() { return null; }
    public String toString() { return ""; }
    public void r(float var1) {}
    public void h(float var1) {}
    public int a(com.corrodinggames.rts.game.units.custom.g var1) { return 0; }
    public void c(boolean var1) {}
    public final am dr() { return null; }
    public boolean ew;
    public void T(int n) {}
    public void U(int n) {}
    public void V(int n) {}
    public void W(int n) {}
}
