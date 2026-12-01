package android.graphics;

public final class Rect {
    public int a;
    public int b;
    public int c;
    public int d;

    public Rect() {}
    public Rect(int a, int b, int c, int d) { this.a = a; this.b = b; this.c = c; this.d = d; }

    public void a(int a, int b, int c, int d) { this.a = a; this.b = b; this.c = c; this.d = d; }
    public void a(Rect r) { this.a = r.a; this.b = r.b; this.c = r.c; this.d = r.d; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Rect)) return false;
        Rect r = (Rect) o;
        return a == r.a && b == r.b && c == r.c && d == r.d;
    }

    @Override
    public String toString() { return "Rect(" + a + ", " + b + ", " + c + ", " + d + ")"; }
}
