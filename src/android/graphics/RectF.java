package android.graphics;

public class RectF {
    public float a;
    public float b;
    public float c;
    public float d;

    public RectF() {}
    public RectF(float a, float b, float c, float d) { this.a = a; this.b = b; this.c = c; this.d = d; }
    public RectF(RectF r) { this.a = r.a; this.b = r.b; this.c = r.c; this.d = r.d; }
    public RectF(Rect r) { this.a = r.a; this.b = r.b; this.c = r.c; this.d = r.d; }

    public final boolean a() { return a >= c || b >= d; }
    public final float b() { return c - a; }
    public final float c() { return d - b; }
    public final float d() { return (a + c) * 0.5f; }
    public final float e() { return (b + d) * 0.5f; }
    public void f() { a = b = c = d = 0f; }
    public void a(float a, float b, float c, float d) { this.a = a; this.b = b; this.c = c; this.d = d; }
    public void a(RectF r) { this.a = r.a; this.b = r.b; this.c = r.c; this.d = r.d; }
    public void a(Rect r) { this.a = r.a; this.b = r.b; this.c = r.c; this.d = r.d; }
    public void a(float dx, float dy) { a += dx; b += dy; c += dx; d += dy; }
    public boolean b(float x, float y) { return a < c && b < d && x >= a && x < c && y >= b && y < d; }

    @Override
    public String toString() { return "RectF(" + a + ", " + b + ", " + c + ", " + d + ")"; }
}
