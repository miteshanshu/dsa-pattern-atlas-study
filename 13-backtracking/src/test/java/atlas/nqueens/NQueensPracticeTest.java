package atlas.nqueens;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the three practice problems of the row against their official cases and slow searches. */
class NQueensPracticeTest {
    @Test
    void chessboardColorOfficialCases() {
        assertFalse(ChessboardColor.squareIsWhite("a1"));
        assertTrue(ChessboardColor.squareIsWhite("h3"));
        assertFalse(ChessboardColor.squareIsWhite("c7"));
        assertThrows(IllegalArgumentException.class, () -> ChessboardColor.squareIsWhite(null));
        assertThrows(IllegalArgumentException.class, () -> ChessboardColor.squareIsWhite("a"));
        assertThrows(IllegalArgumentException.class, () -> ChessboardColor.squareIsWhite("i1"));
        assertThrows(IllegalArgumentException.class, () -> ChessboardColor.squareIsWhite("a9"));
    }

    @Test
    void chessboardColorAlternatesAlongEveryRow() {
        for (char file = 'a'; file <= 'h'; file++) {
            for (char rank = '1'; rank <= '8'; rank++) {
                boolean white = ChessboardColor.squareIsWhite("" + file + rank);
                int sum = (file - 'a') + (rank - '1');
                assertEquals(sum % 2 == 1, white, "" + file + rank);
            }
        }
    }

    @Test
    void attackingQueensOfficialCases() {
        List<int[]> first = AttackingQueens.queensAttacktheKing(
                new int[][] {{0, 1}, {1, 0}, {4, 0}, {0, 4}, {3, 3}, {2, 4}}, new int[] {0, 0});
        assertEquals(Arrays.asList("[0, 1]", "[1, 0]", "[3, 3]"), text(first));
        List<int[]> second = AttackingQueens.queensAttacktheKing(
                new int[][] {{0, 0}, {1, 1}, {2, 2}, {3, 4}, {3, 5}, {4, 4}, {4, 5}}, new int[] {3, 3});
        assertEquals(Arrays.asList("[2, 2]", "[3, 4]", "[4, 4]"), text(second));
        assertThrows(IllegalArgumentException.class,
                () -> AttackingQueens.queensAttacktheKing(new int[][] {{8, 0}}, new int[] {0, 0}));
        assertThrows(IllegalArgumentException.class,
                () -> AttackingQueens.queensAttacktheKing(null, new int[] {0, 0}));
    }

    @Test
    void attackingQueensAgreesWithAPairCheck() {
        Random random = new Random(10067);
        for (int round = 0; round < 200; round++) {
            int count = 1 + random.nextInt(8);
            List<int[]> queens = new ArrayList<>();
            boolean[][] used = new boolean[8][8];
            while (queens.size() < count) {
                int row = random.nextInt(8);
                int column = random.nextInt(8);
                if (!used[row][column]) {
                    used[row][column] = true;
                    queens.add(new int[] {row, column});
                }
            }
            int[] king;
            do {
                king = new int[] {random.nextInt(8), random.nextInt(8)};
            } while (used[king[0]][king[1]]);
            List<String> want = new ArrayList<>();
            for (int[] queen : queens) {
                if (attacks(queen, king, queens)) {
                    want.add(Arrays.toString(queen));
                }
            }
            Collections.sort(want);
            assertEquals(want, text(AttackingQueens.queensAttacktheKing(queens.toArray(new int[0][]), king)));
        }
    }

    @Test
    void game24OfficialCases() {
        assertTrue(Game24.judgePoint24(new int[] {4, 1, 8, 7}));
        assertFalse(Game24.judgePoint24(new int[] {1, 2, 1, 2}));
        assertTrue(Game24.judgePoint24(new int[] {3, 3, 8, 8}));
        assertFalse(Game24.judgePoint24(new int[] {1, 1, 1, 1}));
        assertThrows(IllegalArgumentException.class, () -> Game24.judgePoint24(new int[] {1, 2, 3}));
        assertThrows(IllegalArgumentException.class, () -> Game24.judgePoint24(null));
    }

