# Algorithms, I

A collection of Java exercises covering data structures, algorithms, and simulations. Each project lives in its own folder under `projects/`.

## Projects

| Project | Contents |
| --- | --- |
| [Java basics](projects/01-java-basics/) | Introductory console programs. |
| [Percolation](projects/02-percolation/) | Grid connectivity and Monte Carlo estimates of the percolation threshold. |
| [Queues and randomization](projects/03-queues-and-randomization/) | A deque, randomized queue, permutation client, and random word selection. |
| [Collinear points](projects/04-collinear-points/) | Point and line segment classes with brute force and fast collinearity approaches. Includes sample input. |
| [Spatial search](projects/05-spatial-search/) | Point sets, rectangles, and a 2D tree for spatial queries. |
| [Sliding puzzle](projects/06-sliding-puzzle/) | Board representation and an A* solver using Manhattan distance. |
| [Particle simulation](projects/07-particle-simulation/) | A graphical animation of moving particles. |

## Getting started

Install a Java Development Kit and obtain Princeton's `algs4.jar` from the [algs4 project](https://algs4.cs.princeton.edu/code/). Place the jar in a local `lib/` directory. It supplies the `edu.princeton.cs.algs4` classes used by several exercises.

Compile one project at a time from the repository root. For example, on macOS or Linux, compile and run the particle animation with

```sh
mkdir -p out
javac -cp lib/algs4.jar -d out projects/07-particle-simulation/*.java
java -cp "out:lib/algs4.jar" Bouncingparticles
```

On Windows, use `;` in place of `:` in the Java classpath. Some classes are supporting types rather than executable programs. Graphical exercises require a desktop display.

Compiled classes, editor settings, and the dependency jar are excluded from version control.
