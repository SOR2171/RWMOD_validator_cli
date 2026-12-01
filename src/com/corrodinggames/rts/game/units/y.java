package com.corrodinggames.rts.game.units;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class y extends am {
    public y(boolean b) {
        super(b);
        this.cL = new ap[32];
        for (int i = 0; i < this.cL.length; i++) this.cL[i] = new ap();
    }
    @Override public as r() { return com.corrodinggames.rts.game.units.ar.tank; }
    @Override public ao h() { return com.corrodinggames.rts.game.units.ao.b; }
    @Override public boolean Q() { return false; }
    @Override public boolean i() { return false; }
    public static boolean L = false;
    protected com.corrodinggames.rts.gameFramework.m.e M;
    protected com.corrodinggames.rts.gameFramework.m.e N;
    public static final au[] O = new au[0];
    public a P = com.corrodinggames.rts.game.units.a.b;
    int Q = -9999;
    public am R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public am Z;
    public int aa;
    public float ab;
    public int ac;
    public y ad;
    public boolean ae;
    public boolean af;
    public int ag;
    public short ah;
    public float ai;
    public boolean aj = false;
    public float ak = 0.0F;
    public float al = 0.0F;
    public float am = 0.0F;
    public int an = 0;
    public float ao = 0.0F;
    public boolean ap;
    public float aq = -999.0F;
    public boolean ar = false;
    public boolean as = false;
    public static final af[] at = new af[0];
    public com.corrodinggames.rts.gameFramework.k.c au;
    protected af[] av = at;
    protected int aw = 0;
    public boolean ax = true;
    public boolean ay;
    public float az;
    public float aA;
    public com.corrodinggames.rts.game.a.h aB;
    public com.corrodinggames.rts.game.a.i aC;
    public boolean aD;
    public static final com.corrodinggames.rts.gameFramework.m.ag aE = null;
    public static final com.corrodinggames.rts.gameFramework.m.ag aF = null;
    public static final PointF aG = new PointF();
    public static com.corrodinggames.rts.game.units.f.j aH = null;
    public byte aI = 0;
    public am[] aJ;
    public float[] aK;
    public int aL = -9999;
    public static final com.corrodinggames.rts.gameFramework.utility.u aM = new com.corrodinggames.rts.gameFramework.utility.u();
    public boolean aN;
    public boolean aO;
    public static ae aQ = new ae(true);
    public static ae aR = new ae(false);
    public static ah aS = new ah(true);
    public static ah aT = new ah(false);
    public static final af aW = new af();
    protected static PorterDuffColorFilter aX;
    protected static PorterDuffColorFilter aY;
    protected static PorterDuffColorFilter aZ;
    protected static PorterDuffColorFilter ba;
    protected static Paint bb = new Paint();
    protected static Paint bc = new Paint();
    protected static Paint bd = new Paint();
    protected static final com.corrodinggames.rts.gameFramework.utility.ai bf = new com.corrodinggames.rts.gameFramework.utility.ai();
    protected static final PointF bg = new PointF();
    protected static final PointF bh = new PointF();
    protected static final com.corrodinggames.rts.gameFramework.utility.ai bi = new com.corrodinggames.rts.gameFramework.utility.ai();
    protected static final PointF bj = new PointF();
    public static final ac bo = new ac();
    public com.corrodinggames.rts.gameFramework.utility.m bp;
    public void b(float var1) {}
    public Paint R() { return null; }
    public static void a(y var0, y var1) {}
    public void a(com.corrodinggames.rts.gameFramework.j_.as var1) throws IOException {}
    public void a(com.corrodinggames.rts.gameFramework.j_.k var1) throws IOException {}
    public void b(com.corrodinggames.rts.game.n var1) { this.bX = var1; }
    public void S() {}
    public com.corrodinggames.rts.gameFramework.m.e d() { return null; }
    public com.corrodinggames.rts.gameFramework.m.e k() { return null; }
    public com.corrodinggames.rts.gameFramework.m.e d(int var1) { return null; }
    public float h(int var1) { return 0f; }
    public float i(int var1) { return 0f; }
    public com.corrodinggames.rts.gameFramework.m.e T() { return null; }
    public Paint a(int var1, ColorFilter var2, boolean var3) { return null; }
    public static com.corrodinggames.rts.gameFramework.m.ag a(boolean var0) { return null; }
    public final void j(int var1) {}
    public void a(String var1) {}
    public void U() {}
    public void a(float var1) {}
    public void b(float var1, float var2) {}
    public static void g(float var0) {}
    public int V() { return 1; }
    public void a(int var1) {}
    protected void W() {}
    public float b(float var1, float var2, float var3) { return 0f; }
    public float c(float var1, float var2) { return 0f; }
    public void h(float var1) {}
    public float a(float var1, float var2, boolean var3, boolean var4) { return 0f; }
    public void i(float var1) {}
    public void j(float var1) {}
    public void a(int var1, float var2) {}
    public float a(float var1, float var2, int var3) { return 0f; }
    public am X() { return null; }
    public boolean Y() { return false; }
    public float a_(am var1) { return 0f; }
    public float f(am var1) { return 0f; }
    public com.corrodinggames.rts.game.units.custom.d_.b g(am var1) { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
    public void k(float var1) {}
    public boolean Z() { return false; }
    public boolean aa() { return false; }
    public am ab() { return null; }
    public boolean ac() { return false; }
    public boolean ad() { return false; }
    public void b(am var1, int var2) {}
    public boolean a(float var1, am var2, int var3) { return false; }
    public boolean h(am var1) { return false; }
    public boolean ae() { return false; }
    public boolean af() { return false; }
    public boolean ag() { return false; }
    public boolean ah() { return false; }
    public boolean i(am var1) { return false; }
    public boolean j(am var1) { return false; }
    public boolean a(int var1, am var2, boolean var3, boolean var4) { return false; }
    public boolean k(am var1) { return false; }
    public boolean a(am var1) { return false; }
    public boolean l(am var1) { return false; }
    public com.corrodinggames.rts.game.units.a_.s a(as var1, boolean var2) { return null; }
    public boolean ai() { return false; }
    public com.corrodinggames.rts.game.units.a_.s a(as var1, int var2, boolean var3) { return null; }
    public boolean b(as var1, boolean var2) { return false; }
    public boolean aj() { return false; }
    public boolean ak() { return false; }
    public void m(am var1) {}
    public boolean al() { return false; }
    public final boolean a(am var1, boolean var2) { return false; }
    public final boolean b(am var1, boolean var2) { return false; }
    public float am() { return 0f; }
    public boolean an() { return false; }
    public float b(boolean var1) { return 0f; }
    public au ao() { return null; }
    public void a(au var1) {}
    public final void b(au var1) {}
    public void c(au var1) {}
    public au ap() { return null; }
    public au d(float var1, float var2) { return null; }
    public au n(am var1) { return null; }
    public au e(float var1, float var2) { return null; }
    public boolean a(au var1, boolean var2) { return false; }
    public au d(au var1) { return null; }
    public boolean aq() { return false; }
    public au ar() { return null; }
    public au as() { return null; }
    public au at() { return null; }
    public void au() {}
    public au k(int var1) { return null; }
    public int av() { return 0; }
    public boolean aw() { return false; }
    public boolean a(as var1, float var2, float var3) { return false; }
    public void l(int var1) {}
    public void m(int var1) {}
    public void n(int var1) {}
    public void ax() {}
    public void ay() {}
    public void az() {}
    public void aA() {}
    public void a(y var1) {}
    public void aB() {}
    public void aC() {}
    public void aD() {}
    public af aE() { return null; }
    public af aF() { return null; }
    public void a(int var1, float var2, float var3) {}
    public boolean aG() { return false; }
    public void aH() {}
    public void aI() {}
    public void aJ() {}
    public boolean aK() { return false; }
    public void a(float var1, float var2, int var3, boolean var4, boolean var5) {}
    public com.corrodinggames.rts.gameFramework.k.k a(float var1, float var2, int var3, boolean var4, boolean var5, boolean var6) { return null; }
    public long aL() { return 0L; }
    public void d(float var1) {}
    public float aM() { return 0f; }
    public int l(float var1) { return 0; }
    public Paint aN() { return null; }
    public boolean aO() { return false; }
    public float p(int var1) { return 0f; }
    public boolean c(float var1) { return false; }
    public boolean F() { return false; }
    public PointF aP() { return new PointF(); }
    public float G() { return 0f; }
    public float H() { return 0f; }
    public boolean aQ() { return false; }
    public boolean s_() { return false; }
    public boolean I() { return false; }
    public boolean aR() { return false; }
    public boolean aS() { return false; }
    public boolean b_() { return false; }
    public int aT() { return 0; }
    public float o(am var1) { return 0f; }
    public float p(am var1) { return 0f; }
    public float aU() { return 0f; }
    public int q(am var1) { return 0; }
    public float m() { return 0f; }
    public boolean aV() { return false; }
    public float b(int var1) { return 0f; }
    public float q(int var1) { return 0f; }
    public void aW() {}
    public ArrayList aX() { return new ArrayList(); }
    public boolean r(int var1) { return false; }
    public float e(int var1) { return 0f; }
    public boolean s(int var1) { return false; }
    public float t(int var1) { return 0f; }
    public float f(int var1) { return 0f; }
    public boolean u(int var1) { return false; }
    public int v(int var1) { return 0; }
    public float A() { return 1f; }
    public float B() { return 0f; }
    public float c(int var1) { return 0f; }
    public float w(int var1) { return 0f; }
    public float x(int var1) { return 0f; }
    public float y(int var1) { return 100; }
    public boolean E() { return false; }
    public boolean aY() { return false; }
    public float z() { return 1f; }
    public float aZ() { return 0f; }
    public float ba() { return 0f; }
    public boolean bb() { return false; }
    public float bc() { return 0f; }
    public float bd() { return 0f; }
    public b be() { return null; }
    public boolean bf() { return false; }
    public boolean bg() { return false; }
    public int bh() { return 0; }
    public float C() { return 0f; }
    public float D() { return 0f; }
    public boolean bi() { return false; }
    public boolean bj() { return false; }
    public boolean b(int var1, float var2) { return false; }
    public void a(am var1, int var2) {}
    public boolean bk() { return false; }
    public int bl() { return 0; }
    public boolean bm() { return false; }
    public float g(int var1) { return 1; }
    public float z(int var1) { return 1f; }
    public float A(int var1) { return 1f; }
    public float B(int var1) { return 0f; }
    public float C(int var1) { return 0f; }
    public com.corrodinggames.rts.gameFramework.utility.ai bn() { return null; }
    public com.corrodinggames.rts.gameFramework.utility.ai D(int var1) { return null; }
    public PointF E(int var1) { return new PointF(); }
    public com.corrodinggames.rts.gameFramework.utility.ai F(int var1) { return null; }
    public PointF G(int var1) { return new PointF(); }
    public float H(int var1) { return 0f; }
    public float I(int var1) { return 0f; }
    public float J(int var1) { return 0f; }
    public PointF K(int var1) { return new PointF(); }
    public float L(int var1) { return 0f; }
    public void M(int var1) {}
    public void a(ab var1) {}
    public void a(ab var1, boolean var2) {}
    public void bo() {}
    public int bp() { return 0; }
    public void bq() {}
    public int s() { return 0; }
    public void c(boolean var1) {}
    public void br() {}
    public boolean c(com.corrodinggames.rts.game.n var1) { return false; }
    public boolean a(boolean var1, com.corrodinggames.rts.game.n var2) { return false; }
    public String b(boolean var1, com.corrodinggames.rts.game.n var2) { return ""; }
    public void N(int var1) {}
    public boolean r(am var1) { return false; }
    public boolean a(am var1, com.corrodinggames.rts.game.n var2) { return false; }
    public y bs() { return null; }
    public void a() {}
    public void bt() {}
    public void bu() {}
    public void bv() {}
    public int bw() { return 0; }
    public PointF n(float var1) { return new PointF(); }
    public boolean a(ag var1) { return false; }
    public void a(com.corrodinggames.rts.game.units.a_.s var1, boolean var2, float var3, float var4) {}
    public boolean a(com.corrodinggames.rts.game.units.a_.s var1, float var2, float var3) { return false; }
    public void a(am var1, float var2, int var3) {}
    public void b(am var1, float var2, int var3) {}
    public z a(au var1, as var2, int var3, float var4, float var5) { return null; }
    public boolean a(y var1, com.corrodinggames.rts.game.units.custom.b_.n var2) { return false; }
    public boolean b(y var1) { return false; }
    public void bx() {}
    public com.corrodinggames.rts.game.units.custom.b_.n a(short var1) { return null; }
    public static am a(y var0, float var1, float var2, float var3, com.corrodinggames.rts.game.units.custom.h var4) { return null; }
    public com.corrodinggames.rts.game.units.custom.d_.b by() { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
    public com.corrodinggames.rts.gameFramework.utility.m bz() { return new com.corrodinggames.rts.gameFramework.utility.m(); }
    public boolean bA() { return false; }
    public int bB() { return 0; }
    public void bC() {}
    public com.corrodinggames.rts.game.units.custom.d_.b bD() { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
    public com.corrodinggames.rts.game.units.custom.d_.b bE() { return com.corrodinggames.rts.game.units.custom.d_.b.a; }
}
