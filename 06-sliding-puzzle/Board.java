import java.util.ArrayList;
import java.util.List;

public class Board {
    private final int[][] grid;

    public Board(int[][] tiles) {
        if (tiles == null) {
            throw new IllegalArgumentException();
        }

        int n = tiles.length;

        if (n == 0) {
            throw new IllegalArgumentException();
        }

        grid = new int[n][n];

        for (int row = 0; row < n; row++) {
            if (tiles[row] == null || tiles[row].length != n) {
                throw new IllegalArgumentException();
            }

            for (int col = 0; col < n; col++) {
                grid[row][col] = tiles[row][col];
            }
        }
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        int n = grid.length;

        result.append(n).append("\n");

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                result.append(String.format("%2d ", grid[row][col]));
            }
            result.append("\n");
        }

        return result.toString();
    }

    public int dimension() {
        return grid.length;
    }

    public int hamming() {
        int count = 0;
        int n = grid.length;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] != 0 &&
                    grid[row][col] != row * n + col + 1) {
                    count++;
                }
            }
        }

        return count;
    }

    public int manhattan() {
        int distance = 0;
        int n = grid.length;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                int tile = grid[row][col];

                if (tile != 0) {
                    int goalRow = (tile - 1) / n;
                    int goalCol = (tile - 1) % n;

                    distance += Math.abs(row - goalRow)
                              + Math.abs(col - goalCol);
                }
            }
        }

        return distance;
    }

    public boolean isGoal() {
        return hamming() == 0;
    }

    @Override
    public boolean equals(Object y) {
        if (this == y) {
            return true;
        }

        if (y == null || getClass() != y.getClass()) {
            return false;
        }

        Board other = (Board) y;

        if (this.dimension() != other.dimension()) {
            return false;
        }

        int n = grid.length;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] != other.grid[row][col]) {
                    return false;
                }
            }
        }

        return true;
    }

    public Iterable<Board> neighbors() {
        List<Board> neighbors = new ArrayList<>();
        int n = grid.length;
        int blankRow = -1;
        int blankCol = -1;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == 0) {
                    blankRow = row;
                    blankCol = col;
                    break;
                }
            }

            if (blankRow != -1) {
                break;
            }
        }

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for (int[] direction : directions) {
            int newRow = blankRow + direction[0];
            int newCol = blankCol + direction[1];

            if (newRow >= 0 && newRow < n &&
                newCol >= 0 && newCol < n) {

                int[][] copy = new int[n][n];

                for (int row = 0; row < n; row++) {
                    for (int col = 0; col < n; col++) {
                        copy[row][col] = grid[row][col];
                    }
                }

                copy[blankRow][blankCol] = copy[newRow][newCol];
                copy[newRow][newCol] = 0;

                neighbors.add(new Board(copy));
            }
        }

        return neighbors;
    }

    public Board twin() {
        int n = grid.length;
        int[][] copy = new int[n][n];

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                copy[row][col] = grid[row][col];
            }
        }

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n - 1; col++) {
                if (copy[row][col] != 0 && copy[row][col + 1] != 0) {
                    int temp = copy[row][col];
                    copy[row][col] = copy[row][col + 1];
                    copy[row][col + 1] = temp;

                    return new Board(copy);
                }
            }
        }

        return new Board(copy);
    }

    public static void main(String[] args) {
    }
}