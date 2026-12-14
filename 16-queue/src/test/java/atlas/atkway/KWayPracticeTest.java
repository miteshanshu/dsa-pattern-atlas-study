package atlas.atkway;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class KWayPracticeTest {

    /** The kth largest taken by sorting every number, used as the check on 1985. */
    private static String sortedKth(String[] nums, int k) {
        List<String> all = new ArrayList<>();
        Collections.addAll(all, nums);
        all.sort((a, b) -> a.length() != b.length() ? Integer.compare(a.length(), b.length()) : a.compareTo(b));
        return all.get(all.size() - k);
    }

    /** The apples eaten counted one day at a time over a plain list of growing days. */
    private static int slowApples(int[] apples, int[] days) {
        List<int[]> held = new ArrayList<>();
        int eaten = 0;
        int last = apples.length;
        for (int day = 0; day < last || !held.isEmpty(); day++) {
            final int today = day;
            if (day < last && apples[day] > 0) {
                held.add(new int[] {day + days[day], apples[day]});
            }
            held.removeIf(pair -> pair[0] <= today);
            if (!held.isEmpty()) {
                int soonest = 0;
                for (int i = 1; i < held.size(); i++) {
                    if (held.get(i)[0] < held.get(soonest)[0]) {
                        soonest = i;
                    }
                }
                eaten++;
                held.get(soonest)[1]--;
                if (held.get(soonest)[1] == 0) {
                    held.remove(soonest);
                }
            }
        }
        return eaten;
    }

    @Test
    @DisplayName("1985 answers its three official examples")
    void kthLargestOfficial() {
        assertEquals("3", Q1985.kthLargestNumber(new String[] {"3", "6", "7", "10"}, 4));
        assertEquals("2", Q1985.kthLargestNumber(new String[] {"2", "21", "12", "1"}, 3));
        assertEquals("0", Q1985.kthLargestNumber(new String[] {"0", "0"}, 2));
    }

    @Test
    @DisplayName("1985 answers the largest, the smallest and a number longer than a long")
    void kthLargestEdges() {
        assertEquals("10", Q1985.kthLargestNumber(new String[] {"3", "6", "7", "10"}, 1));
        assertEquals("3", Q1985.kthLargestNumber(new String[] {"3", "6", "7", "10"}, 4));
        assertEquals("99999999999999999999",
                Q1985.kthLargestNumber(new String[] {"100000000000000000000", "9", "99999999999999999999"}, 2));
    }

    @Test
    @DisplayName("1985 refuses an empty array, a k outside the array and a number that is not digits")
    void kthLargestRefusals() {
        assertThrows(IllegalArgumentException.class, () -> Q1985.kthLargestNumber(null, 1));
        assertThrows(IllegalArgumentException.class, () -> Q1985.kthLargestNumber(new String[0], 1));
        assertThrows(IllegalArgumentException.class, () -> Q1985.kthLargestNumber(new String[] {"1"}, 0));
        assertThrows(IllegalArgumentException.class, () -> Q1985.kthLargestNumber(new String[] {"1"}, 2));
        assertThrows(IllegalArgumentException.class, () -> Q1985.kthLargestNumber(new String[] {""}, 1));
        assertThrows(IllegalArgumentException.class, () -> Q1985.kthLargestNumber(new String[] {"1a"}, 1));
        assertThrows(IllegalArgumentException.class, () -> Q1985.kthLargestNumber(new String[] {null}, 1));
    }

    @Test
    @DisplayName("1985 agrees with sorting every number on three hundred random arrays")
    void kthLargestRandom() {
        Random random = new Random(1985);
        for (int trial = 0; trial < 300; trial++) {
            int count = 1 + random.nextInt(8);
            String[] nums = new String[count];
            for (int i = 0; i < count; i++) {
                nums[i] = String.valueOf(random.nextInt(1000));
            }
            int k = 1 + random.nextInt(count);
            assertEquals(sortedKth(nums, k), Q1985.kthLargestNumber(nums, k), "trial " + trial);
        }
    }

    @Test
    @DisplayName("1705 answers both of its official examples")
    void applesOfficial() {
        assertEquals(7, Q1705.eatenApples(new int[] {1, 2, 3, 5, 2}, new int[] {3, 2, 1, 4, 2}));
        assertEquals(5, Q1705.eatenApples(new int[] {3, 0, 0, 0, 0, 2}, new int[] {3, 0, 0, 0, 0, 2}));
    }

    @Test
    @DisplayName("1705 answers no apples, apples that rot the day they grow and apples eaten after the last day")
    void applesEdges() {
        assertEquals(0, Q1705.eatenApples(new int[] {0}, new int[] {0}));
        assertEquals(1, Q1705.eatenApples(new int[] {1}, new int[] {1}));
        assertEquals(0, Q1705.eatenApples(new int[] {2}, new int[] {0}));
        assertEquals(1, Q1705.eatenApples(new int[] {1, 0}, new int[] {3, 0}));
    }

    @Test
    @DisplayName("1705 refuses a null list, a mismatched pair and a negative count")
    void applesRefusals() {
        assertThrows(IllegalArgumentException.class, () -> Q1705.eatenApples(null, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q1705.eatenApples(new int[] {1}, null));
        assertThrows(IllegalArgumentException.class, () -> Q1705.eatenApples(new int[] {1, 2}, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q1705.eatenApples(new int[] {-1}, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q1705.eatenApples(new int[] {1}, new int[] {-1}));
    }

    @Test
    @DisplayName("1705 agrees with a day by day count on four hundred random trees")
    void applesRandom() {
        Random random = new Random(1705);
        for (int trial = 0; trial < 400; trial++) {
            int days = 1 + random.nextInt(7);
            int[] apples = new int[days];
            int[] rot = new int[days];
            for (int day = 0; day < days; day++) {
                apples[day] = random.nextInt(4);
                rot[day] = random.nextInt(4);
            }
            assertEquals(slowApples(apples, rot), Q1705.eatenApples(apples, rot), "trial " + trial);
        }
    }
}
