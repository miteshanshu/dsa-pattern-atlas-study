[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 10. Two Unique Numbers

## The problem in one line

Two values in an array appear once and every other value appears twice, and the answer is those two values: XOR the whole array to get them combined, then split the array on a bit where they differ.

## Why it works

Folding the array cancels every pair, so what remains is the XOR of the two singles. That combined value is not zero, because the two singles differ, so it has at least one set bit. At that bit the two singles disagree: one has it and one does not, and every pair has both copies on the same side, so each side cancels down to exactly one single.

The bit to choose is the lowest set bit of the combined value, `both & -both`. Any set bit of the combined value would do, and the lowest is the one that is cheapest to find.

## Two routes to the same pair

- [Splitting on the set bit](../explanations/pr-split.md) reads the array twice and keeps two running values.
- Counting keeps a map and names both values seen once.

The [comparison](../comparisons/pr-forms.md) puts them side by side, and the [worked ledger](../worked-examples/pr-ledger.md) splits one, two, three, two, one, four into three and four.

## The code

```java
    /** The XOR of the whole array is the XOR of the two singles, and any set bit of it splits them apart. */
    public static PairStats split(int[] values) {
        require(values);
        int both = 0;
        for (int value : values) {
            both ^= value;
        }
        if (both == 0) {
            throw new IllegalArgumentException("no two values appear once");
        }
        int bit = both & -both;
        int first = 0;
        int second = 0;
        for (int value : values) {
            if ((value & bit) == 0) {
                first ^= value;
            } else {
                second ^= value;
            }
        }
        return new PairStats(values.length, bit, Math.min(first, second), Math.max(first, second));
    }
```

## Where it goes wrong

- Splitting on a bit that is zero in the combined value, which puts both singles on the same side.
- Forgetting that pairs land on the same side, so a side can hold pairs as well as one single.
- Reporting the two values unsorted, which makes two correct answers look different.
- Reading the array once and expecting both values, when the split needs a second pass.

![Diagram: fold, take a set bit, split, fold each side](../diagrams/10-two-unique-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Array of pairs and two singles] --> B[XOR every value]
  B --> C[The two singles combined]
  C --> D[Take its lowest set bit]
  D --> E[Split the array by that bit]
  E --> F[XOR each side]
  F --> G[Both singles]
```

</details>
