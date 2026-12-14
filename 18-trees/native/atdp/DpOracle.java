package atlas.atdp;

import java.util.ArrayList;
import java.util.List;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class DpOracle {

    private DpOracle() {
    }

    /** The largest haul over the slots, with the same take and skip table. */
    public static int rob(Integer[] slots) {
        int[] answer = haul(slots, 0);
        return Math.max(answer[0], answer[1]);
    }

    private static int[] haul(Integer[] slots, int index) {
        if (index >= slots.length || slots[index] == null) {
            return new int[] {0, 0};
        }
        int[] left = haul(slots, 2 * index + 1);
        int[] right = haul(slots, 2 * index + 2);
        int take = slots[index] + left[1] + right[1];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[] {take, skip};
    }

    /** The fewest moves, counted by summing the absolute excess over the slots. */
    public static int coins(Integer[] slots) {
        moves = 0;
        excess(slots, 0);
        return moves;
    }

    private static int moves;

    private static int excess(Integer[] slots, int index) {
        if (index >= slots.length || slots[index] == null) {
            return 0;
        }
        int left = excess(slots, 2 * index + 1);
        int right = excess(slots, 2 * index + 2);
        moves += Math.abs(left) + Math.abs(right);
        return slots[index] + left + right - 1;
    }

    /** The array form written back as references. */
    public static DpNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        DpNode[] built = new DpNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            DpNode node = new DpNode(slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                node.left = built[left];
            }
            if (right < slots.length) {
                node.right = built[right];
            }
            built[index] = node;
        }
        return built[0];
    }
}
