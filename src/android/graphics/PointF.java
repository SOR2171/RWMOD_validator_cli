package android.graphics;

public class PointF {
    public float a;
    public float b;

    public PointF() {}
    public PointF(float a, float b) { this.a = a; this.b = b; }
    public final void a(float a, float b) { this.a = a; this.b = b; }
    public final void a(PointF p) { this.a = p.a; this.b = p.b; }
    public final void b(float dx, float dy) { this.a += dx; this.b += dy; }
}
