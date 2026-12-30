
import edu.princeton.cs.algs4.StdDraw;

public class Particles {

    private double x, y;
    private double vx, vy;
    private double radius;
    private double molecularWeight;

    public Particles(double molecularWeight) {

        this.molecularWeight = molecularWeight;

        x = radius + Math.random() * (1 - 2 * radius);
        y = radius + Math.random() * (1 - 2 * radius);

        radius = 0.015;

        double speed = 0.15 / Math.sqrt(molecularWeight);

        double angle = Math.random() * 2 * Math.PI;

        vx = speed * Math.cos(angle);
        vy = speed * Math.sin(angle);
    }

    public void move(double dt) {

        x += vx * dt;
        y += vy * dt;

        if (x + radius >= 1 || x - radius <= 0) {
            vx = -vx;
        }

        if (y + radius >= 1 || y - radius <= 0) {
            vy = -vy;
        }
    }

    public void draw() {
        StdDraw.filledCircle(x, y, radius);
    }
}
