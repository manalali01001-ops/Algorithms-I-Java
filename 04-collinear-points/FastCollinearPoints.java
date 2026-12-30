import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdOut;


public class FastCollinearPoints {

    private final LineSegment[] segments;

    public FastCollinearPoints(Point[] points) {
        if (points == null) {
            throw new IllegalArgumentException();
        }
        Point[] copy = points.clone();
        for (Point p : copy) {
            if (p == null) {
                throw new IllegalArgumentException();
            }
        }
        Arrays.sort(copy);
        for (int i = 1; i < copy.length; i++) {
            if (copy[i].compareTo(copy[i - 1]) == 0) {
                throw new IllegalArgumentException();
            }
        }
        List<LineSegment> found = new ArrayList<>();
        for (int i = 0; i < copy.length; i++) {
            Point origin = copy[i];
            Point[] bySlope = copy.clone();
            Arrays.sort(bySlope, origin.slopeOrder());

            int start = 1;
            while (start < bySlope.length) {
                int end = start + 1;
                double slope = origin.slopeTo(bySlope[start]);
                while (end < bySlope.length &&
                       Double.compare(slope,
                       origin.slopeTo(bySlope[end])) == 0) {

                    end++;
                }
                if (end - start >= 3) {
                    Point min = bySlope[start];
                    Point max = bySlope[start];
                    for (int j = start + 1; j < end; j++) {
                        if (bySlope[j].compareTo(min) < 0) {
                            min = bySlope[j];
                        }
                        if (bySlope[j].compareTo(max) > 0) {
                            max = bySlope[j];
                        }
                    }
                    if (origin.compareTo(min) < 0) {
                        found.add(new LineSegment(origin, max));
                    }
                }
                start = end;
            }
        }
        segments = found.toArray(new LineSegment[0]);
    }

    public int numberOfSegments() {
        return segments.length;
    }
    public LineSegment[] segments() {
        return segments.clone();
    }
 public static void main(String[] args) {
    In in = new In(args[0]);
    int n = in.readInt();
    Point[] points = new Point[n];
    for (int i = 0; i < n; i++) {
        int x = in.readInt();
        int y = in.readInt();
        points[i] = new Point(x, y);
    }
    FastCollinearPoints collinear = new FastCollinearPoints(points);
    System.out.println("Number of segments: " + collinear.numberOfSegments());

    for (LineSegment segment : collinear.segments()) {
        System.out.println(segment);
    }
}
}
