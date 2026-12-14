package atlas.partition;

import java.util.Random;

/** Problem 382, Linked List Random Node: one value drawn with every node equally likely. */
public final class ListRandom382 {
    private final ListNode head;
    private final Random random;
    private int draws;

    public ListRandom382(ListNode head, Random random) {
        this.head = head;
        this.random = random;
    }

    public int draws() {
        return draws;
    }

    /** Reservoir sampling: the i th node replaces the answer with probability one over i. */
    public int getRandom() {
        int answer = 0;
        int seen = 0;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            seen++;
            if (random.nextInt(seen) == 0) {
                answer = walk.value;
            }
        }
        draws++;
        return answer;
    }
}
