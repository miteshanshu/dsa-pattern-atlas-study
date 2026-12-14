[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 264. Ugly Number II

## The statement

A number is ugly when its only prime factors are two, three and five. Given n, return the nth ugly number, counting 1 as the first.

## Hints

1. Every ugly number is a smaller ugly number multiplied by two, three or five, so the sequence can be produced forwards.
2. A min heap holds the candidates that have been produced and not yet written out, so its front is the next number in order.
3. A number can be produced twice, from two different smaller numbers, so a set is needed to drop the repeats.

## The solution

```java
/** LeetCode 264. Ugly Number II. */
public final class Q264 {

    private Q264() {
    }

    /**
     * Returns the nth number whose only prime factors are two, three and five.
     *
     * <p>The reading is the row's: a min heap holds every number that has been produced but not yet
     * written out, so its front is the next number in order and is safe to write. Every number written
     * out produces three candidates, and a set drops the candidates that were produced before.</p>
     */
    public static int nthUglyNumber(int n) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        Set<Long> seen = new HashSet<>();
        heap.add(1L);
        seen.add(1L);
        long value = 1;
        for (int i = 0; i < n; i++) {
            value = heap.poll();
            for (long factor : new long[] {2, 3, 5}) {
                long next = value * factor;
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

The heap holds the candidates that are waiting, which grows with n, so the work is n times the logarithm of that, and the set is what keeps the heap from filling with repeats.

## On the official examples

- The tenth ugly number is 12, and the sequence up to it is 1, 2, 3, 4, 5, 6, 8, 9, 10, 12.
- The first ugly number is 1, because it has no prime factors at all.

## Why the front is safe

Every ugly number after the first is some smaller ugly number times two, three or five, and every smaller ugly number has already produced its three candidates by the time it is written out. So the smallest candidate in the heap cannot be beaten by anything that has not been produced yet, and the heap is the frontier the sequence grows from.

![Diagram: the frontier of candidates](../diagrams/ksa-solution-264.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Start from one] --> B[Write out the heap front]
  B[Write out the heap front] --> C[Produce three candidates from it]
  C[Produce three candidates from it] --> D[Drop the repeats and keep going]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/min-heap-of-size-k-plus-one.md)
- [Maximum Number of Events That Can Be Attended](maximum-number-of-events-that-can-be-attended-1353.md)
- [The row that teaches the reading](../notes/18-sort-k-sorted-array.md)
