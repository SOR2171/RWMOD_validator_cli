package android.graphics;

public final class Rect {
    public int a;
    public int b;
    public int c;
    public int d;

    public Rect() {}
    public Rect(int a, int b, int c, int d) { this.a = a; this.b = b; this.c = c; this.d = d; }
    public Rect(Rect r) { this.a = r.a; this.b = r.b; this.c = r.c; this.d = r.d; }

    public final boolean a() { return a >= c || b >= d; }
    public final int b() { return c - a; }
    public final int c() { return d - b; }
    public final int d() { return (a + c) >> 1; }
    public final int e() { return (b + d) >> 1; }
    public final float f() { return (a + c) * 0.5f; }
    public final float g() { return (b + d) * 0.5f; }
    public void h() { a = b = c = d = 0; }
    public void a(int a, int b, int c, int d) { this.a = a; this.b = b; this.c = c; this.d = d; }
    public void a(Rect r) { this.a = r.a; this.b = r.b; this.c = r.c; this.d = r.d; }
    public void a(int dx, int dy) { a += dx; b += dy; c += dx; d += dy; }
    public boolean b(int x, int y) { return a < c && b < d && x >= a && x < c && y >= b && y < d; }
    public boolean b(Rect r) { return a < c && b < d && a <= r.a && b <= r.b && c >= r.c && d >= r.d; }
    public boolean b(int l, int t, int r, int bm) { return a < r && l < c && b < bm && t < d; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Rect)) return false;
        Rect r = (Rect) o;
        return a == r.a && b == r.b && c == r.c && d == r.d;
    }

    @Override
    public String toString() { return "Rect(" + a + ", " + b + ", " + c + ", " + d + ")"; }
}
