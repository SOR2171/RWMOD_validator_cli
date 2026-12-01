package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.gameFramework.l;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class j extends InputStream {
    InputStream a;
    String b;
    String c;
    boolean d;
    String e;

    public boolean a() {
        return this.a instanceof FileInputStream;
    }

    public FileDescriptor b() throws IOException {
        if (this.a instanceof FileInputStream) {
            return ((FileInputStream)this.a).getFD();
        }
        throw new RuntimeException("AssetInputStream: unexpected stream for: " + this.b);
    }

    private j() {
    }

    public j(InputStream inputStream, String string2, String string3) throws FileNotFoundException {
        if (inputStream == null) {
            throw new FileNotFoundException();
        }
        this.a = inputStream;
        this.b = string2;
        this.c = string3;
        this.e = l.U();
    }

    public j(FileInputStream fileInputStream, String string2) throws FileNotFoundException {
        if (fileInputStream == null) {
            throw new FileNotFoundException();
        }
        this.a = fileInputStream;
        this.b = string2;
        this.e = l.U();
    }

    public j(InputStream inputStream, String string2) throws FileNotFoundException {
        if (inputStream == null) {
            throw new FileNotFoundException();
        }
        this.a = inputStream;
        this.b = string2;
        this.e = l.U();
    }

    public long c() {
        if (!l.av()) {
            return -1L;
        }
        if (this.b == null) {
            return -2L;
        }
        File file = new File(this.b);
        return file.lastModified();
    }

    public String d() {
        return this.b;
    }

    @Override
    public int available() throws IOException {
        return this.a.available();
    }

    @Override
    public void close() throws IOException {
        this.d = true;
        this.a.close();
    }

    @Override
    public boolean equals(Object object) {
        return this.a.equals(object);
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public void mark(int n2) {
        this.a.mark(n2);
    }

    @Override
    public boolean markSupported() {
        return this.a.markSupported();
    }

    @Override
    public int read() throws IOException {
        return this.a.read();
    }

    @Override
    public int read(byte[] byArray, int n2, int n3) throws IOException {
        return this.a.read(byArray, n2, n3);
    }

    @Override
    public int read(byte[] byArray) throws IOException {
        return this.a.read(byArray);
    }

    @Override
    public void reset() throws IOException {
        this.a.reset();
    }

    @Override
    public long skip(long l2) throws IOException {
        return this.a.skip(l2);
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}
