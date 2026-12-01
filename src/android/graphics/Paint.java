package android.graphics;

public class Paint {
    public int n = -1;
    public Paint$Style m = Paint$Style.a;
    public Paint$Align p = Paint$Align.a;
    public float q = 16.0f;

    public Paint() {}

    public void b(int color) { this.n = color; }
    public int f() { return (this.n >>> 24); }
    public void c(int alpha) {}
    public void a(float strokeWidth) {}
    public void a(int a, int r, int g, int b) { this.n = Color.a(a, r, g, b); }
}
