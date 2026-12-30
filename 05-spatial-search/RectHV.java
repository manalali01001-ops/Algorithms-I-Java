
public class RectHV {

    private final double xmin;
    private final double ymin;
    private final double xmax;
    private final double ymax;

    public RectHV(double xmin, double ymin,
                  double xmax, double ymax) {

        if (Double.isNaN(xmin) || Double.isNaN(ymin)
                || Double.isNaN(xmax) || Double.isNaN(ymax)
                || Double.isInfinite(xmin) || Double.isInfinite(ymin)
                || Double.isInfinite(xmax) || Double.isInfinite(ymax)) {
            throw new IllegalArgumentException();
        }

        if (xmin > xmax || ymin > ymax) {
            throw new IllegalArgumentException();
        }

        this.xmin = xmin;
        this.ymin = ymin;
        this.xmax = xmax;
        this.ymax = ymax;
    }

    public double xmin() {
        return xmin;
    }

    public double ymin() {
        return ymin;
    }

    public double xmax() {
        return xmax;
    }

    public double ymax() {
        return ymax;
    }

    public boolean contains(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException();
        }

        return p.x() >= xmin && p.x() <= xmax
                && p.y() >= ymin && p.y() <= ymax;
    }

    public boolean intersects(RectHV that) {
        if (that == null) {
            throw new IllegalArgumentException();
        }

        return this.xmax >= that.xmin
                && this.xmin <= that.xmax
                && this.ymax >= that.ymin
                && this.ymin <= that.ymax;
    }

    public double distanceSquaredTo(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException();
        }

        double dx = 0.0;
        double dy = 0.0;

        if (p.x() < xmin) {
            dx = xmin - p.x();
        } else if (p.x() > xmax) {
            dx = p.x() - xmax;
        }

        if (p.y() < ymin) {
            dy = ymin - p.y();
        } else if (p.y() > ymax) {
            dy = p.y() - ymax;
        }

        return dx * dx + dy * dy;
    }

    public double distanceTo(Point2D p) {
        return Math.sqrt(distanceSquaredTo(p));
    }

    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }

        if (that == null || this.getClass() != that.getClass()) {
            return false;
        }

        RectHV other = (RectHV) that;

        return this.xmin == other.xmin
                && this.ymin == other.ymin
                && this.xmax == other.xmax
                && this.ymax == other.ymax;
    }

    public String toString() {
        return "[" + xmin + ", " + xmax + "] x ["
                + ymin + ", " + ymax + "]";
    }

    public void draw() {
        throw new UnsupportedOperationException();
    }
}
