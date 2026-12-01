/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.gameFramework;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.gameFramework.e.a;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.w;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

public final class f {
    static final Random a;
    static final Random b;
    public static final PointF c;
    private static final byte[] j;
    static final PointF d;
    static final PointF e;
    static final PointF f;
    static final PointF g;
    static final PointF h;
    private static final char[] k;
    private static final float[] l;
    private static final float[] m;
    private static final float[] n;
    private static final float[] o;
    private static final float[] p;
    private static final float[] q;
    private static final float[] r;
    private static final float[] s;
    static int i;
    private static final float[] t;
    private static final float[] u;




    public static final strictfp float b(am am2, float f2, float f3, int n2) {
        return (float)com.corrodinggames.rts.gameFramework.f.a((w)am2, (int)(f2 * 1000.0f), (int)(f3 * 1000.0f), n2) * 0.001f;
    }

    public static final strictfp int a(w w2, int n2, int n3, int n4) {
        l l2 = com.corrodinggames.rts.gameFramework.l.B();
        if (n2 >= n3) {
            if (n2 > n3) {
                com.corrodinggames.rts.gameFramework.l.b("min>max");
            }
            return n2;
        }
        int n5 = l2.bx + 1;
        int n6 = l2.bJ;
        n6 = (int)((long)n6 + w2.eh * 1313L);
        n6 = (int)((float)n6 + w2.eo * 13.0f);
        n6 = (int)((float)n6 + w2.ep * 13.0f);
        n6 = (int)((float)n6 + w2.eo * 130.0f);
        n6 = (int)((float)n6 + w2.ep * 130.0f);
        if (w2 instanceof am) {
            int n7 = ((am)w2).bC;
            n6 += n7 * 13131;
            n6 += n7 * n5;
        }
        n6 += n4 * 133 * n3;
        n6 = (int)((long)n6 + ((long)n4 * w2.eh + (long)n4));
        n6 += n4 * (n5 * 1313);
        n6 += n5 * 13 + n5 % 10;
        if ((n6 %= n3 - n2) < 0) {
            n6 = -n6;
        }
        return n6 += n2;
    }


    public static final strictfp float b(float f2, float f3, int n2) {
        return (float)com.corrodinggames.rts.gameFramework.f.a((int)(f2 * 1000.0f), (int)(f3 * 1000.0f), n2) / 1000.0f;
    }

    public static final strictfp int a(int n2, int n3, int n4) {
        l l2 = com.corrodinggames.rts.gameFramework.l.B();
        if (n2 >= n3) {
            if (n2 > n3) {
                com.corrodinggames.rts.gameFramework.l.b("min>max");
            }
            return n2;
        }
        int n5 = n3 - n2;
        int n6 = l2.bJ;
        n6 += n4 * 133333333 * n5;
        n6 += n4 * 13131313;
        n6 += n4 * (l2.bx * 13131313);
        n6 += l2.bx * 1313131313 + l2.bx % 10;
        if ((n6 %= n5) < 0) {
            n6 = -n6;
        }
        if ((n6 += n2) < n2 || n6 > n3) {
            com.corrodinggames.rts.gameFramework.l.b("notRandInt number not in range: " + n6 + " min:" + n2 + " max:" + n3);
        }
        return n6;
    }


