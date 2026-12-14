package atlas.balanceops;

/**
 * Counts the minimum additions for a string of one bracket type with a single running balance.
 * The balance is openers minus closers, and the answer is how far it dips below zero plus the balance it ends on.
 */
public final class BalanceCounter {
    private BalanceCounter() {
    }

    public static BalanceResult count(String s) {
        int balance = 0;
        int before = 0;
        int lowest = 0;
        int reads = 0;
        for (int i = 0; i < s.length(); i++) {
            reads++;
            balance += s.charAt(i) == '(' ? 1 : -1;
            if (balance < lowest) {
                lowest = balance;
            }
            if (balance < 0) {
                before++;
                balance = 0;
            }
        }
        return new BalanceResult(before + balance, before, balance, reads, 0, 0, lowest);
    }
}