    @Test
    void game24AgreesWithExactFractions() {
        for (int a = 1; a <= 4; a++) {
            for (int b = 1; b <= 4; b++) {
                for (int c = 1; c <= 4; c++) {
                    for (int d = 1; d <= 4; d++) {
                        int[] cards = {a, b, c, d};
                        assertEquals(exactJudge(cards), Game24.judgePoint24(cards), Arrays.toString(cards));
                    }
                }
            }
        }
    }

    private static List<String> text(List<int[]> queens) {
        List<String> out = new ArrayList<>();
        for (int[] queen : queens) {
            out.add(Arrays.toString(queen));
        }
        Collections.sort(out);
        return out;
    }

    private static boolean attacks(int[] queen, int[] king, List<int[]> all) {
        int rowStep = Integer.signum(king[0] - queen[0]);
        int columnStep = Integer.signum(king[1] - queen[1]);
        boolean sharesRow = queen[0] == king[0];
        boolean sharesColumn = queen[1] == king[1];
        boolean sharesDiagonal = Math.abs(queen[0] - king[0]) == Math.abs(queen[1] - king[1]);
        if (!sharesRow && !sharesColumn && !sharesDiagonal) {
            return false;
        }
        int row = queen[0] + rowStep;
        int column = queen[1] + columnStep;
        while (row != king[0] || column != king[1]) {
            for (int[] other : all) {
                if (other[0] == row && other[1] == column) {
                    return false;
                }
            }
            row += rowStep;
            column += columnStep;
        }
        return true;
    }

    /** The same question with exact fractions, walking every order and every bracketing. */
    private static boolean exactJudge(int[] cards) {
        long[][] values = new long[4][];
        for (int index = 0; index < 4; index++) {
            values[index] = new long[] {cards[index], 1};
        }
        int[] order = {0, 1, 2, 3};
        return anyOrder(values, order, 0);
    }

    private static boolean anyOrder(long[][] values, int[] order, int index) {
        if (index == 4) {
            return anyBracketing(values[order[0]], values[order[1]], values[order[2]], values[order[3]]);
        }
        for (int pick = index; pick < 4; pick++) {
            int held = order[index];
            order[index] = order[pick];
            order[pick] = held;
            if (anyOrder(values, order, index + 1)) {
                return true;
            }
            held = order[index];
            order[index] = order[pick];
            order[pick] = held;
        }
        return false;
    }

    private static boolean anyBracketing(long[] a, long[] b, long[] c, long[] d) {
        long[][][] shapes = {
            {a, b, c, d}, {a, b, c, d}, {a, b, c, d}, {a, b, c, d}, {a, b, c, d}
        };
        long[][] leftRight = {{0, 1}, {1, 2}, {2, 3}};
        for (char one : "+-*/".toCharArray()) {
            for (char two : "+-*/".toCharArray()) {
                for (char three : "+-*/".toCharArray()) {
                    if (isTwentyFour(apply(apply(apply(a, b, one), c, two), d, three))) {
                        return true;
                    }
                    if (isTwentyFour(apply(a, apply(b, c, two), one)) && isTwentyFour(apply(apply(a, apply(b, c, two), one), d, three))) {
                        return true;
                    }
                    if (isTwentyFour(apply(a, apply(apply(b, c, two), d, three), one))) {
                        return true;
                    }
                    if (isTwentyFour(apply(apply(a, b, one), apply(c, d, three), two))) {
                        return true;
                    }
                    if (isTwentyFour(apply(a, apply(b, apply(c, d, three), two), one))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static long[] apply(long[] first, long[] second, char operator) {
        long numerator;
        long denominator;
        switch (operator) {
            case '+':
                numerator = first[0] * second[1] + second[0] * first[1];
                denominator = first[1] * second[1];
                break;
            case '-':
                numerator = first[0] * second[1] - second[0] * first[1];
                denominator = first[1] * second[1];
                break;
            case '*':
                numerator = first[0] * second[0];
                denominator = first[1] * second[1];
                break;
            default:
                if (second[0] == 0) {
                    return new long[] {Long.MAX_VALUE, 1};
                }
                numerator = first[0] * second[1];
                denominator = first[1] * second[0];
                break;
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        return new long[] {numerator, denominator};
    }

    private static boolean isTwentyFour(long[] value) {
        return value[0] == 24L * value[1];
    }
}
