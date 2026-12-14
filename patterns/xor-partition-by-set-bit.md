[Patterns](../README.md) | [Repository root](../README.md)

# XOR Partition by Set Bit

## Central idea and why it works

Folding an array where every value appears twice cancels everything, so folding an array where exactly two values appear once leaves those two combined. The combined value is not zero, because the two values differ, so it has a set bit, and at that bit the two values disagree. Partitioning the array on that bit puts both copies of every pair on the same side, because a pair's two copies have the same bits, and puts the two singles on opposite sides. Each side then folds down to one value, and the two values are the answer.

The rules:

- Fold the array once to get the two values combined.
- Refuse the array when the fold is zero, because then no bit separates two values.
- Take the lowest set bit of the combined value, which is `both & -both`.
- Fold each side separately and report the two values in a fixed order.

## Complexity and when to choose it

Two passes over the array and two numbers of memory, so linear time and constant space. Choose it whenever exactly two values appear an odd number of times and the rest cancel, and prefer it over a counting map whenever extra space is forbidden.

## Template implementation

The row's engine: fold, take the lowest set bit, and fold each side.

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

- Splitting on a bit that is clear in the combined value, which leaves both singles on one side.
- Forgetting the second pass, when the first pass's running value is the combined pair and not either value.
- Reporting the values in the order they were found, so the same answer looks different on different arrays.
- Treating a zero fold as a valid split, when it means the array has no two singles.

![Diagram: fold, split on a set bit, fold each side](diagrams/xor-partition-by-set-bit.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Array with two singles] --> B[XOR everything]
  B --> C[Two singles combined]
  C --> D[Lowest set bit]
  D --> E[Split by that bit]
  E --> F[XOR each side]
  F --> G[One single each]
```

</details>
