[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 703. Kth Largest Element in a Stream

## The statement

Design a class that takes k and a starting list of values, and after each new value reports the kth largest value of everything seen so far.

## Hints

1. Only the k largest values can ever matter, because the answer is one of them.
2. Keep those k values in a heap ordered so that its smallest member is on top.
3. Add each new value, drop the smallest when the heap holds more than k, and read the top.

## The solution

```java
public final class Q703 {

    private Q703() {
    }

    /**
     * The kth largest value of a stream, kept as the smallest k values seen so far.
     *
     * <p>With no tree to walk, the order has to be maintained rather than read. A heap of at most
     * k values holds the k largest seen, and its smallest member is the kth largest of the stream,
     * because every value smaller than it has been dropped.</p>
     */
    public static final class KthLargest {

        private final int k;
        private final PriorityQueue<Integer> smallestOfTheLargest;

        public KthLargest(int k, int[] nums) {
            this.k = k;
            this.smallestOfTheLargest = new PriorityQueue<>();
            for (int value : nums) {
                add(value);
            }
        }

        public int add(int val) {
            smallestOfTheLargest.add(val);
            if (smallestOfTheLargest.size() > k) {
                smallestOfTheLargest.remove();
            }
            return smallestOfTheLargest.peek();
        }
    }
}
```

## What it costs

Each added value costs a logarithm of k to place and at most one removal of the same cost, so a stream of n values costs n logarithms of k, and the space is k values.

## On the official examples

- With k equal to three and the values four, five, eight and two, the answers are 4, 5, 5, 8 and 8.
- With k equal to four and the values seven, seven, seven, seven, eight and three, the answers are 7, 7, 7 and 8, because duplicates count as separate values.

## What to watch

- Keeping every value, which answers the question but pays for the whole stream.
- Dropping the largest instead of the smallest, which keeps the wrong end.
- Treating equal values as one, which is wrong when the kth largest is one of them.

![Diagram: the heap of the k largest](../diagrams/lg-solution-703.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Add the new value to a heap] --> B[Drop the smallest if there are more than k]
  B --> C[The heap holds the k largest]
  C --> D[Its smallest is the kth largest]
```

</details>

## Where to read next

[1038](binary-search-tree-to-greater-sum-tree-1038.md) reads the same order from a tree that already holds it.
