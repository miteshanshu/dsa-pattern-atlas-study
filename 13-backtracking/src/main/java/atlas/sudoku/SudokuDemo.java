package atlas.sudoku;

import java.util.Arrays;

/** Prints one puzzle solved both ways and the official examples of the three practice problems. */
public final class SudokuDemo {
    private SudokuDemo() { }

    public static void main(String[] args) {
        int[][] puzzle = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
        System.out.println("empty " + Sudoku.emptyCells(puzzle));
        Sudoku.Result flags = Sudoku.byConstraints(puzzle);
        Sudoku.Result scan = Sudoku.byScan(puzzle);
        System.out.println("flags calls=" + flags.calls() + " depth=" + flags.depth() + " work=" + flags.work());
        System.out.println("scan calls=" + scan.calls() + " depth=" + scan.depth() + " work=" + scan.work());
        System.out.println("same=" + SudokuOracle.text(flags.grid()).equals(SudokuOracle.text(scan.grid()))
                + " valid=" + Sudoku.isSolution(flags.grid()));
        for (String line : Sudoku.draw(flags.grid())) {
            System.out.println("  " + line);
        }
        System.out.println("2133 valid -> " + LatinSquare.checkValid(new int[][] {{1, 2, 3}, {3, 1, 2}, {2, 3, 1}})
                + " and invalid -> " + LatinSquare.checkValid(new int[][] {{1, 1, 1}, {1, 2, 3}, {1, 2, 3}}));
        System.out.println("967 n=3 k=7 -> " + Arrays.toString(ConsecutiveDigits.numsSameConsecDiff(3, 7)));
        System.out.println("967 n=2 k=1 -> " + ConsecutiveDigits.numsSameConsecDiff(2, 1).length + " numbers");
        System.out.println("1307 SEND+MORE=MONEY -> " + VerbalArithmetic.isSolvable(new String[] {"SEND", "MORE"}, "MONEY")
                + " and LEET+CODE=POINT -> " + VerbalArithmetic.isSolvable(new String[] {"LEET", "CODE"}, "POINT"));
    }
}
