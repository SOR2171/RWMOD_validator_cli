/*
 * Decompiled with CFR 0.152.
 */
package com.corrodinggames.rts.gameFramework.utility;

import android.content.Context;
import com.corrodinggames.rts.gameFramework.l;
import java.io.File;
import java.util.ArrayList;

public final class i {
    private ArrayList<String> c;
    public Context a;
    boolean b = true;

    public i(Context context) {
        this.a = context;
        this.b();
    }

    public void a() {
        this.b();
    }

    public void b() {
        synchronized (this) {
            if (this.c != null) {
                return;
            }
            ArrayList<String> arrayList = new ArrayList<String>();
            File root = com.corrodinggames.rts.gameFramework.e.c.coreAssetsDir;
            if (root != null && root.isDirectory()) {
                this.a(root, "assets", arrayList);
            }
            this.c = arrayList;
        }
    }

    private void a(File dir, String prefix, ArrayList<String> out) {
        File[] files = dir.listFiles();
        if (files == null) return;
        for (File f : files) {
            String path = prefix + "/" + f.getName();
            out.add(path);
            if (f.isDirectory()) {
                this.a(f, path, out);
            }
        }
    }

    public ArrayList<String> c() {
        if (this.c == null) {
            this.b();
        }
        return this.c;
    }

    public boolean a(String string2) {
        if (string2.endsWith(File.separator)) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        string2 = string2.replace("//", "/");
        for (String string3 : this.c()) {
            if (!string3.equals(string2)) continue;
            return true;
        }
        return false;
    }

    public String[] b(String string2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        String string3 = string2;
        if (string3.endsWith(File.separator)) {
            string3 = string3.substring(0, string3.length() - 1);
        }
        for (String string4 : this.c()) {
            String string5;
            if (!string4.startsWith(string3) || (string5 = string4.substring(string3.length())).length() == 0 || string5.charAt(0) != '/' || string5.indexOf('/', 1) != -1) continue;
            String string6 = string4.substring((string3 + "/").length());
            arrayList.add(string6);
        }
        return arrayList.toArray(new String[0]);
    }
}

