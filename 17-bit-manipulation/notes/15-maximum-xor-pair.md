[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 15. Maximum XOR Pair

## The problem in one line

The largest XOR of two values is decided bit by bit from the top, because a one at a high bit beats every combination of lower bits, so both routes here fix the high bits first and only then look lower.

## Why it works

Two routes reach the same answer. A [binary trie](../explanations/mx-trie.md) stores every value's bits from the top, and asking for a value's best partner means walking the branch that differs at each bit, which is the opposite bit whenever it exists. [Bitwise greedy](../explanations/mx-greedy.md) never builds a tree: at each bit it assumes the answer can gain a one, and checks whether two prefixes exist whose XOR is that wanted prefix.

Both work because a higher bit outweighs all lower bits together. The trie pays for structure; the greedy pays for a set of prefixes per bit.

## Two routes to the same pair

- [The trie](../explanations/mx-trie.md) is the one to use when the values arrive as a stream and queries are interleaved, as in 1707.
- [The greedy](../explanations/mx-greedy.md) is the shorter one when the whole array is known.

The [comparison](../comparisons/mx-forms.md) puts them side by side, and the [worked ledger](../worked-examples/mx-ledger.md) walks six values.

## The code

```java
    /** Grows the answer one bit at a time, keeping only the prefixes that could produce it. */
    public static MaxStats greedy(int[] values) {
        require(values);
        int best = 0;
        int steps = 0;
        for (int bit = 30; bit >= 0; bit--) {
            best <<= 1;
            java.util.Set<Integer> prefixes = new java.util.HashSet<>();
            for (int value : values) {
                prefixes.add(value >>> bit);
                steps++;
            }
            int wanted = best | 1;
            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ wanted)) {
                    best = wanted;
                    break;
                }
            }
        }
        return new MaxStats(steps, 31, best);
    }
```

## Where it goes wrong

- Walking the bits from the bottom, which lets a low bit decide before a high one.
- Keeping the wanted prefix when no pair produces it, which reports an answer that does not exist.
- Building the trie from the low bit, which groups values by the least significant bit first.
- Forgetting that a value may be paired with itself, which answers zero when the array holds one value.

![Diagram: bits from the top, prefer the opposite](../diagrams/15-maximum-xor-pair.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Bits from the top]
  B --> C[Trie, or prefix set]
  C --> D[Prefer the opposite bit]
  D --> E[Largest pair XOR]
```

</details>
