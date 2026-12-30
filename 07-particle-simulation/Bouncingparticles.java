
import edu.princeton.cs.algs4.StdDraw;

public class Bouncingparticles {

    public static void main(String[] args) {

        int n = 100;

        Particles[] balls = new Particles[n];

        for (int i = 0; i < n; i++) {

            // Random molecular weight between 2 and 44
            double molecularWeight = 2 + Math.random() * 42;

            balls[i] = new Particles(molecularWeight);
        }

        while (true) {

            StdDraw.clear();

            for (int i = 0; i < n; i++) {

                balls[i].move(0.5);
                balls[i].draw();
            }

            StdDraw.show(50);
        }
    }
}
