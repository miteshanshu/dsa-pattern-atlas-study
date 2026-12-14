package atlas.fibonacci;

/** Standalone solution: a player wins at n if some divisor move leads to a number where the other player loses, so each n tries every divisor x and asks the same question about n - x, with the answers stored in a table. */
public final class DivisorGame {
    public boolean divisorGame(int n) {
        return wins(n, new Boolean[n + 1]);
    }

    private boolean wins(int n, Boolean[] memo) {
        if (memo[n] != null) return memo[n];
        boolean win = false;
        for (int x = 1; x < n && !win; x++) {
            if (n % x == 0 && !wins(n - x, memo)) win = true;
        }
        memo[n] = win;
        return win;
    }
}
