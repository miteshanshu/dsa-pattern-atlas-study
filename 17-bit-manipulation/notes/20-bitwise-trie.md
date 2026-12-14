[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 20. Bitwise Trie

## The problem in one line

A trie of bits has one level per bit position, so a walk down it decides one bit of an answer at a time and counts whole groups of values without ever comparing two of them.

## Why it works

Comparing every pair of values costs the square of their number, which is too much as soon as the list grows. A trie of bits replaces the comparison with a walk: every value is stored as a path from the top bit to the bottom, so the values that share a prefix share a path, and the count kept at each node says how many values pass through it.

A walk down that tree answers a question about all the values at once. To count how many values have a small xor with a given value, read the limit's bits from the top: where the limit has a one, every value that matches the given value's bit at that position is already below the limit, so its whole branch is added and the walk continues down the other branch; where the limit has a zero, only the matching branch can stay below it. The walk ends after one pass over the bits, having added a few branch counts instead of visiting every value.

The same tree answers a second question without changing shape: insert each value, count what is below a limit, then subtract the count below a smaller limit, and the difference is how many values fall inside the range.

## Two walks, one tree

- [Inserting a value](../explanations/bt-insert.md), one level per bit.
- [Counting below a limit](../explanations/bt-count.md), deciding a bit at a time.

The [comparison](../comparisons/bt-forms.md) puts the two walks side by side, and the [worked ledger](../worked-examples/bt-ledger.md) walks one, two and three.

## The code

```java
    /** How many inserted values x have (x xor value) below the limit. */
    public long countBelow(int value, long limit) {
        if (value < 0) {
            throw new IllegalArgumentException("negative value " + value);
        }
        if (limit <= 0) {
            return 0;
        }
        if (limit >= (1L << (TOP + 1))) {
            return inserted;
        }
        int node = 0;
        long counted = 0;
        for (int bit = TOP; bit >= 0; bit--) {
            if (node < 0) {
                return counted;
            }
            int digit = (value >>> bit) & 1;
            int limitBit = (int) ((limit >>> bit) & 1);
            steps++;
            if (limitBit == 1) {
                int same = child[digit][node];
                if (same >= 0) {
                    counted += through[same];
                }
                node = child[1 - digit][node];
            } else {
                node = child[digit][node];
            }
        }
        return counted;
    }
```

## Where it goes wrong

- Walking from the lowest bit up, which throws away the order the counts depend on.
- Adding a branch count when the limit's bit is zero, which counts values that are above the limit.
- Forgetting that the limit itself is not counted, so a limit of one counts only the same value.
- Reading a node that does not exist without stopping, which walks off the tree.

![Diagram: one level per bit](../diagrams/20-bitwise-trie.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A value's bits] --> B[One level per bit]
  B --> C[Follow the bit, or the other one]
  C --> D[Count what passes through]
  D --> E[The walk answers without comparing pairs]
```

</details>
