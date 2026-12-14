package atlas.nqueens;

import java.util.Arrays;
import java.util.List;

/** Prints the boards of a small N-Queens search, both forms, and the practice answers. */
public final class NQueensDemo {
    private NQueensDemo() { }

    public static void main(String[] args) {
        for (int n = 1; n <= 8; n++) {
            NQueens.Result checks = NQueens.byChecks(n);
            NQueens.Result tracking = NQueens.byTracking(n);
            System.out.println("n=" + n + " solutions=" + checks.solutions().size()
                    + " same=" + NQueensOracle.sortedText(checks.solutions()).equals(NQueensOracle.sortedText(tracking.solutions()))
                    + " calls=" + tracking.calls() + " depth=" + tracking.depth()
                    + " work checks=" + checks.work() + " tracking=" + tracking.work());
        }
        int[] first = NQueens.first(8);
        System.out.println("first of 8 " + Arrays.toString(first) + " valid " + NQueens.isSolution(first));
        for (String line : NQueens.board(first)) {
            System.out.println("  " + line);
        }
        System.out.println("1812 a1 -> " + ChessboardColor.squareIsWhite("a1") + " and h3 -> " + ChessboardColor.squareIsWhite("h3"));
        List<int[]> attack = AttackingQueens.queensAttacktheKing(
                new int[][] {{0, 1}, {1, 0}, {4, 0}, {0, 4}, {3, 3}, {2, 4}}, new int[] {0, 0});
        StringBuilder text = new StringBuilder();
        for (int[] one : attack) {
            text.append(Arrays.toString(one));
        }
        System.out.println("1222 king 0,0 -> " + attack.size() + " queens " + text);
        System.out.println("679 4,1,8,7 -> " + Game24.judgePoint24(new int[] {4, 1, 8, 7})
                + " and 1,2,1,2 -> " + Game24.judgePoint24(new int[] {1, 2, 1, 2}));
    }
}
