
import edu.princeton.cs.algs4.Point2D;
import edu.princeton.cs.algs4.RectHV;
import edu.princeton.cs.algs4.StdDraw;

public class KdTree {

    private Node root;
    private int size;

    private static class Node {
        private Point2D point;
        private RectHV rect;
        private Node left;
        private Node right;
        private boolean vertical;

        public Node(Point2D point, RectHV rect, boolean vertical) {
            this.point = point;
            this.rect = rect;
            this.vertical = vertical;
        }
    }

    public KdTree() {
        root = null;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void insert(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException();
        }

        root = insert(root, p, true, 0, 0, 1, 1);
    }

    private Node insert(Node node, Point2D p, boolean vertical,
                        double xmin, double ymin,
                        double xmax, double ymax) {

        if (node == null) {
            size++;
            return new Node(p,
                    new RectHV(xmin, ymin, xmax, ymax), vertical);
        }

        if (node.point.equals(p)) {
            return node;
        }

        if (node.vertical) {
            if (p.x() < node.point.x()) {
                node.left = insert(node.left, p, false,
                        xmin, ymin, node.point.x(), ymax);
            } else {
                node.right = insert(node.right, p, false,
                        node.point.x(), ymin, xmax, ymax);
            }
        } else {
            if (p.y() < node.point.y()) {
                node.left = insert(node.left, p, true,
                        xmin, ymin, xmax, node.point.y());
            } else {
                node.right = insert(node.right, p, true,
                        xmin, node.point.y(), xmax, ymax);
            }
        }

        return node;
    }

    public boolean contains(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException();
        }

        Node current = root;

        while (current != null) {
            if (current.point.equals(p)) {
                return true;
            }

            if (current.vertical) {
                if (p.x() < current.point.x()) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            } else {
                if (p.y() < current.point.y()) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }
        }

        return false;
    }

    public void draw() {
        StdDraw.setXscale(0, 1);
        StdDraw.setYscale(0, 1);
        draw(root);
    }

    private void draw(Node node) {
        if (node == null) {
            return;
        }

        if (node.vertical) {
            StdDraw.setPenColor(StdDraw.RED);
            StdDraw.setPenRadius(0.005);
            StdDraw.line(node.point.x(), node.rect.ymin(),
                    node.point.x(), node.rect.ymax());
        } else {
            StdDraw.setPenColor(StdDraw.BLUE);
            StdDraw.setPenRadius(0.005);
            StdDraw.line(node.rect.xmin(), node.point.y(),
                    node.rect.xmax(), node.point.y());
        }

        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.setPenRadius(0.01);
        node.point.draw();

        draw(node.left);
        draw(node.right);
    }

    public Iterable<Point2D> range(RectHV rect) {
        if (rect == null) {
            throw new IllegalArgumentException();
        }

        edu.princeton.cs.algs4.SET<Point2D> result =
                new edu.princeton.cs.algs4.SET<>();

        range(root, rect, result);

        return result;
    }

    private void range(Node node, RectHV rect,
                       edu.princeton.cs.algs4.SET<Point2D> result) {

        if (node == null || !rect.intersects(node.rect)) {
            return;
        }

        if (rect.contains(node.point)) {
            result.add(node.point);
        }

        range(node.left, rect, result);
        range(node.right, rect, result);
    }

    public Point2D nearest(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException();
        }

        if (root == null) {
            return null;
        }

        return nearest(root, p, root.point);
    }

    private Point2D nearest(Node node, Point2D p,
                            Point2D nearest) {

        if (node == null) {
            return nearest;
        }

        if (node.rect.distanceSquaredTo(p)
                >= p.distanceSquaredTo(nearest)) {
            return nearest;
        }

        double distance = p.distanceSquaredTo(node.point);

        if (distance < p.distanceSquaredTo(nearest)) {
            nearest = node.point;
        }

        Node first;
        Node second;

        if (node.vertical) {
            if (p.x() < node.point.x()) {
                first = node.left;
                second = node.right;
            } else {
                first = node.right;
                second = node.left;
            }
        } else {
            if (p.y() < node.point.y()) {
                first = node.left;
                second = node.right;
            } else {
                first = node.right;
                second = node.left;
            }
        }

        nearest = nearest(first, p, nearest);
        nearest = nearest(second, p, nearest);

        return nearest;
    }
}
