import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Queue;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PercolationTest {

    /**
     * Enum to represent the state of a cell in the grid. Use this enum to help you write tests.
     * <p>
     * (0) CLOSED: isOpen() returns false, isFull() returns false
     * <p>
     * (1) OPEN: isOpen() returns true, isFull() returns false
     * <p>
     * (2) INVALID: isOpen() returns false, isFull() returns true
     *              (This should not happen! Only open cells should be full.)
     * <p>
     * (3) FULL: isOpen() returns true, isFull() returns true
     * <p>
     */
    private enum Cell {
        CLOSED, OPEN, INVALID, FULL
    }

    /**
     * Creates a Cell[][] based off of what Percolation p returns.
     * Use this method in your tests to see if isOpen and isFull are returning the
     * correct things.
     */
    private static Cell[][] getState(int N, Percolation p) {
        Cell[][] state = new Cell[N][N];
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                int open = p.isOpen(r, c) ? 1 : 0;
                int full = p.isFull(r, c) ? 2 : 0;
                state[r][c] = Cell.values()[open + full];
            }
        }
        return state;
    }

    @Test
    public void basicTest() {
        int N = 5;
        Percolation p = new Percolation(N);
        // open sites at (r, c) = (0, 1), (2, 0), (3, 1), etc. (0, 0) is top-left
        int[][] openSites = {
                {0, 1},
                {2, 0},
                {3, 1},
                {4, 1},
                {1, 0},
                {1, 1}
        };
        Cell[][] expectedState = {
                {Cell.CLOSED, Cell.FULL, Cell.CLOSED, Cell.CLOSED, Cell.CLOSED},
                {Cell.FULL, Cell.FULL, Cell.CLOSED, Cell.CLOSED, Cell.CLOSED},
                {Cell.FULL, Cell.CLOSED, Cell.CLOSED, Cell.CLOSED, Cell.CLOSED},
                {Cell.CLOSED, Cell.OPEN, Cell.CLOSED, Cell.CLOSED, Cell.CLOSED},
                {Cell.CLOSED, Cell.OPEN, Cell.CLOSED, Cell.CLOSED, Cell.CLOSED}
        };
        for (int[] site : openSites) {
            p.open(site[0], site[1]);
        }
        assertThat(getState(N, p)).isEqualTo(expectedState);
        assertThat(p.percolates()).isFalse();
    }

    @Test
    public void oneByOneTest() {
        int N = 1;
        Percolation p = new Percolation(N);
        p.open(0, 0);
        Cell[][] expectedState = {
                {Cell.FULL}
        };
        assertThat(getState(N, p)).isEqualTo(expectedState);
        assertThat(p.percolates()).isTrue();
    }

    @Test
    public void newGridStartsClosed() {
        Percolation p = new Percolation(3);
        Cell[][] expected = {
                {Cell.CLOSED, Cell.CLOSED, Cell.CLOSED},
                {Cell.CLOSED, Cell.CLOSED, Cell.CLOSED},
                {Cell.CLOSED, Cell.CLOSED, Cell.CLOSED}
        };
        assertThat(getState(3, p)).isEqualTo(expected);
        assertThat(p.numberOfOpenSites()).isEqualTo(0);
        assertThat(p.percolates()).isFalse();
    }

    @Test
    public void openingSitesUpdatesStateAndCount() {
        Percolation p = new Percolation(3);
        p.open(0, 2);
        assertThat(p.isOpen(0, 2)).isTrue();
        assertThat(p.isFull(0, 2)).isTrue();
        assertThat(p.numberOfOpenSites()).isEqualTo(1);
        assertThat(p.percolates()).isFalse();

        p.open(2, 0);
        assertThat(p.isOpen(2, 0)).isTrue();
        assertThat(p.isFull(2, 0)).isFalse();
        assertThat(p.isOpen(1, 1)).isFalse();
        assertThat(p.isFull(1, 1)).isFalse();
        assertThat(p.numberOfOpenSites()).isEqualTo(2);
        assertThat(p.percolates()).isFalse();
    }

    @Test
    public void openingBridgeConnectsAllFourNeighbors() {
        Percolation p = new Percolation(3);
        p.open(0, 1);
        p.open(1, 0);
        p.open(1, 2);
        p.open(2, 1);
        assertThat(p.isFull(1, 0)).isFalse();
        assertThat(p.isFull(1, 2)).isFalse();
        assertThat(p.isFull(2, 1)).isFalse();
        assertThat(p.percolates()).isFalse();

        p.open(1, 1);
        Cell[][] expected = {
                {Cell.CLOSED, Cell.FULL, Cell.CLOSED},
                {Cell.FULL, Cell.FULL, Cell.FULL},
                {Cell.CLOSED, Cell.FULL, Cell.CLOSED}
        };
        assertThat(getState(3, p)).isEqualTo(expected);
        assertThat(p.numberOfOpenSites()).isEqualTo(5);
        assertThat(p.percolates()).isTrue();
    }

    @Test
    public void initiallyClosedAndSingleSite() {
        Percolation p = new Percolation(1);
        assertThat(p.isOpen(0, 0)).isFalse();
        assertThat(p.isFull(0, 0)).isFalse();
        assertThat(p.numberOfOpenSites()).isEqualTo(0);
        assertThat(p.percolates()).isFalse();

        p.open(0, 0);
        assertThat(p.isFull(0, 0)).isTrue();
        assertThat(p.numberOfOpenSites()).isEqualTo(1);
        assertThat(p.percolates()).isTrue();
    }

    @Test
    public void openingSameSiteTwiceDoesNotIncreaseCount() {
        Percolation p = new Percolation(3);
        p.open(1, 1);
        p.open(1, 1);
        p.open(2, 1);
        assertThat(p.numberOfOpenSites()).isEqualTo(2);
    }

    @Test
    public void connectingAPathMakesAllItsSitesFull() {
        Percolation p = new Percolation(4);
        p.open(3, 2);
        p.open(2, 2);
        p.open(2, 1);
        p.open(1, 1);
        assertThat(p.isFull(3, 2)).isFalse();
        assertThat(p.percolates()).isFalse();

        p.open(0, 1);
        assertThat(p.isFull(3, 2)).isTrue();
        assertThat(p.isFull(2, 2)).isTrue();
        assertThat(p.percolates()).isTrue();
    }

    @Test
    public void diagonalSitesAreNotConnected() {
        Percolation p = new Percolation(3);
        p.open(0, 0);
        p.open(1, 1);
        p.open(2, 2);
        assertThat(p.isFull(1, 1)).isFalse();
        assertThat(p.percolates()).isFalse();
    }

    @Test
    public void closedBoundarySitesDoNotConnectOpenSites() {
        Percolation p = new Percolation(3);
        p.open(1, 0);
        p.open(2, 0);
        assertThat(p.isFull(1, 0)).isFalse();
        assertThat(p.percolates()).isFalse();
    }

    @Test
    public void isolatedBottomSiteDoesNotBecomeFullAfterPercolation() {
        Percolation p = new Percolation(3);
        p.open(0, 0);
        p.open(1, 0);
        p.open(2, 0);
        p.open(2, 2);
        assertThat(p.percolates()).isTrue();
        assertThat(p.isOpen(2, 2)).isTrue();
        assertThat(p.isFull(2, 2)).isFalse();
    }

    @Test
    public void disconnectedBottomComponentStaysUnfilledUntilConnected() {
        Percolation p = new Percolation(4);
        p.open(0, 0);
        p.open(1, 0);
        p.open(2, 0);
        p.open(3, 0);
        p.open(3, 3);
        p.open(2, 3);
        p.open(1, 3);
        assertThat(p.percolates()).isTrue();
        assertThat(p.isFull(3, 3)).isFalse();
        assertThat(p.isFull(2, 3)).isFalse();
        assertThat(p.isFull(1, 3)).isFalse();

        p.open(0, 3);
        assertThat(p.isFull(3, 3)).isTrue();
        assertThat(p.isFull(2, 3)).isTrue();
        assertThat(p.isFull(1, 3)).isTrue();
    }

    @Test
    public void failedOperationsDoNotChangeAnExistingGrid() {
        Percolation p = new Percolation(2);
        p.open(0, 1);
        p.open(1, 1);
        Cell[][] before = getState(2, p);
        assertThrows(IndexOutOfBoundsException.class, () -> p.open(2, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> p.isOpen(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> p.isFull(-1, 0));
        assertThat(getState(2, p)).isEqualTo(before);
        assertThat(p.numberOfOpenSites()).isEqualTo(2);
        assertThat(p.percolates()).isTrue();
    }

    @Test
    public void rejectsInvalidSizesAndCoordinates() {
        assertThrows(IllegalArgumentException.class, () -> new Percolation(0));
        assertThrows(IllegalArgumentException.class, () -> new Percolation(-1));
        Percolation p = new Percolation(3);
        int[][] invalid = {{-1, 0}, {3, 0}, {0, -1}, {0, 3}};
        for (int[] site : invalid) {
            assertThrows(IndexOutOfBoundsException.class, () -> p.open(site[0], site[1]));
            assertThrows(IndexOutOfBoundsException.class, () -> p.isOpen(site[0], site[1]));
            assertThrows(IndexOutOfBoundsException.class, () -> p.isFull(site[0], site[1]));
        }
        assertThat(p.numberOfOpenSites()).isEqualTo(0);
    }

}
