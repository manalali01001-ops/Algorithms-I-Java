import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private boolean [][] grid;
    private int openSites = 0; 
    private int virtualTop;
    private int virtualBottom;
    private WeightedQuickUnionUF uf;
    private WeightedQuickUnionUF ufFull;

    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException();
        }
        grid = new boolean[n][n];
        uf = new WeightedQuickUnionUF(n*n +2);
        ufFull = new WeightedQuickUnionUF(n * n + 1);
        virtualTop = n*n;
        virtualBottom = n*n +1;
    }
    public void open(int row, int col) {
        if (row<1 || row>grid.length || col<1 || col>grid.length) {
            throw new IllegalArgumentException();
        }
        if (!grid[row-1][col-1]) {
            grid[row-1][col-1] = true;
            openSites++;

        if (row==1) {
            uf.union((row -1) * grid.length + (col-1), virtualTop);
            ufFull.union((row -1) * grid.length + (col-1), virtualTop);
        } // connect virtual top

        if (row== grid.length) {
            uf.union((row -1) * grid.length + (col-1), virtualBottom);
        } // connect virtual bottom

        if (col > 1 && isOpen(row, col - 1)) {
            uf.union((row - 1) * grid.length + (col - 1),
             (row - 1) * grid.length + (col - 2));
            ufFull.union((row - 1) * grid.length + (col - 1),
             (row - 1) * grid.length + (col - 2));
        } // left neighbor

        if (col < grid.length && isOpen(row, col + 1)) {
            uf.union((row - 1) * grid.length + (col - 1),
             (row - 1) * grid.length + col);
            ufFull.union((row - 1) * grid.length + (col - 1),
             (row - 1) * grid.length + col);
        } // right neighbor

        if (row > 1 && isOpen(row-1, col)) {
            uf.union((row-1) * grid.length + (col -1), 
                    (row-2)* grid.length + (col-1));
            ufFull.union((row-1) * grid.length + (col -1), 
                    (row-2)* grid.length + (col-1));
        } // upper neighbor

        if (row < grid.length && isOpen(row +1, col)) {
            uf.union((row-1) * grid.length + (col -1), 
                    row* grid.length + (col-1));
            ufFull.union((row-1) * grid.length + (col -1), 
                    row* grid.length + (col-1));
        } // lower neighbor
        }
    }
   public boolean isOpen(int row, int col) {
    if (row<1 || row>grid.length || col<1 || col>grid.length) {
        throw new IllegalArgumentException();
        }
        return grid[row - 1][col - 1];
   }

   public boolean isFull(int row, int col) {
    if (row<1 || row> grid.length || col<1 || col> grid.length) {
        throw new IllegalArgumentException();
    }

    return isOpen(row, col) && ufFull.connected((row-1) * grid.length + (col -1), virtualTop);
   }

   public int numberOfOpenSites() {
    return openSites;
   }

   public boolean percolates() {
    return uf.connected(virtualTop, virtualBottom);
   }
   
public static void main(String[] args) {
    Percolation p = new Percolation(5);

    p.open(1, 1);
    p.open(2, 1);
    p.open(3, 1);
    p.open(4, 1);
    p.open(5, 1);

    System.out.println("Open sites: " + p.numberOfOpenSites());
    System.out.println("Percolates: " + p.percolates());
}
}