package atlas.athp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** LeetCode 692. Top K Frequent Words. */
public final class Q692 {

    private Q692() {
    }

    /**
     * The k words that appear most often, most frequent first, and alphabetically first when two
     * words appear equally often.
     *
     * <p>The counts are gathered once, then the distinct words are ranked in place by building a
     * max heap over them and taking the top k times. A word ranks above another when it appears more
     * often, or equally often and sorts earlier, so the top of the heap is the next word of the
     * answer and each take hands back one word without sorting every word. Unlike the in-place sort,
     * the taken word is read from the top and replaced by the last word of the shorter heap, so the
     * array is not reversed on the way out.</p>
     */
    public static List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> counts = new HashMap<>();
        for (String word : words) {
            counts.merge(word, 1, Integer::sum);
        }
        String[] distinct = counts.keySet().toArray(new String[0]);
        for (int i = distinct.length / 2 - 1; i >= 0; i--) {
            siftDown(distinct, i, distinct.length, counts);
        }
        List<String> answer = new ArrayList<>();
        for (int taken = 0; taken < k; taken++) {
            answer.add(distinct[0]);
            int end = distinct.length - 1 - taken;
            distinct[0] = distinct[end];
            siftDown(distinct, 0, end, counts);
        }
        return answer;
    }

    private static void siftDown(String[] words, int index, int size, Map<String, Integer> counts) {
        int i = index;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int largest = i;
            if (left < size && ranksAbove(words[left], words[largest], counts)) {
                largest = left;
            }
            if (right < size && ranksAbove(words[right], words[largest], counts)) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            String held = words[i];
            words[i] = words[largest];
            words[largest] = held;
            i = largest;
        }
    }

    private static boolean ranksAbove(String first, String second, Map<String, Integer> counts) {
        int firstCount = counts.get(first);
        int secondCount = counts.get(second);
        if (firstCount != secondCount) {
            return firstCount > secondCount;
        }
        return first.compareTo(second) < 0;
    }
}
