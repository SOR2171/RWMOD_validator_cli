package com.corrodinggames.rts.gameFramework;

import android.content.Context;
import com.corrodinggames.rts.gameFramework.utility.i;
import java.util.ArrayList;
import java.util.List;

public class l {
    protected static l al = null;
    public static boolean aJ = false;
    public static boolean aT = false;
    public static boolean aU = true;
    public static boolean aW = true;
    public static boolean aX = false;
    public static boolean aY = false;
    public static boolean aZ = false;
    public static boolean avFlag = true;
    public static boolean atFlag = false;
    public static boolean aw = false;
    public static boolean ax = false;
    public static boolean ay = false;
    public static boolean bb = true;

    public boolean ar = false;
    public boolean bl = false;
    public boolean br = false;
    public boolean dc = true;
    public boolean dd = true;
    public boolean df = true;
    public boolean dg = true;
    public float cX = 1.0f;
    public com.corrodinggames.rts.game.n bs = null;
    public float bu = -1.0f;
    public boolean bv = false;
    public int bx = 0;
    public int by = 0;
    public int bJ = 0;
    public float cw = 0f;
    public float cx = 0f;
    public byte dZ = 42;
    public byte ea = 42;
    public boolean bn = false;
    public final android.graphics.RectF cO = new android.graphics.RectF();
    public final android.graphics.Rect cQ = new android.graphics.Rect();

    public i bK;
    public com.corrodinggames.rts.game.b.b bL;
    public com.corrodinggames.rts.gameFramework.a.e bM;
    public com.corrodinggames.rts.gameFramework.m.y bO;
    public SettingsEngine bQ;
    public com.corrodinggames.rts.gameFramework.d.c bR;
    public com.corrodinggames.rts.gameFramework.f_.g bS;
    public com.corrodinggames.rts.gameFramework.k.l bU = new com.corrodinggames.rts.gameFramework.k.l();
    public com.corrodinggames.rts.gameFramework.j_.ad bX;
    public com.corrodinggames.rts.gameFramework.i.a bZ;
    public com.corrodinggames.rts.game.units.f.c cc = new com.corrodinggames.rts.game.units.f.c();
    public ba cb = new ba();
    public com.corrodinggames.rts.gameFramework.n dH = null;

    public static String gameVersion = "1.15";
    public static boolean verboseLogging = false;
    public static final List<String> capturedErrors = new ArrayList<String>();
    public static final List<String> capturedWarnings = new ArrayList<String>();
    public static final List<String> capturedLogs = new ArrayList<String>();

    public l() {
        al = this;
        this.bQ = new SettingsEngine();
        this.bK = new i(new Context());
        this.bO = new com.corrodinggames.rts.gameFramework.m.y();
        this.bM = new com.corrodinggames.rts.gameFramework.a.e();
        this.bR = new com.corrodinggames.rts.gameFramework.d.c();
        this.bS = new com.corrodinggames.rts.gameFramework.f_.g();
        this.bX = new com.corrodinggames.rts.gameFramework.j_.ad();
        this.bL = new com.corrodinggames.rts.game.b.b();
        this.bZ = new com.corrodinggames.rts.gameFramework.i.a();
    }

    public static synchronized l initHeadless() {
        capturedErrors.clear();
        capturedWarnings.clear();
        capturedLogs.clear();
        if (al == null) {
            new l();
        }
        return al;
    }

    public static synchronized l resetHeadless(String version, boolean verbose) {
        capturedErrors.clear();
        capturedWarnings.clear();
        capturedLogs.clear();
        gameVersion = (version != null && !version.trim().isEmpty()) ? version.trim() : "1.15";
        verboseLogging = verbose;
        al = null;
        return initHeadless();
    }

    public static l B() {
        if (al == null) {
            initHeadless();
        }
        return al;
    }

    public static boolean at() { return atFlag; }
    public static boolean av() { return avFlag; }
    public static boolean au() { return false; }
    public static boolean az() { return false; }
    public static boolean ax() { return false; }
    public static boolean C() { return false; }
    public static boolean D() { return false; }

    public String u() { return gameVersion; }
    public boolean d() { return false; }
    public boolean p() { return true; }
    public boolean O() { return false; }
    public boolean N() { return false; }
    public boolean as() { return true; }
    public boolean n() { return false; }
    public boolean E() { return true; }

    public void e() {}
    public void x() {}
    public void h(String s) {}

    public static long V() { return System.currentTimeMillis(); }
    public static String U() { return ""; }

    public static void e(String s) {
        capturedLogs.add(s);
        if (verboseLogging) System.out.println("[INFO] " + s);
    }

    public static void a(String s) {
        capturedWarnings.add(s);
        capturedLogs.add(s);
        if (verboseLogging) System.out.println("[WARN] " + s);
    }

    public static void b(String s) {
        capturedLogs.add(s);
        if (verboseLogging) System.err.println("[ERR] " + s);
    }

    public static void n(String s) {
        b(s);
    }

    public static void g(String s) {
        capturedLogs.add(s);
        if (verboseLogging) System.out.println("[DBG] " + s);
    }

    public static void a(String s, Throwable t) {
        b(s + (t != null ? ": " + t.getMessage() : ""));
    }

    public static void c(Exception e) {
        if (verboseLogging && e != null) e.printStackTrace();
    }

    public static void a(u type, Throwable t) {
        b("Error: " + (t != null ? t.getMessage() : "unknown"));
    }

    public void i(String s) {
        capturedErrors.add(s);
        if (verboseLogging) System.err.println("[MOD-ERR] " + s);
    }

    public void a(String s, int n) {
        capturedErrors.add(s);
        if (verboseLogging) System.err.println("[ALERT] " + s);
    }

    public void c(String title, String body) {
        capturedErrors.add(title + ": " + body);
        if (verboseLogging) System.err.println("[" + title + "] " + body);
    }

    public void d(String s) {}
}
