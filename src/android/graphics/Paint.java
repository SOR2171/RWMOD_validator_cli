package android.graphics;

public class Paint {
    public int l;
    public int n = -1;
    public Paint$Style m = Paint$Style.a;
    public Paint$Align p = Paint$Align.a;
    public float q = 16.0f;
    private ColorFilter _r;
    private boolean y;

    public Paint() {}
    public Paint(int flags) {}
    public Paint(Paint p) {}

    public void a(boolean aa) { this.y = aa; }
    public void a(Paint$Style s) { this.m = s; }
    public void a(Paint$Align a) { this.p = a; }
    public void b(int color) { this.n = color; }
    public int e() { return this.n; }
    public float c() { return 0f; }
    public int f() { return (this.n >>> 24); }
    public void a(Paint p) { if (p != null) this.n = p.n; }
    public void c(int alpha) {}
    public void a(float strokeWidth) {}
    public void b(float textSize) { this.q = textSize; }
    public void a(int a, int r, int g, int b) { this.n = Color.a(a, r, g, b); }
    public ColorFilter a(ColorFilter cf) { this._r = cf; return cf; }
    public void a(Typeface tf) {}
}
