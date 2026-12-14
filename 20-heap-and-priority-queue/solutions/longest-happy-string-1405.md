[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1405. Longest Happy String

## The statement

Build the longest string of a, b and c that uses no more of a letter than it was given and never places three of the same letter in a row.

## Hints

1. The letter with the most of itself left is the one worth spending, because it is the one that will run out of room.
2. A max heap of the counts gives that letter in constant time.
3. When the top letter would make three in a row, spend the next letter instead and put the top back untouched.

## The solution

```java
import java.util.PriorityQueue;

/** LeetCode 1405. Longest Happy String. */
public final class Q1405 {

    private Q1405() {
    }

    /**
     * The longest string over a, b and c with no three of a letter in a row and no more of a letter
     * than it was given.
     *
     * <p>The letter with the most of itself left is the one worth spending, so the counts sit in a
     * max heap. When the top letter would make three in a row, the next letter is spent instead and
     * the top goes back untouched, which is the whole of the greedy rule.</p>
     */
    public static String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> counts = new PriorityQueue<>((x, y) -> y[0] - x[0]);
        if (a > 0) {
            counts.add(new int[] {a, 0});
        }
        if (b > 0) {
            counts.add(new int[] {b, 1});
        }
        if (c > 0) {
            counts.add(new int[] {c, 2});
        }
        StringBuilder out = new StringBuilder();
        while (!counts.isEmpty()) {
            int[] top = counts.poll();
            char letter = (char) ('a' + top[1]);
            int length = out.length();
            if (length >= 2 && out.charAt(length - 1) == letter && out.charAt(length - 2) == letter) {
                if (counts.isEmpty()) {
                    break;
                }
                int[] next = counts.poll();
                out.append((char) ('a' + next[1]));
                next[0]--;
                if (next[0] > 0) {
                    counts.add(next);
                }
                counts.add(top);
            } else {
                out.append(letter);
                top[0]--;
                if (top[0] > 0) {
                    counts.add(top);
                }
            }
        }
        return out.toString();
    }
}
```

## What it costs

One heap of at most three entries, and one round per character written, so the work is the length of the answer and the space is constant.

## On the official examples

- One a, one b and seven c answer ccaccbcc, which is eight characters and never repeats a letter three times.
- Seven a, one b and no c answer aabaa, which spends five of the eight letters because the a's run out of legal places.
- Nothing of any letter answers the empty string.

## Why the greedy rule is right

Spending the letter with the most left keeps the remaining counts as even as they can be, and an even spread is exactly what avoids three in a row. When the top letter cannot be spent, spending the next one is the only legal move that keeps the top letter available for the round after, which is why the answer is the longest possible and not merely a long one.

![Diagram: the letter with the most left goes first](../diagrams/mx-solution-1405.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Put the letters left in a heap of the largest] --> B[Spend the letter with the most left]
  B --> C[If it would make three in a row, spend the next one]
  C --> D[Put the letters back and repeat]
```

</details>

## Where to read next

- [The guide this row reuses](../../patterns/heap-invariant-and-heapify.md)
- [The counts that remove the most](reduce-array-size-to-the-half-1338.md)
- [The row that states the rule](../notes/02-max-heap.md)
