import java.util.Comparator;
import edu.princeton.cs.algs4.StdDraw;

public class Point implements Comparable<Point> {

    private final int x; 
    private final int y;   

    public Point(int x, int y) {

        this.x = x;
        this.y = y;
    }

    public void draw() {
        StdDraw.point(x, y);
    }

    public void drawTo(Point that) {
        StdDraw.line(this.x, this.y, that.x, that.y);
    }

    public double slopeTo(Point that) {
        if (this.x == that.x) {
             return Double.POSITIVE_INFINITY;
        }
        if (this.y == that.y && this.x == that.x) {
             return Double.NEGATIVE_INFINITY;
        }
        if (this.y == that.y) {
            return +0.0;
        }
        return (double) (that.y - this.y) / (that.x - this.x);
    }

    public int compareTo(Point that) {
        if (that.y < this.y) {
            return -1;
        }
        if (that.y == this.y && that.x < this.x) {
            return -1;
        }
        if (that.y == this.y && that.x == this.x) {
            return 0;
        }
        if (that.y == this.y && that.x > this.x) {
            return 1;
        }
        return 1;
    }

    /**
     * Compares two points by the slope they make with this point.
     * The slope is defined as in the slopeTo() method.
     *
     * @return the Comparator that defines this ordering on points
     */
    public Comparator<Point> slopeOrder() {

    return new Comparator<Point>() {

        public int compare(Point p1, Point p2) {
            double slope1 =slopeTo(p1);
            double slope2 = slopeTo(p2);
            return Double.compare(slope1, slope2);
        }
    };
}
  
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public static void main(String[] args) {

    Point p = new Point(1, 1);

    Point a = new Point(3, 3);
    Point b = new Point(4, 2);
    Point c = new Point(1, 5);

    System.out.println(p.slopeTo(a));
    System.out.println(p.slopeTo(b));
    System.out.println(p.slopeTo(c));

    System.out.println(a.compareTo(b));

    Comparator<Point> comparator = p.slopeOrder();

    System.out.println(comparator.compare(a, b));
}
}