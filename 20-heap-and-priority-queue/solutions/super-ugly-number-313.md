[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 313. Super Ugly Number

## The statement

Given a list of distinct primes and a place n, return the nth super ugly number, where a super ugly number is a positive integer whose prime factors all come from that list. The first super ugly number is 1.

## Hints

1. Every super ugly number is a smaller super ugly number times one of the primes, so the numbers are the fronts of one sorted stream per prime.
2. A min heap of the stream fronts gives the next number in one read, and the stream that produced it moves on by pushing its next multiple.
3. Two primes can reach the same number, so a set of the numbers already pushed keeps the answer free of repeats.

## The solution

```java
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
```

## What it costs

Every taken number pushes one multiple per prime, so the work is n times the number of primes times the logarithm of the heap, and the heap holds the multiples that have been reached but not yet taken.

## On the official examples

- With the primes 2, 7, 13 and 19 the twelfth super ugly number is 32, because the early numbers are 1, 2, 4, 7, 8, 13, 14, 16, 19, 26, 28 and 32.
- With the primes 2, 3 and 5 the first super ugly number is 1, which is in the heap before any multiple is pushed.

## Why the set is needed

The number 6 is two times 3 and also three times 2, so it is reached from two streams. Without the set it would sit in the heap twice and be taken twice, which would shift every later place and give the wrong answer.

![Diagram: one stream per prime](../diagrams/mk-solution-313.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every number is a smaller one times a prime] --> B[One stream per prime]
  B --> C[A min heap holds the stream fronts]
  C --> D[Take the root and push its multiples]
  D --> E[A set drops numbers reached twice]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/k-way-merge-by-heap.md)
- [Merge Two Sorted Lists](merge-two-sorted-lists-21.md)
- [The row that teaches the reading](../notes/11-merge-k-sorted-lists.md)
