package com.corrodinggames.rts.gameFramework.m;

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
}
