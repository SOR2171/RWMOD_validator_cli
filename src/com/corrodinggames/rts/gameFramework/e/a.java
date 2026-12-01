/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.os.Build$VERSION
 */
package com.corrodinggames.rts.gameFramework.e;

import com.corrodinggames.rts.gameFramework.e.c;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.utility.j;
import java.io.File;

public class a {
    public static final c a;
    public static c b;






    public static String c() {
        return b.a();
    }

    public static void b(String string2) {
        b.a(string2);
    }



    public static String d(String string2) {
        return b.e(string2);
    }

    public static String e(String string2) {
        return b.f(string2);
    }

    public static boolean f(String string2) {
        return b.a(string2, false);
    }

    public static boolean g(String string2) {
        return b.a(string2, true);
    }

    public static String[] h(String string2) {
        return b.b(string2, false);
    }


    public static boolean i(String string2) {
        return b.g(string2);
    }



    public static j k(String string2) {
        return b.j(string2);
    }





    public static String e() {
        return b.c();
    }

    public static long m(String string2) {
        return b.l(string2);
    }


    public static boolean a(File file, File file2) {
        if (l.av() && file2.exists()) {
            file2.delete();
        }
        return file.renameTo(file2);
    }





    public static String o(String string2) {
        return b.n(string2);
    }

    public static String p(String string2) {
        return b.o(string2);
    }



    static {
        b = a = new c();
    }
}