    public static final strictfp void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        int n2;
        byte[] byArray = new byte[8192];
        while ((n2 = inputStream.read(byArray)) != -1) {
            outputStream.write(byArray, 0, n2);
        }
    }

    public static final strictfp String a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byArray = new byte[8192];
        try {
            int n2;
            while ((n2 = inputStream.read(byArray)) != -1) {
                byteArrayOutputStream.write(byArray, 0, n2);
            }
            byteArrayOutputStream.close();
            inputStream.close();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return byteArrayOutputStream.toString();
    }

    public static final strictfp float a(float f2) {
        return (float)StrictMath.sqrt(f2);
    }








    public static final strictfp void a(float f2, float f3, float f4, PointF pointF) {
        float f5 = com.corrodinggames.rts.gameFramework.f.j(f4);
        float f6 = com.corrodinggames.rts.gameFramework.f.k(f4);
        pointF.a -= f2;
        pointF.b -= f3;
        float f7 = pointF.a * f6 - pointF.b * f5;
        float f8 = pointF.a * f5 + pointF.b * f6;
        pointF.a = f7 + f2;
        pointF.b = f8 + f3;
    }

    public static final strictfp float a(float f2, float f3, float f4, float f5) {
        return (f2 - f4) * (f2 - f4) + (f3 - f5) * (f3 - f5);
    }

    public static final strictfp float b(float f2, float f3, float f4, float f5) {
        return (float)StrictMath.sqrt((f2 - f4) * (f2 - f4) + (f3 - f5) * (f3 - f5));
    }



    public static final strictfp float a(float f2, boolean bl2) {
        if (bl2) {
            while (f2 > 360.0f || f2 < 0.0f) {
                if (f2 > 360.0f) {
                    f2 -= 360.0f;
                }
                if (!(f2 < 0.0f)) continue;
                f2 += 360.0f;
            }
        } else {
            while (f2 > 180.0f || f2 < -180.0f) {
                if (f2 > 180.0f) {
                    f2 -= 360.0f;
                }
                if (!(f2 < -180.0f)) continue;
                f2 += 360.0f;
            }
        }
        return f2;
    }

    public static final strictfp float c(float f2, float f3, float f4) {
        float f5 = (f3 %= 360.0f) - (f2 %= 360.0f);
        if (f5 > 180.0f) {
            f5 -= 360.0f;
        }
        if (f5 < -180.0f) {
            f5 += 360.0f;
        }
        if (f5 > f4) {
            return f4;
        }
        if (f5 < -f4) {
            return -f4;
        }
        return f5;
    }

    public static final strictfp float d(float f2, float f3, float f4, float f5) {
        return com.corrodinggames.rts.gameFramework.f.b(com.corrodinggames.rts.gameFramework.f.i(f5 - f3, f4 - f2));
    }









    public static final strictfp float b(float f2) {
        return f2 * 57.29578f;
    }


    public static final strictfp double a(double d2) {
        return d2 < 0.0 ? -d2 : d2;
    }

    public static final strictfp float c(float f2) {
        return f2 < 0.0f ? -f2 : f2;
    }


    public static final strictfp int b(int n2, int n3) {
        return n2 > n3 ? n2 : n3;
    }
















    public static strictfp String b(double d2) {
        if (d2 == (double)((int)d2)) {
            return "" + (int)d2;
        }
        return "" + d2;
    }

    public static strictfp String g(float f2) {
        return com.corrodinggames.rts.gameFramework.f.a(f2, 2);
    }


    public static strictfp String a(float f2, int n2) {
        if (f2 == (float)((int)f2)) {
            return "" + (int)f2;
        }
        return com.corrodinggames.rts.gameFramework.f.b((double)f2, n2);
    }

    public static strictfp String a(double d2, int n2) {
        if (d2 == (double)((int)d2)) {
            return "" + (int)d2;
        }
        return com.corrodinggames.rts.gameFramework.f.b(d2, n2);
    }


    public static strictfp String b(double d2, int n2) {
        String string2 = "" + d2;
        int n3 = string2.indexOf(".");
        if (n3 == -1) {
            return string2;
        }
        if (string2.indexOf("E") != -1) {
            return String.format("%." + n2 + "f", d2);
        }
        int n4 = n3 + n2 + 1;
        if (n4 > string2.length()) {
            n4 = string2.length();
        }
        string2 = string2.substring(0, n4);
        return string2;
    }

    public static strictfp String a(String string2, int n2) {
        if (string2 == null) {
            return null;
        }
        if (string2.length() < n2) {
            return string2;
        }
        return string2.substring(0, Math.min(string2.length(), n2));
    }

    public static strictfp String b(String string2, int n2) {
        if (string2 == null) {
            return null;
        }
        if (string2.length() < n2) {
            return string2;
        }
        if ((n2 -= 3) < 1) {
            n2 = 1;
        }
        return string2.substring(0, Math.min(string2.length(), n2)) + "...";
    }





    public static strictfp String e(String string2) {
        return com.corrodinggames.rts.gameFramework.f.a(com.corrodinggames.rts.gameFramework.f.f(string2));
    }

    static strictfp byte[] f(String string2) {
        MessageDigest messageDigest = null;
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw new RuntimeException(noSuchAlgorithmException);
        }
        messageDigest.reset();
        return messageDigest.digest(string2.getBytes());
    }

    static strictfp String a(byte[] byArray) {
        return String.format("%0" + byArray.length * 2 + "X", new BigInteger(1, byArray));
    }

















    public static final strictfp String h(String string2) {
        if (string2.contains("\\")) {
            string2 = string2.replace('\\', '/');
        }
        File file = new File(string2);
        return file.getParent();
    }







    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */



    public static final strictfp String b(Exception exception) {
        return com.corrodinggames.rts.gameFramework.f.a(exception, false);
    }

    public static final strictfp String a(Exception exception, boolean bl2) {
        Object object;
        String string2 = exception.getMessage();
        if (string2 == null) {
            string2 = exception.getClass().getName();
        } else {
            boolean bl3 = false;
            if (exception instanceof NumberFormatException) {
                bl3 = true;
            }
            if (exception instanceof ArrayIndexOutOfBoundsException) {
                bl3 = true;
            }
            if (bl3 || bl2) {
                string2 = exception.getClass().getName() + " - " + string2;
            }
        }
        if (string2 != null && string2.startsWith("java.io.IOException")) {
            string2 = string2.substring("java.io.".length());
        }
        Object object2 = exception;
        while (object2 != null && (object = ((Throwable)object2).getCause()) != null && object != exception && object != object2) {
            object2 = object;
        }
        object = null;
        if (object2 != null && object2 != exception) {
            object = ((Throwable)object2).getMessage();
            if (object == null) {
                object = object2.getClass().getName();
            }
            boolean bl4 = true;
            if (((String)object).equals(string2)) {
                bl4 = false;
            }
            if (string2 != null && string2.contains((CharSequence)object)) {
                bl4 = false;
            }
            if (bl4) {
                string2 = string2 + " caused by (" + (String)object + ")";
            }
        }
        return string2;
    }



    public static strictfp String k(String string2) {
        File file = new File(string2);
        return file.getName();
    }

    public static strictfp String b(String string2, String string3) {
        if (string3.startsWith("/") || string3.startsWith("\\")) {
            string3 = string3.substring(1);
        }
        if (string2.endsWith("/")) {
            return string2 + string3;
        }
        if (string2.endsWith("\\")) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        return string2 + "/" + string3;
    }

    public static strictfp String a(CharSequence charSequence, Iterable<String> iterable) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl2 = true;
        for (String string2 : iterable) {
            if (bl2) {
                bl2 = false;
            } else {
                stringBuilder.append(charSequence);
            }
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }


    public static strictfp Long m(String string2) {
        try {
            return Long.valueOf(string2);
        }
        catch (NumberFormatException numberFormatException) {
            com.corrodinggames.rts.gameFramework.l.e(numberFormatException.toString());
            return null;
        }
    }




    public static final strictfp float i(float f2, float f3) {
        try {
            if (f3 >= 0.0f) {
                if (f2 >= 0.0f) {
                    if (f3 >= f2) {
                        return l[(int)((double)(1024.0f * f2 / f3) + 0.5)];
                    }
                    return m[(int)((double)(1024.0f * f3 / f2) + 0.5)];
                }
                if (f3 >= -f2) {
                    return n[(int)((double)(-1024.0f * f2 / f3) + 0.5)];
                }
                return o[(int)((double)(-1024.0f * f3 / f2) + 0.5)];
            }
            if (f2 >= 0.0f) {
                if (-f3 >= f2) {
                    return p[(int)((double)(-1024.0f * f2 / f3) + 0.5)];
                }
                return q[(int)((double)(-1024.0f * f3 / f2) + 0.5)];
            }
            if (f3 <= f2) {
                return r[(int)((double)(1024.0f * f2 / f3) + 0.5)];
            }
            return s[(int)((double)(1024.0f * f3 / f2) + 0.5)];
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            if (i < 100) {
                com.corrodinggames.rts.gameFramework.l.e("atan2 slow fallback for y:" + f2 + " x:" + f3);
                ++i;
            }
            return (float)StrictMath.atan2(f2, f3);
        }
    }

    public static final strictfp float j(float f2) {
        return t[(int)(f2 * 22.755556f) & 0x1FFF];
    }

    public static final strictfp float k(float f2) {
        return u[(int)(f2 * 22.755556f) & 0x1FFF];
    }


    public static strictfp String p(String string2) {
        if (string2 == null || string2.length() < 2) {
            return null;
        }
        char c2 = string2.charAt(0);
        if (c2 != '\"' && c2 != '\'') {
            return null;
        }
        char c3 = string2.charAt(string2.length() - 1);
        if (c3 != c2) {
            return null;
        }
        boolean bl2 = false;
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 1; i2 < string2.length() - 1; ++i2) {
            char c4 = string2.charAt(i2);
            boolean bl3 = bl2;
            bl2 = false;
            if (!bl3) {
                if (c4 == '\\') {
                    bl2 = true;
                    continue;
                }
                if (c4 == c2) {
                    return null;
                }
            }
            stringBuilder.append(c4);
        }
        return stringBuilder.toString();
    }

    public static strictfp String q(String string2) {
        boolean bl2 = false;
        StringBuilder stringBuilder = new StringBuilder();
        for (char c2 : string2.toCharArray()) {
            boolean bl3 = bl2;
            bl2 = false;
            if (!bl3 && c2 == '\\') {
                bl2 = true;
                continue;
            }
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    public static final strictfp String a(String string2, String string3, String string4) {
        if (!com.corrodinggames.rts.gameFramework.f.c(string2, string3)) {
            return string2;
        }
        return string2.replace(string3, string4);
    }

    public static final strictfp boolean c(String string2, String string3) {
        return string2.indexOf(string3) > -1;
    }

    public static final strictfp boolean b(String string2, char c2) {
        return string2.indexOf(c2) > -1;
    }

    public static strictfp String[] c(String string2, char c2) {
        int n2;
        if (string2.length() == 0) {
            return new String[]{""};
        }
        int n3 = 0;
        int n4 = 0;
        while ((n2 = string2.indexOf(c2, n4)) != -1) {
            ++n3;
            n4 = n2 + 1;
        }
        if (n3 == 0) {
            return new String[]{string2};
        }
        int n5 = string2.length();
        if (n4 == n5) {
            if (n3 == n5) {
                return new String[0];
            }
            while (string2.charAt(--n4 - 1) == c2) {
            }
            n3 -= string2.length() - n4;
            n5 = n4;
        }
        String[] stringArray = new String[n3 + 1];
        n4 = 0;
        for (int i2 = 0; i2 != n3; ++i2) {
            n2 = string2.indexOf(c2, n4);
            stringArray[i2] = string2.substring(n4, n2);
            n4 = n2 + 1;
        }
        stringArray[n3] = string2.substring(n4, n5);
        return stringArray;
    }

    public static strictfp boolean r(String string2) {
        for (int i2 = 0; i2 < string2.length(); ++i2) {
            char c2 = string2.charAt(i2);
            if (Character.isDigit(c2) || c2 == '.' || c2 == '-' && i2 == 0) continue;
            return false;
        }
        return true;
    }

    public static strictfp boolean s(String string2) {
        boolean bl2 = false;
        for (int i2 = 0; i2 < string2.length(); ++i2) {
            char c2 = string2.charAt(i2);
            if (Character.isDigit(c2) || c2 == '-' && i2 == 0) continue;
            if (!bl2 && c2 == '.') {
                bl2 = true;
                continue;
            }
            return false;
        }
        return true;
    }

    public static final strictfp boolean j(float f2, float f3) {
        return com.corrodinggames.rts.gameFramework.f.c(f2 - f3) < 1.0E-4f;
    }

    public static final strictfp boolean k(float f2, float f3) {
        return com.corrodinggames.rts.gameFramework.f.c(f2 - f3) < 1.0E-7f;
    }

    public static strictfp boolean b(double d2, double d3) {
        return com.corrodinggames.rts.gameFramework.f.a(d2 - d3) < (double)1.0E-7f;
    }



    static {
        int n2;
        a = new Random();
        b = new Random();
        c = new PointF();
        j = new byte[1001];
        for (n2 = 0; n2 < j.length; ++n2) {
            com.corrodinggames.rts.gameFramework.f.j[n2] = (byte)StrictMath.round(com.corrodinggames.rts.gameFramework.f.a((float)n2));
        }
        d = new PointF();
        e = new PointF();
        f = new PointF();
        g = new PointF();
        h = new PointF();
        k = new char[36];
        for (n2 = 0; n2 < 10; ++n2) {
            com.corrodinggames.rts.gameFramework.f.k[n2] = (char)(48 + n2);
        }
        for (n2 = 10; n2 < 36; ++n2) {
            com.corrodinggames.rts.gameFramework.f.k[n2] = (char)(97 + n2 - 10);
        }
        l = new float[1025];
        m = new float[1025];
        n = new float[1025];
        o = new float[1025];
        p = new float[1025];
        q = new float[1025];
        r = new float[1025];
        s = new float[1025];
        for (n2 = 0; n2 <= 1024; ++n2) {
            float f2 = (float)n2 / 1024.0f;
            com.corrodinggames.rts.gameFramework.f.l[n2] = (float)(StrictMath.atan(f2) * 3.1415927410125732 / Math.PI);
            com.corrodinggames.rts.gameFramework.f.m[n2] = 1.5707964f - l[n2];
            com.corrodinggames.rts.gameFramework.f.n[n2] = -l[n2];
            com.corrodinggames.rts.gameFramework.f.o[n2] = l[n2] - 1.5707964f;
            com.corrodinggames.rts.gameFramework.f.p[n2] = (float)Math.PI - l[n2];
            com.corrodinggames.rts.gameFramework.f.q[n2] = l[n2] + 1.5707964f;
            com.corrodinggames.rts.gameFramework.f.r[n2] = l[n2] - (float)Math.PI;
            com.corrodinggames.rts.gameFramework.f.s[n2] = -1.5707964f - l[n2];
        }
        i = 0;
        t = new float[8192];
        u = new float[8192];
        for (n2 = 0; n2 < 8192; ++n2) {
            com.corrodinggames.rts.gameFramework.f.t[n2] = (float)StrictMath.sin(((float)n2 + 0.5f) / 8192.0f * ((float)Math.PI * 2));
            com.corrodinggames.rts.gameFramework.f.u[n2] = (float)StrictMath.cos(((float)n2 + 0.5f) / 8192.0f * ((float)Math.PI * 2));
        }
    }
}

