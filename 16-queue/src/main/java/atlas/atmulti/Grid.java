package atlas.atmulti;

/** A rectangular grid of cells read row by row, with the four neighbours of a cell. */
public final class Grid {

    private final int[][] cells;
    private final int rows;
    private final int cols;

    public Grid(int[][] cells) {
        if (cells == null || cells.length == 0) {
            throw new IllegalArgumentException("a grid has at least one row");
        }
        int width = cells[0] == null ? 0 : cells[0].length;
        if (width == 0) {
            throw new IllegalArgumentException("a row has at least one cell");
        }
        for (int[] row : cells) {
            if (row == null || row.length != width) {
                throw new IllegalArgumentException("every row has the same length");
            }
        }
        this.rows = cells.length;
        this.cols = width;
        this.cells = new int[rows][cols];
        for (int row = 0; row < rows; row++) {
            System.arraycopy(cells[row], 0, this.cells[row], 0, cols);
        }
    }

    public int rows() {
        return rows;
    }

    public int cols() {
        return cols;
    }

    public int size() {
        return rows * cols;
    }

    public int at(int cell) {
        if (cell < 0 || cell >= size()) {
            throw new IllegalArgumentException("cell out of range");
        }
        return cells[cell / cols][cell % cols];
    }

    public int at(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IllegalArgumentException("cell out of range");
        }
        return cells[row][col];
    }

    /** Writes the neighbours of a cell into out, in the order up, down, left, right. */
    public int neighbours(int cell, int[] out) {
        if (out == null || out.length < 4) {
            throw new IllegalArgumentException("four cells are needed");
        }
        int row = cell / cols;
        int col = cell % cols;
        int found = 0;
        if (row > 0) {
            out[found++] = cell - cols;
        }
        if (row + 1 < rows) {
            out[found++] = cell + cols;
        }
        if (col > 0) {
            out[found++] = cell - 1;
        }
        if (col + 1 < cols) {
            out[found++] = cell + 1;
        }
        return found;
    }
}
