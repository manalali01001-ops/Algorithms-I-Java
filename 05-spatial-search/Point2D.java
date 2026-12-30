
import java.util.Comparator;

public class Point2D implements Comparable<Point2D> {

    private final double x;
    private final double y;

    public Point2D(double x, double y) {
        if (Double.isNaN(x) || Double.isNaN(y)
                || Double.isInfinite(x) || Double.isInfinite(y)) {
            throw new IllegalArgumentException();
        }

        this.x = x;
        this.y = y;
    }

    public double x() {
        return x;
    }

    public double y() {
        return y;
    }

    public double distanceSquaredTo(Point2D that) {
        if (that == null) {
            throw new IllegalArgumentException();
        }

        double dx = this.x - that.x;
        double dy = this.y - that.y;

        return dx * dx + dy * dy;
    }

    public double distanceTo(Point2D that) {
        return Math.sqrt(distanceSquaredTo(that));
    }

    public int compareTo(Point2D that) {
        if (this.y < that.y) return -1;
        if (this.y > that.y) return 1;
        if (this.x < that.x) return -1;
        if (this.x > that.x) return 1;

        return 0;
    }

    public boolean equals(Object that) {
        if (this == that) return true;

        if (that == null || this.getClass() != that.getClass()) {
            return false;
        }

        Point2D other = (Point2D) that;

        return this.x == other.x && this.y == other.y;
    }

    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }

    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public void draw() {
        // Drawing is provided by Princeton's library.
        throw new UnsupportedOperationException(
            "Use Princeton's Point2D for drawing."
        );
    }

    public static final Comparator<Point2D> X_ORDER =
        new Comparator<Point2D>() {
            public int compare(Point2D p1, Point2D p2) {
                int cmp = Double.compare(p1.x, p2.x);
                if (cmp != 0) return cmp;
                return Double.compare(p1.y, p2.y);
            }
        };

    public static final Comparator<Point2D> Y_ORDER =
        new Comparator<Point2D>() {
            public int compare(Point2D p1, Point2D p2) {
                int cmp = Double.compare(p1.y, p2.y);
                if (cmp != 0) return cmp;
                return Double.compare(p1.x, p2.x);
            }
        };

    public static final Comparator<Point2D> R_ORDER =
        new Comparator<Point2D>() {
            public int compare(Point2D p1, Point2D p2) {
                return Double.compare(
                    p1.distanceSquaredTo(new Point2D(0, 0)),
                    p2.distanceSquaredTo(new Point2D(0, 0))
                );
            }
        };
}
