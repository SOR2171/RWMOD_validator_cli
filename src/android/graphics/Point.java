package android.graphics;

public class Point {
    public int a;
    public int b;

    public Point() {}
    public Point(int a, int b) { this.a = a; this.b = b; }
    public void a(int a, int b) { this.a = a; this.b = b; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point)) return false;
        Point p = (Point) o;
        return this.a == p.a && this.b == p.b;
    }

    @Override
    public int hashCode() { return 31 * a + b; }

    @Override
    public String toString() { return "Point(" + a + ", " + b + ")"; }
}
