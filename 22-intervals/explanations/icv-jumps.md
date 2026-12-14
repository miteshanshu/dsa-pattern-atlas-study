# The array reading: rounds and the furthest reach

![Diagram: the round end and the furthest reach](../diagrams/icv-jumps.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Index zero starts round one] --> B[The round ends where the walk stands]
    B[The round ends where the walk stands] --> C[The furthest reach is the best landing]
    C[The furthest reach is the best landing] --> D[At the round end the count rises]
    D[At the round end the count rises] --> E[The next round runs to the reach]
    E[The next round runs to the reach] --> F[Reaching the last index stops it]
```

</details>

## The rule

Walk the array from index zero, keeping the end of the round the walk is in and the furthest index anything in that round reaches. When the walk arrives at the round end, the round is finished, the count rises, and the next round runs to the furthest reach.

```java
    /** Fewest jumps from index zero to the last index, or -1 when it cannot be reached. */
    public static int minJumps(int[] jumps) {
        if (jumps == null || jumps.length == 0) {
            return -1;
        }
        int last = jumps.length - 1;
        if (last == 0) {
            return 0;
        }
        int end = 0;
        int furthest = 0;
        int count = 0;
        for (int at = 0; at < last; at++) {
            int landing = at + jumps[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                count++;
                end = furthest;
                if (end >= last) {
                    return count;
                }
                if (end == at) {
                    return -1;
                }
            }
        }
        return -1;
    }
```

## Why the rounds are contiguous

Everything reachable in one step from a single index is a stretch of indexes, and the next round is the union of the stretches the current round's indexes offer. Each of those stretches starts inside the current round, so their union is a stretch again, and the boundary between two rounds is one index. That is why a queue is not needed and why two numbers are enough.

## Why the round ends are kept

The furthest reach alone answers whether the last index can be reached, not how few jumps it takes. On 1, 2, 3, 4, 5 the reach grows at each of the first four indexes while the fewest jumps is three, because the round boundaries are what the count follows.

```java
    /** The last index each round reaches, the first entry being the start index. */
    public static int[] levelEnds(int[] jumps) {
        if (jumps == null || jumps.length == 0) {
            return new int[] {0};
        }
        int last = jumps.length - 1;
        int[] ends = new int[jumps.length + 1];
        int kept = 0;
        ends[kept++] = 0;
        int end = 0;
        int furthest = 0;
        for (int at = 0; at < last; at++) {
            int landing = at + jumps[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                if (furthest <= at) {
                    break;
                }
                ends[kept++] = Math.min(furthest, last);
                end = furthest;
                if (end >= last) {
                    break;
                }
            }
        }
        return Arrays.copyOf(ends, kept);
    }
```

## Why a stuck round means impossible

If a round ends without extending the reach, nothing beyond it can ever be reached: every index in the round has been read and none of them lands further. That is the case the walk reports as minus one rather than as the rounds it closed before giving up.

## Where to read next

- [The range reading](icv-clips.md)
- [The ledger of cases](../worked-examples/icv-ledger.md)
- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
