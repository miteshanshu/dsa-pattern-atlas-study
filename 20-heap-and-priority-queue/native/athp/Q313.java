package atlas.athp;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

/** LeetCode 313. Super Ugly Number. */
public final class Q313 {

    private Q313() {
    }

    /**
     * The nth super ugly number, whose prime factors all come from the given list.
     *
     * <p>Every super ugly number is a smaller one times one of the primes, so the numbers can be read
     * as one sorted stream per prime. A min heap keeps the front of each stream, the smallest front is
     * the next number of the answer, and that stream moves on by pushing its next multiple. A set of
     * the numbers already pushed keeps a value from arriving twice when two primes reach it.</p>
     */
    public static int nthSuperUglyNumber(int n, int[] primes) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        Set<Long> seen = new HashSet<>();
        heap.add(1L);
        seen.add(1L);
        long value = 1L;
        for (int taken = 0; taken < n; taken++) {
            value = heap.poll();
            for (int prime : primes) {
                long next = value * prime;
                if (seen.add(next)) {
                    heap.add(next);
                }
            }
        }
        return (int) value;
    }
}
