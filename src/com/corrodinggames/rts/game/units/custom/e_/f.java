/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.game.units.custom.e_;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.d_.b;
import com.corrodinggames.rts.game.units.custom.e_.a;
import com.corrodinggames.rts.game.units.custom.e_.e;
import com.corrodinggames.rts.gameFramework.f_.ae;
import com.corrodinggames.rts.gameFramework.utility.m;

public strictfp final class f {
    public static final f a = new f().a();
    public final m<e> b = new m<e>();
    boolean c;

    public f a() {
        this.c = true;
        return this;
    }


    public boolean c() {
        if (this.b.a == 0) {
            return true;
        }
        int n2 = this.b.a;
        Object[] objectArray = this.b.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            if (e2.b == 0.0) continue;
            return false;
        }
        return true;
    }

    public double a(a a2) {
        int n2 = this.b.a;
        Object[] objectArray = this.b.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            if (e2.a != a2) continue;
            return e2.b;
        }
        return 0.0;
    }



    public void a(a a2, double d2) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int n2 = this.b.a;
        Object[] objectArray = this.b.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            if (e2.a != a2) continue;
            e2.b = d2;
            return;
        }
        e e3 = new e(a2);
        e3.b = d2;
        this.b.add(e3);
    }

    public void a(double d2) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int n2 = this.b.a;
        Object[] objectArray = this.b.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            e2.b *= d2;
        }
    }

    public void b(a a2, double d2) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        if (d2 == 0.0) {
            return;
        }
        m m2 = this.b;
        int n2 = m2.a;
        Object[] objectArray = m2.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            if (e2.a != a2) continue;
            e2.b += d2;
            return;
        }
        e e3 = new e(a2);
        e3.b = d2;
        m2.add(e3);
    }

    public void c(a a2, double d2) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        if (d2 == 0.0) {
            return;
        }
        m m2 = this.b;
        int n2 = m2.a;
        Object[] objectArray = m2.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            if (e2.a != a2) continue;
            e2.b += d2;
            return;
        }
        e e3 = new e(a2);
        e3.b = d2;
        m2.add(e3);
    }

    public void d(a a2, double d2) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        this.b(a2, -d2);
    }



    public void a(b b2) {
        this.c(com.corrodinggames.rts.game.units.custom.e_.a.D, b2.b);
        this.b(b2.k);
    }

    public void b(f f2) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int n2 = f2.b.a;
        Object[] objectArray = f2.b.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            this.b(e2.a, e2.b);
        }
    }





    public static f a(f f2, f f3) {
        f f4 = new f();
        f4.b(f2);
        f4.b(f3);
        return f4;
    }





    public static boolean b(f f2, am am2) {
        int n2 = f2.b.a;
        Object[] objectArray = f2.b.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            double d2 = e2.a.t ? am2.bX.c(e2.a) : am2.a(e2.a);
            if (!(e2.b > d2)) continue;
            return false;
        }
        return true;
    }


    public static void c(f f2, am am2) {
        int n2 = f2.b.a;
        Object[] objectArray = f2.b.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            f f3;
            e e2 = (e)objectArray[i2];
            if (e2.a.t) {
                f3 = am2.bX.V();
                f3.d(e2.a, e2.b);
                continue;
            }
            f3 = am2.df();
            f3.d(e2.a, e2.b);
        }
    }






    public void a(ae ae2, boolean bl2, boolean bl3, int n2, boolean bl4, boolean bl5, am am2, int n3) {
        int n4 = this.b.a;
        if (n4 == 0) {
            return;
        }
        String string2 = bl2 ? "\n" : " | ";
        int n5 = 0;
        Object[] objectArray = this.b.a();
        for (int i2 = 0; i2 < n4; ++i2) {
            double d2;
            e e2 = (e)objectArray[i2];
            if (!(e2.b > 0.0) && !bl5 || n5 >= n2) continue;
            a a2 = e2.a;
            if (!bl4 && a2.a()) continue;
            boolean bl6 = false;
            if (a2.y != null && a2.z) {
                bl6 = true;
                int n6 = ae2.c() - 2;
                if (n6 < 2) {
                    n6 = 2;
                }
                ae2.a(a2.y, n6 * 3, n6);
            }
            String string3 = a2.a(e2.b, false, bl6) + string2;
            boolean bl7 = false;
            int n7 = 0;
            if (a2.m != null && a2.n) {
                bl7 = true;
                n7 = a2.m;
            }
            if (am2 != null && (d2 = a2.a(am2)) < e2.b) {
                bl7 = true;
                n7 = n3;
            }
            if (bl7) {
                ae2.a(string3, n7);
            } else {
                ae2.b(string3);
            }
            ++n5;
        }
    }



    public int d() {
        int n2 = 0;
        int n3 = this.b.a;
        Object[] objectArray = this.b.a();
        for (int i2 = 0; i2 < n3; ++i2) {
            e e2 = (e)objectArray[i2];
            if (e2.b == 0.0) continue;
            ++n2;
        }
        return n2;
    }

    public boolean e(f f2) {
        if (this.d() != f2.d()) {
            return false;
        }
        int n2 = this.b.a;
        Object[] objectArray = this.b.a();
        for (int i2 = 0; i2 < n2; ++i2) {
            e e2 = (e)objectArray[i2];
            double d2 = f2.a(e2.a);
            if (com.corrodinggames.rts.gameFramework.f.b(e2.b, d2)) continue;
            return false;
        }
        return true;
    }






}

