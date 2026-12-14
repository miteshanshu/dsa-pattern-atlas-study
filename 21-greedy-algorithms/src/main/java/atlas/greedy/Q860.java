package atlas.greedy;

/** LeetCode 860. Lemonade Change. */
public final class Q860 {

    private Q860() {
    }

    /**
     * Returns whether every customer in the queue can be given the right change, where each pays with
     * a five, a ten or a twenty and nothing is in hand at the start.
     *
     * <p>The reading is the row's: the local choice at every twenty is to give back a ten and a five
     * when a ten is in hand, because a five is the only bill that can change a ten and a ten is worth
     * nothing to any later customer. Only when no ten is left does the reading give back three fives.</p>
     */
    public static boolean lemonadeChange(int[] bills) {
        int fives = 0;
        int tens = 0;
        for (int bill : bills) {
            if (bill == 5) {
                fives++;
            } else if (bill == 10) {
                if (fives == 0) {
                    return false;
                }
                fives--;
                tens++;
            } else {
                if (tens > 0 && fives > 0) {
                    tens--;
                    fives--;
                } else if (fives >= 3) {
                    fives -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
