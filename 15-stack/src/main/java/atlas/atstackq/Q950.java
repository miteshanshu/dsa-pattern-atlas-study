package atlas.atstackq;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * 950. Reveal Cards In Increasing Order: sort the deck, then replay the
 * reveal-and-move-to-the-bottom rule over the sorted values, placing each one
 * into the slot it would be revealed from.
 */
public final class Q950 {
    private Q950() {}

    public static int[] deckRevealedIncreasing(int[] deck) {
        int[] sorted = deck.clone();
        Arrays.sort(sorted);
        Deque<Integer> slots = new ArrayDeque<>();
        for (int i = 0; i < sorted.length; i++) {
            slots.addLast(i);
        }
        int[] answer = new int[sorted.length];
        for (int value : sorted) {
            answer[slots.removeFirst()] = value;
            if (!slots.isEmpty()) {
                slots.addLast(slots.removeFirst());
            }
        }
        return answer;
    }
}
