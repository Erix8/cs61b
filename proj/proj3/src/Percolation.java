import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private final boolean[][] grid;
    private final WeightedQuickUnionUF percolateUF;
    // No virtual bottom in fullUF, so bottom-connected sites cannot cause backwash.
    private final WeightedQuickUnionUF fullUF;
    private final int size;
    private final int top;
    private final int bottom;
    private int numberOfOpenSites;

    private boolean checkIndex(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    private void validateIndex(int row, int col) {
        if (!checkIndex(row, col)) {
            throw new IndexOutOfBoundsException("Index (" + row + ", " + col + ") is out of bounds.");
        }
    }

    private int rcTo1D(int row, int col) {
        return row * size + col;
    }

    private void unionNeighbor(int r, int c, int nr, int nc) {
        if (checkIndex(nr, nc) && grid[nr][nc]) {
            percolateUF.union(rcTo1D(r, c), rcTo1D(nr, nc));
            fullUF.union(rcTo1D(r, c), rcTo1D(nr, nc));
        }
    }

    public Percolation(int N) {
        if (N <= 0) {
            throw new IllegalArgumentException("N must be greater than 0. Provided: " + N);
        }
        size = N;
        top = N * N;
        bottom = N * N + 1;
        grid = new boolean[N][N];
        percolateUF = new WeightedQuickUnionUF(N * N + 2);
        fullUF = new WeightedQuickUnionUF(N * N + 1);
    }

    public void open(int row, int col) {
        validateIndex(row, col);
        // Same site should not open twice.
        if (grid[row][col]) {
            return;
        }
        numberOfOpenSites += 1;
        grid[row][col] = true;
        int site = rcTo1D(row, col);
        if (row == 0) {
            percolateUF.union(top, site);
            fullUF.union(top, site);
        }
        if (row == size - 1) {
            percolateUF.union(bottom, site);
        }
        unionNeighbor(row, col, row - 1, col);
        unionNeighbor(row, col, row + 1, col);
        unionNeighbor(row, col, row, col - 1);
        unionNeighbor(row, col, row, col + 1);
    }

    public boolean isOpen(int row, int col) {
        validateIndex(row, col);
        return grid[row][col];
    }

    public boolean isFull(int row, int col) {
        validateIndex(row, col);
        return grid[row][col] && fullUF.find(top) == fullUF.find(rcTo1D(row, col));
    }

    public int numberOfOpenSites() {
        return numberOfOpenSites;
    }

    public boolean percolates() {
        return percolateUF.find(top) == percolateUF.find(bottom);
    }
}
