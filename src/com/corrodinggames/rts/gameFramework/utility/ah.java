/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.gameFramework.br;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.utility.ag;
import com.corrodinggames.rts.gameFramework.utility.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ah {
    String a = "";
    String b;
    ZipFile c;
    String[] d;
    boolean e;

    public ah(String string2, String string3) throws IOException {
        this.b = string2;
        l.g("Opening new zip at: " + string3);
        this.c = new ZipFile(string3);
        try {
            this.b();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            ag.h("Failed to open source zip with unicode encoding, attempting with ISO-8859-1");
            Charset charset = Charset.forName("ISO-8859-1");
            try {
                this.c = ah.a(string3, charset);
            }
            catch (RuntimeException runtimeException) {
                illegalArgumentException.printStackTrace();
                throw new IOException("Failed to open source zip with unicode and ISO-8859-1 encoding", runtimeException);
            }
            this.b();
        }
    }

    public void a() {
        if (!this.e) {
            this.e = true;
            if (this.c != null) {
                try {
                    this.c.close();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
    }

    public static ZipFile a(InputStream inputStream, Charset charset) throws IOException {
        throw new IOException("Streamed SAF zip not supported in standard-filesystem mode");
    }

    public static ZipFile a(String string2, Charset charset) throws IOException {
        Class[] classArray = new Class[]{String.class, Charset.class};
        Constructor constructor = null;
        try {
            constructor = ZipFile.class.getDeclaredConstructor(classArray);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            noSuchMethodException.printStackTrace();
        }
        catch (SecurityException securityException) {
            securityException.printStackTrace();
        }
        if (constructor == null) {
            throw new IOException("Failed to open source zip with unicode encoding, and no method for ISO-8859-1");
        }
        Object[] objectArray = new Object[]{string2, charset};
        try {
            return (ZipFile)constructor.newInstance(objectArray);
        }
        catch (InstantiationException instantiationException) {
            throw new IOException(instantiationException);
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new IOException(illegalAccessException);
        }
        catch (InvocationTargetException invocationTargetException) {
            throw new IOException(invocationTargetException);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new IOException(illegalArgumentException);
        }
    }

    public void b() {
        double d2;
        String[] stringArray;
        long l2 = br.a();
        ArrayList<String> arrayList = new ArrayList<String>();
        Enumeration<? extends ZipEntry> enumeration = this.c.entries();
        while (enumeration.hasMoreElements()) {
            ZipEntry entry = enumeration.nextElement();
            String string2 = entry.getName();
            if (string2 == null) {
                throw new RuntimeException("filePath==null");
            }
            arrayList.add(string2);
        }
        this.d = arrayList.toArray(new String[0]);
        this.a = "";
        stringArray = this.e("");
        if (stringArray.length == 1 && this.d(stringArray[0])) {
            this.a = stringArray[0] + "/";
            for (int i2 = 0; i2 < this.d.length; ++i2) {
                if (!this.d[i2].startsWith(this.a)) continue;
                this.d[i2] = this.d[i2].substring(this.a.length());
            }
        }
        if ((d2 = (double)br.a(l2)) > 3.0) {
            l.e("zip: buildCache for: " + this.b + ", took:" + br.a(d2));
        }
    }

    public void a(String string2) {
        l.e("Zip: " + string2);
    }

    public boolean b(String string2) {
        for (String string3 : this.d) {
            if (!string3.equals(string2)) continue;
            return true;
        }
        return false;
    }

    public boolean c(String string2) {
        for (String string3 : this.d) {
            if (!string3.equals(string2)) continue;
            return true;
        }
        for (String string3 : this.d) {
            if (!string3.equalsIgnoreCase(string2)) continue;
            return true;
        }
        return false;
    }

    public boolean d(String string2) {
        if (!string2.endsWith("/")) {
            string2 = string2 + "/";
        }
        if (string2.equals("/")) {
            return true;
        }
        for (String string3 : this.d) {
            if (!string3.contains(string2)) continue;
            return true;
        }
        return false;
    }

    public String[] e(String string2) {
        if (string2.equals("") || string2.equals("/") || string2.equals("\\")) {
            string2 = "";
        } else if (!string2.endsWith("/")) {
            string2 = string2 + "/";
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string3 : this.d) {
            String string4;
            if (!string2.equals("") && !string3.startsWith(string2) || (string4 = string3.substring(string2.length())).length() == 0 || string4.equals("..")) continue;
            if (string4.contains("/")) {
                if (arrayList.contains(string4 = string4.substring(0, string4.indexOf("/")))) continue;
                arrayList.add(string4);
                continue;
            }
            arrayList.add(string4);
        }
        return arrayList.toArray(new String[0]);
    }

    public ZipEntry f(String string2) {
        String string3 = this.a + string2;
        ZipEntry zipEntry = null;
        IllegalArgumentException illegalArgumentException = null;
        try {
            zipEntry = this.c.getEntry(string3);
        }
        catch (IllegalArgumentException illegalArgumentException2) {
            illegalArgumentException = illegalArgumentException2;
        }
        if (zipEntry == null && this.b(string2) && !this.d(string2)) {
            Enumeration<? extends ZipEntry> enumeration = this.c.entries();
            while (enumeration.hasMoreElements()) {
                ZipEntry zipEntry2;
                try {
                    zipEntry2 = enumeration.nextElement();
                }
                catch (IllegalArgumentException illegalArgumentException3) {
                    illegalArgumentException3.printStackTrace();
                    continue;
                }
                String string4 = zipEntry2.getName();
                if (!string4.equals(string3)) continue;
                return zipEntry2;
            }
            this.a("getEntry: Still did not find file after workaround");
        }
        if (illegalArgumentException != null) {
            throw new RuntimeException("Failed to decode data in zip: " + string2 + " (Check zip encoding, utf-8 is recommended)", illegalArgumentException);
        }
        return zipEntry;
    }

    public String g(String string2) {
        String string3 = string2;
        if (!string3.endsWith("/")) {
            string3 = string3 + "/";
        }
        for (String string4 : this.d) {
            if (!string4.equals(string2)) continue;
            return string4;
        }
        for (String string4 : this.d) {
            if (!string4.equals(string3)) continue;
            return string4;
        }
        for (String string4 : this.d) {
            if (!string4.equalsIgnoreCase(string2)) continue;
            return string4;
        }
        for (String string4 : this.d) {
            if (!string4.equalsIgnoreCase(string3)) continue;
            return string4;
        }
        return string2;
    }

    public long h(String string2) {
        ZipEntry zipEntry = this.f(string2);
        if (zipEntry == null) {
            this.a("getEntrySize: File not found: " + string2);
            return -1L;
        }
        return zipEntry.getSize();
    }

    public j i(String string2) {
        j j2;
        InputStream inputStream;
        ZipEntry zipEntry = this.f(string2);
        if (zipEntry == null) {
            zipEntry = this.f(this.g(string2));
        }
        if (zipEntry == null) {
            return null;
        }
        try {
            inputStream = this.c.getInputStream(zipEntry);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
        try {
            j2 = new j(inputStream, this.b + "/" + string2);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
            return null;
        }
        return j2;
    }
}

