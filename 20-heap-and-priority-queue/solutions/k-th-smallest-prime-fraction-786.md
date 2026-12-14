[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 786. K-th Smallest Prime Fraction

## The statement

A sorted array of 1 and prime numbers is given. Consider every fraction whose top is an earlier place than its bottom, that is every pair of places in order. Return the kth smallest of those fractions, as the two values rather than as a decimal.

## Hints

1. For one fixed top place, the fraction grows as the bottom place moves left, so each top place gives a sorted stream of fractions.
2. The front of every stream is the fraction with the last place, so a min heap of those fronts holds the smallest candidate of each stream.
3. Take the smallest front, move that stream one place left, and repeat until the kth fraction is taken.

## The solution

```java
import java.util.PriorityQueue;

/** LeetCode 786. K-th Smallest Prime Fraction. */
public final class Q786 {

    private Q786() {
    }

    /**
     * The kth smallest fraction made of two places of the sorted array, the smaller place on top.
     *
     * <p>For a fixed top place the fractions grow as the bottom place moves left, so each top place
     * starts a sorted stream whose front is the fraction with the last place. A min heap keeps the
     * front of every stream, the smallest front is taken, and that stream moves one place left. The
     * fractions are compared by cross multiplication, so no division is needed.</p>
     */
    public static int[] kthSmallestPrimeFraction(int[] arr, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((one, other) -> {
            long left = (long) arr[one[0]] * arr[other[1]];
            long right = (long) arr[other[0]] * arr[one[1]];
            return Long.compare(left, right);
        });
        for (int top = 0; top + 1 < arr.length; top++) {
            heap.add(new int[] {top, arr.length - 1});
        }
        for (int taken = 1; taken < k; taken++) {
            int[] front = heap.poll();
            if (front[1] - 1 > front[0]) {
                heap.add(new int[] {front[0], front[1] - 1});
            }
        }
        int[] front = heap.poll();
        return new int[] {arr[front[0]], arr[front[1]]};
    }
}
```

## What it costs

The heap holds one front per top place, so at most the length of the array, and every taken fraction costs one poll and one push, which is k times the logarithm of the length. Nothing is stored beyond the heap.

## On the official examples

- With the array 1, 2, 3, 5 and a k of three the fractions in order are 1 over 5, 1 over 3, 2 over 5, 1 over 2, 3 over 5 and 2 over 3, so the third is 2 over 5.
- With the array 1, 7 and a k of one the only fraction is 1 over 7.
- The same array of four values at the sixth place gives the largest fraction, 2 over 3, which is the last of the six.

## Why the comparison is a multiplication

Comparing fractions by dividing them would round, and two fractions that are close would then compare as equal. The heap compares them by multiplying across, so the order is exact and no division happens at all. The problem's array holds 1 and primes, which is what keeps two fractions from being equal and the kth answer unambiguous.

![Diagram: one stream of fractions per top place](../diagrams/ma-solution-786.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each top place starts a stream of fractions] --> B[Its front is the fraction with the last place]
  B --> C[A min heap holds the fronts]
  C --> D[Take the smallest and move that stream left]
  D --> E[The kth taken is the answer]
```

</details>

## Where to read next

- [The guide this row reuses](../../07-sorting-algorithms/patterns/one-head-per-source.md)
- [Median of Two Sorted Arrays](median-of-two-sorted-arrays-4.md)
- [The row that teaches the reading](../notes/12-merge-k-sorted-arrays.md)
