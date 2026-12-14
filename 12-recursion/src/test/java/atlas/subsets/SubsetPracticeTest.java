package atlas.subsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubsetPracticeTest {
    @Test
    void buyChocolatesExamplesAndTheSortOracle() {
        BuyChocolates b = new BuyChocolates();
        assertEquals(0, b.buyTwo(new int[] {1, 2, 2}, 3));
        assertEquals(3, b.buyTwo(new int[] {3, 2, 3}, 3));
        assertEquals(98, b.buyTwo(new int[] {1, 1}, 100));
        Random r = new Random(2706);
        for (int rep = 0; rep < 2000; rep++) {
            int n = 2 + r.nextInt(rep % 20 == 0 ? 49 : 8);
            int[] p = new int[n];
            for (int i = 0; i < n; i++) p[i] = 1 + r.nextInt(100);
            int money = 1 + r.nextInt(100);
            int[] copy = p.clone();
            assertEquals(SubsetOracle.buyTwoBySort(p, money), b.buyTwo(p, money), java.util.Arrays.toString(copy) + " " + money);
            assertEquals(java.util.Arrays.toString(copy), java.util.Arrays.toString(p));
        }
        int[] fifty = new int[50];
        java.util.Arrays.fill(fifty, 100);
        assertEquals(100, b.buyTwo(fifty, 100));
    }

    @Test
    void concatLengthExamplesAndTheMaskOracle() {
        ConcatLength c = new ConcatLength();
        assertEquals(4, c.longestUnique(List.of("un", "iq", "ue")));
        assertEquals(6, c.longestUnique(List.of("cha", "r", "act", "ers")));
        assertEquals(26, c.longestUnique(List.of("abcdefghijklmnopqrstuvwxyz")));
        assertEquals(0, c.longestUnique(List.of("aa")));
        Random r = new Random(1239);
        for (int rep = 0; rep < 500; rep++) {
            int n = 1 + r.nextInt(rep % 20 == 0 ? 16 : 8);
            List<String> arr = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                StringBuilder b = new StringBuilder();
                int len = 1 + r.nextInt(5);
                for (int j = 0; j < len; j++) b.append((char) ('a' + r.nextInt(8)));
                arr.add(b.toString());
            }
            assertEquals(SubsetOracle.longestUniqueByMask(arr), c.longestUnique(arr), arr.toString());
        }
        List<String> sixteen = new ArrayList<>();
        for (int i = 0; i < 16; i++) sixteen.add(String.valueOf((char) ('a' + i)));
        assertEquals(16, c.longestUnique(sixteen));
    }

    @Test
    void transferRequestsExamplesAndTheMaskOracle() {
        TransferRequests t = new TransferRequests();
        assertEquals(5, t.maxRequests(5, new int[][] {{0, 1}, {1, 0}, {0, 1}, {1, 2}, {2, 0}, {3, 4}}));
        assertEquals(3, t.maxRequests(3, new int[][] {{0, 0}, {1, 2}, {2, 1}}));
        assertEquals(4, t.maxRequests(4, new int[][] {{0, 3}, {3, 1}, {1, 2}, {2, 0}}));
        assertEquals(0, t.maxRequests(2, new int[][] {{0, 1}}));
        Random r = new Random(1601);
        for (int rep = 0; rep < 300; rep++) {
            int n = 1 + r.nextInt(rep % 20 == 0 ? 20 : 5);
            int[][] req = new int[1 + r.nextInt(rep % 20 == 0 ? 16 : 9)][2];
            for (int[] q : req) {
                q[0] = r.nextInt(n);
                q[1] = r.nextInt(n);
            }
            assertEquals(SubsetOracle.requestsByMask(n, req), t.maxRequests(n, req), java.util.Arrays.deepToString(req));
        }
        int[][] ring = new int[16][2];
        for (int i = 0; i < 16; i++) {
            ring[i][0] = i;
            ring[i][1] = (i + 1) % 16;
        }
        assertEquals(16, t.maxRequests(16, ring));
    }
}
