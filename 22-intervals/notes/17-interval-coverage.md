# 17. Interval Coverage

![Diagram: the two coverage readings side by side](../diagrams/17-interval-coverage.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Two questions about a covered stretch] --> B[An array of steps becomes rounds]
    B[An array of steps becomes rounds] --> C[Keep the round end and the furthest reach]
    C[Keep the round end and the furthest reach] --> D[Close the round and count]
    D[Close the round and count] --> E[Ranges grow the stretch from zero]
    E[Ranges grow the stretch from zero] --> F[Take the range that reaches furthest]
    F[Take the range that reaches furthest] --> G[A gap means impossible]
```

</details>

## The problem in one line

A stretch has to be covered, from a start to a target, and the question is how few pieces it takes, or how many steps. The pieces are steps of an array or ranges of a list, and one walk answers both.

## The convention first

Positions are indexes, and a round of the walk covers a contiguous run of them. A range is half-open in this row's own reading, so a range that ends where the next begins leaves no gap, and the covered stretch grows to the end the range reports. The target is the last index of the array or the end of the range to cover, and reaching it inside a round counts that round.

## Two questions, three readings

The count of steps comes from the rounds of an array: everything reachable in one step is a stretch, the next round is the union of the stretches those positions offer, and a walk that keeps the end of its round and the furthest reach counts the rounds. The count of ranges comes from the same idea over a list: the covered stretch starts at zero, and the range that starts inside the stretch and ends furthest extends it, one range per round. Whether the target can be reached at all is a third question, and the furthest reach alone answers it without any count.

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

## On the lesson runs

On the array 2, 3, 1, 1, 4 the rounds end at indexes 0, 2 and 4, so two jumps reach the last index. The walled array 3, 2, 1, 0, 4 has one round ending at index 3 and stops there, so it answers minus one, and the single-element array answers zero. On the six clips the answer is three, two clips that only touch still cover ten, and a pair that leaves a hole answers minus one.

## What it costs

The array walk is one pass with two counters and no extra space. The range walk sorts the ranges once and then reads each range once, so it costs the sort plus the ranges. The furthest reach alone is one pass.

## What the count does not answer

A count says nothing about which pieces were used, and a reach says nothing about how few rounds it took: the reach of the walled array is index 3 while the answer is minus one. The walk that counts the times the reach grows counts the wrong thing, which is why the round ends are kept.

## Where to read next

- [The array reading](../explanations/icv-jumps.md)
- [The range reading](../explanations/icv-clips.md)
- [The four questions side by side](../comparisons/icv-forms.md)
- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
