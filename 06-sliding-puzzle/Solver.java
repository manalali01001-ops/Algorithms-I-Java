
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.Stack;
import edu.princeton.cs.algs4.StdOut;

public class Solver {
    private final boolean solvable;
    private final SearchNode solutionNode;
    private static class SearchNode implements Comparable<SearchNode> {
        private final Board board;
        private final int moves;
        private final SearchNode previous;
        private final int manhattan;
        public SearchNode(Board board, int moves, SearchNode previous) {
            this.board = board;
            this.moves = moves;
            this.previous = previous;
            this.manhattan = board.manhattan();
        }
        public int priority() {
            return moves + manhattan;
        }
        @Override
        public int compareTo(SearchNode other) {
            int comparison = Integer.compare(this.priority(), other.priority());

            if (comparison != 0) {
                return comparison;
            }
            return Integer.compare(this.manhattan, other.manhattan);
        }
    }
    public Solver(Board initial) {
        if (initial == null) {
            throw new IllegalArgumentException();
        }
        MinPQ<SearchNode> pq = new MinPQ<>();
        MinPQ<SearchNode> twinPQ = new MinPQ<>();
        pq.insert(new SearchNode(initial, 0, null));
        twinPQ.insert(new SearchNode(initial.twin(), 0, null));
        SearchNode result = null;
        boolean foundSolution = false;
        while (true) {
            SearchNode current = pq.delMin();
            if (current.board.isGoal()) {
                result = current;
                foundSolution = true;
                break;
            }
            for (Board neighbor : current.board.neighbors()) {
                if (current.previous == null ||
                    !neighbor.equals(current.previous.board)) {
                    pq.insert(new SearchNode(
                        neighbor,
                        current.moves + 1,
                        current
                    ));
                }
            }
            SearchNode twinCurrent = twinPQ.delMin();
            if (twinCurrent.board.isGoal()) {
                break;
            }
            for (Board neighbor : twinCurrent.board.neighbors()) {
                if (twinCurrent.previous == null ||
                    !neighbor.equals(twinCurrent.previous.board)) {
                    twinPQ.insert(new SearchNode(
                        neighbor,
                        twinCurrent.moves + 1,
                        twinCurrent
                    ));
                }
            }
        }
        solvable = foundSolution;
        solutionNode = result;
    }
    public boolean isSolvable() {
        return solvable;
    }
    public int moves() {
        if (!solvable) {
            return -1;
        }
        return solutionNode.moves;
    }
    public Iterable<Board> solution() {
        if (!solvable) {
            return null;
        }
        Stack<Board> path = new Stack<>();
        SearchNode current = solutionNode;

        while (current != null) {
            path.push(current.board);
            current = current.previous;
        }
        return path;
    }
    public static void main(String[] args) {
        In in = new In(args[0]);

        int n = in.readInt();
        int[][] tiles = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                tiles[i][j] = in.readInt();
            }
        }
        Board initial = new Board(tiles);
        Solver solver = new Solver(initial);
        if (!solver.isSolvable()) {
            StdOut.println("No solution possible");
        } else {
            StdOut.println("Minimum number of moves = " + solver.moves());

            for (Board board : solver.solution()) {
                StdOut.println(board);
            }
        }
    }
}
