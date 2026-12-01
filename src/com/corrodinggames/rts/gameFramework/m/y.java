package com.corrodinggames.rts.gameFramework.m;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

public class y {
    private static final e fallback = new e(32, 32);

    public e a(InputStream in, boolean premultiply) {
        if (in == null) {
            throw new RuntimeException("loadImage: stream is null");
        }
        try {
            ImageInputStream iis = ImageIO.createImageInputStream(in);
            if (iis == null) {
                throw new RuntimeException("Failed to create ImageInputStream (invalid image?)");
            }
            try {
                Iterator<ImageReader> readers = ImageIO.getImageReaders(iis);
                if (!readers.hasNext()) {
                    throw new RuntimeException("Unsupported or corrupt image format");
                }
                ImageReader reader = readers.next();
                try {
                    reader.setInput(iis, true, true);
                    int w = reader.getWidth(0);
                    int h = reader.getHeight(0);
                    return new e(w, h);
                } finally {
                    reader.dispose();
                }
            } finally {
                iis.close();
            }
        } catch (IOException ex) {
            throw new RuntimeException("Failed to decode image: " + ex.getMessage(), ex);
        }
    }

    public void e() {}
    public e r() { return fallback; }
    public e a(int w, int h, boolean b) { return new e(w, h); }
    public e b(int w, int h, boolean b) { return new e(w, h); }
    public void a(e img, float x, float y, Paint p) {}
    public void a(e img, Rect src, Rect dst, Paint p) {}
    public void a(e img, Rect src, RectF dst, Paint p) {}
    public void b(e img, Rect src, Rect dst, Paint p) {}
    public void a(e img, float x, float y, float angle, Paint p) {}
    public void a(e img, Rect src, float x, float y, float angle, Paint p) {}
    public void a(float x1, float y1, float x2, float y2, Paint p) {}
    public void a(float x1, float y1, float x2, float y2, int color) {}
    public void a(float x, float y, float r, Paint p) {}
    public void a(Rect r, Paint p) {}
    public void a(RectF r, Paint p) {}
    public void b(Rect r, Paint p) {}
    public void k() {}
    public void l() {}
    public void i() {}
    public void j() {}
    public void a(float sx, float sy) {}
    public void a(float sx, float sy, float px, float py) {}
    public void a(float angle, float px, float py) {}
    public void b(float dx, float dy) {}
}
