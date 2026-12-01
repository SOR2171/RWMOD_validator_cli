/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.gameFramework.i;

import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.custom.ag;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.i.b;
import com.corrodinggames.rts.gameFramework.i.c;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class a {
    public b c = new b();
    Object d = new Object();
    ArrayList<b> e = new ArrayList<b>();
    ArrayList<c> f = new ArrayList<c>();
    public java.util.List<java.io.File> standaloneModTargets = null;

    public ArrayList<b> getAllMods() {
        return this.e;
    }


    private static int a(String string2, int n2) throws bo {
        String[] stringArray = com.corrodinggames.rts.gameFramework.f.c(string2, '.');
        if (stringArray == null) {
            throw new bo("Unexpected version format (Missing " + n2 + ")");
        }
        if (stringArray.length > 3) {
            throw new bo("Unexpected version format (" + string2 + ")");
        }
        if (stringArray.length <= n2) {
            return 0;
        }
        try {
            return Integer.valueOf(stringArray[n2]);
        }
        catch (NumberFormatException numberFormatException) {
            throw new bo("Unexpected version format (Bad " + n2 + ")", numberFormatException);
        }
    }

    public static void a(String string2) throws bo {
        String string3 = l.B().u();
        com.corrodinggames.rts.gameFramework.i.a.a(string2, string3);
    }

    public static String b(String string2) {
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "v", "");
        string2 = string2.trim();
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "a", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "b", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "c", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "d", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "e", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "f", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "g", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "h1", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "h2", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "h3", "");
        string2 = com.corrodinggames.rts.gameFramework.f.a(string2, "h4", "");
        return string2;
    }

    public static void a(String string2, String string3) throws bo {
        string3 = com.corrodinggames.rts.gameFramework.i.a.b(string3);
        String string4 = string2 = com.corrodinggames.rts.gameFramework.i.a.b(string2);
        String string5 = string3;
        try {
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            String[] stringArray;
            int n8 = 1000;
            int n9 = 1000;
            if (string3.contains("p")) {
                stringArray = al.b(string3, "p");
                try {
                    n8 = Integer.valueOf(stringArray[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new bo("Unexpected min version:" + string4 + " (Bad build number)", numberFormatException);
                }
                string3 = stringArray[0];
            }
            if (string2.contains("p")) {
                stringArray = al.b(string2, "p");
                try {
                    n9 = Integer.valueOf(stringArray[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new bo("Unexpected min version:" + string4 + "(Bad build number)", numberFormatException);
                }
                string2 = stringArray[0];
            }
            try {
                n7 = com.corrodinggames.rts.gameFramework.i.a.a(string3, 0);
                n6 = com.corrodinggames.rts.gameFramework.i.a.a(string2, 0);
                n5 = com.corrodinggames.rts.gameFramework.i.a.a(string3, 1);
                n4 = com.corrodinggames.rts.gameFramework.i.a.a(string2, 1);
                n3 = com.corrodinggames.rts.gameFramework.i.a.a(string3, 2);
                n2 = com.corrodinggames.rts.gameFramework.i.a.a(string2, 2);
            }
            catch (bo bo2) {
                throw new bo("Requires version: " + string4 + " or higher. " + bo2.getMessage(), bo2);
            }
            if (n6 < 1) {
                throw new bo("Min version cannot be less than v1.10");
            }
            if (n6 > n7) {
                throw new bo("Requires version: " + string4 + " or higher. (You have: " + string5 + ")");
            }
            if (n7 > n6) {
                return;
            }
            if (n4 < 10 && n6 == 1) {
                throw new bo("Min version cannot be less than v1.10");
            }
            if (n4 > n5) {
                throw new bo("Requires version: " + string4 + " or higher. (You have: " + string5 + ")");
            }
            if (n5 > n4) {
                return;
            }
            if (n2 > n3) {
                throw new bo("Requires version: " + string4 + " or higher. (You have: " + string5 + ")");
            }
            if (n3 > n2) {
                return;
            }
            if (n9 > n8) {
                throw new bo("Requires newer build: " + string4 + " or higher. (You have: " + string5 + ")");
            }
        }
        catch (RuntimeException runtimeException) {
            throw new bo("Requires version: " + string4 + " or higher." + runtimeException.getMessage(), runtimeException);
        }
    }






    public void e() {
        l l2 = l.B();
        String string2 = "";
        for (b b2 : this.e) {
            String string3 = b2.c;
            string3 = string3.replace(",", " ");
            if ((string3 = string3.replace("|", " ")).length() > 15) {
                string3 = string3.substring(12) + "...";
            }
            if (string2.length() != 0) {
                string2 = string2 + ",";
            }
            String string4 = b2.f ? "disabled" : "enabled";
            string2 = string2 + string3 + "|" + b2.e + "|" + string4;
        }
        l2.bQ.modSettingsVersion = 1;
        l2.bQ.modSettings = string2;
    }


    public b c(String string2) {
        for (b b2 : this.e) {
            if (!b2.e.equals(string2)) continue;
            return b2;
        }
        return null;
    }

    public int d(String string2) {
        if (string2 == null) {
            return 0;
        }
        int n2 = 0;
        for (b b2 : this.e) {
            if (!string2.equals(b2.c())) continue;
            ++n2;
        }
        return n2;
    }




    public b e(String string2) {
        for (b b2 : this.e) {
            if (!b2.d.equals(string2)) continue;
            return b2;
        }
        return null;
    }


    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public b a(String string2, String string3, String string4, String string5, boolean bl2, boolean bl3, boolean bl4, int n2) {
        b b2 = this.c(string5);
        if (b2 == null) {
            b2 = new b();
            b2.c = string2;
            b2.d = string3;
            b2.e = string5;
            boolean bl5 = b2.f = !bl2;
        }
        if (b2.q == null && string4 != null) {
            b2.p = b2.q = string4;
            b2.n();
            if (b2.q != null && (b2.q.toLowerCase(Locale.ROOT).contains(".rwmod") || b2.q.toLowerCase(Locale.ROOT).endsWith(".zip"))) {
                b2.j = true;
            }
        }
        b2.x = n2;
        b2.l = true;
        b2.y = bl3;
        b2.z = bl4;
        if (!b2.z) {
            b2.o = "Storage: " + com.corrodinggames.rts.gameFramework.e.a.d(b2.q);
        }
        b2.r();
        Object object = this.d;
        synchronized (object) {
            if (!this.e.contains(b2)) {
                ArrayList<b> arrayList = new ArrayList<b>();
                arrayList.addAll(this.e);
                arrayList.add(b2);
                Collections.sort(arrayList);
                this.e = arrayList;
            }
        }
        return b2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(b b2) {
        Object object = this.d;
        synchronized (object) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.e);
            arrayList.remove(b2);
            this.e = arrayList;
        }
    }

    public void a(String string2, boolean bl2, boolean bl3) {
        l.e("loading mod custom units at:" + string2);
        String[] stringArray = com.corrodinggames.rts.gameFramework.e.a.h(string2);
        if (stringArray == null) {
            l.b("getAllModList: ERROR");
            l.b("getAllModList: Failed to load:" + string2);
            return;
        }
        for (String string3 : stringArray) {
            String string4 = string2 + "/" + string3;
            if (!com.corrodinggames.rts.gameFramework.e.a.f(string4) && !string3.endsWith(".ini")) continue;
            String string5 = com.corrodinggames.rts.gameFramework.f.e(string3);
            String string6 = string3;
            if (string6.contains("/")) {
                string6 = string6.substring(string3.lastIndexOf("/") + 1);
            }
            boolean bl4 = false;
            this.a(string6, string3, string4, string5, bl2, bl4, bl3, 0);
        }
    }



    public ArrayList<b> k() {
        if (this.standaloneModTargets != null) {
            this.e.clear();
            for (java.io.File target : this.standaloneModTargets) {
                if (target == null) continue;
                String abs = target.getAbsolutePath();
                String name = target.getName();
                String id = com.corrodinggames.rts.gameFramework.f.e(abs);
                this.a(name, name, abs, id, true, false, false, 0);
            }
            return this.e;
        }
        for (b bCur : this.e) {
            bCur.l = false;
            if (!bCur.m) continue;
            bCur.l = true;
        }
        l.e("getAllModList: SteamEngine==null");
        String object2 = ag.m();
        if (!com.corrodinggames.rts.gameFramework.e.a.f(object2)) {
            l.e("Modded Custom '" + object2 + "' directory not found");
        } else {
            boolean bl2 = false;
            this.a(object2, true, bl2);
        }
        String string2 = ag.k();
        if (!com.corrodinggames.rts.gameFramework.e.a.f(string2)) {
            l.e("Modded Custom '" + string2 + "' directory not found");
        } else {
            boolean bl3 = true;
            this.a(string2, false, bl3);
        }
        String string3 = ag.l();
        if (!com.corrodinggames.rts.gameFramework.e.a.f(string3)) {
            l.e("Modded Custom '" + string3 + "' directory not found");
        } else {
            boolean bl4 = true;
            this.a(string3, true, bl4);
        }
        for (b bCur : this.e) {
            if (bCur.l) continue;
            l.e("Removing mod no longer found on system: " + bCur.a());
            this.a(bCur);
        }
        l.e("========= Mods ===========");
        l.e("Number of mods:" + this.e.size());
        for (b bCur : this.e) {
            l.e("Mod: '" + bCur.a());
        }
        l.e("================================");
        l l2 = l.B();
        if (l2.bQ.lastModCount == -1 || l2.bQ.modSettingsVersion < 1) {
            l.e("Disabling all new mods for first/new load");
            for (b b2 : this.e) {
                b2.f = true;
            }
            this.e();
            l2.bQ.save();
        } else if (this.e.size() > l2.bQ.lastModCount + 4) {
            l.e("Too many new mods found, not enabling new mods");
            l.e("Number of mods:" + this.e.size() + " vs " + l2.bQ.lastModCount);
            for (b b3 : this.e) {
                if (b3.i) continue;
                b3.f = true;
            }
            this.e();
            l2.bQ.save();
        }
        l2.bQ.lastModCount = this.e.size();
        return this.e;
    }






    public void n() {
        this.f.clear();
    }

    public void a(String string2, b b2) {
        c c2 = new c(this);
        c2.a = string2;
        c2.c = b2;
        if (b2.q == null) {
            l.a("Skipping:" + string2 + " as mod sourceFolder is null");
            return;
        }
        String string3 = string2;
        String string4 = b2.q;
        if (string3.startsWith(string4)) {
            string3 = string3.substring(string4.length());
        } else {
            String string5 = com.corrodinggames.rts.gameFramework.e.a.o(string3);
            if (string5.startsWith(string4)) {
                string3 = string5.substring(string4.length());
                l.e("Mod path:" + b2.q + " in map path without tag:" + string3);
            } else {
                l.a("Mod path:" + b2.q + " not in map path:" + string3);
            }
        }
        c2.b = string3;
        b2.A = true;
        ++b2.F;
        this.f.add(c2);
    }

}

