[Patterns](../README.md) | [Repository root](../README.md)

# Greedy Range Expansion

![Diagram: expand one range of reachable positions at a time and count the rounds](diagrams/greedy-range-expansion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every index reachable in one jump is a range] --> B[The next level is the union of those ranges]
  B[The next level is the union of those ranges] --> C[Keep the end of the current level]
  C[Keep the end of the current level] --> D[Close it and count]
  D[Close it and count] --> E[The count is the fewest jumps]
```

</details>

## Central idea and why it works

Some questions ask for the fewest steps to a target rather than whether it can be reached. The reachable positions then fall into rounds, and each round is a range: everything reachable in one step is a stretch, and everything reachable in the next round is the union of the stretches those positions offer, which is a stretch again. So the rounds are contiguous, and the boundary between one round and the next is a single position.

That is what makes a queue unnecessary. Keep the end of the round the walk is in and the furthest position anything in it reaches; when the walk arrives at the end, the round is finished, the count rises, and the next round runs to the furthest reach. One pass, two numbers, and the count is exact because every position that could shorten the answer was inside an earlier round.

## Complexity and when to choose it

One pass and two counters, so the positions once and no extra space; the expansion that names the rounds costs the same and keeps one range per round. Choose it when each position reaches a contiguous range of positions and the answer is a number of steps.

It is not the same reading as tracking the furthest reach alone. That answers whether a target can be reached; the count needs the round boundaries, and a walk that counts the times the reach grows counts the wrong thing. It also does not survive a rule that puts holes in the reachable set, where a flag per position and a sliding window are needed instead.

## Template implementation

```java
    /** Walks the array once, closing a level whenever the walk arrives at the end of the current one. */
    public static Run minJumps(int[] jumps) {
        if (jumps.length <= 1) {
            return new Run(true, 0, 0);
        }
        int last = jumps.length - 1;
        int levels = 0;
        int end = 0;
        int furthest = 0;
        int steps = 0;
        for (int at = 0; at < last; at++) {
            steps++;
            int landing = at + jumps[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                levels++;
                end = furthest;
                if (end >= last) {
                    return new Run(true, levels, steps);
                }
                if (end == at) {
                    return new Run(false, -1, steps);
                }
            }
        }
        return new Run(end >= last, end >= last ? levels : -1, steps);
    }
```

## Pitfalls

- Counting the times the furthest reach grows instead of the rounds.
- Stopping when the reach first covers the target, without closing the round and counting it.
- Reading the target as part of the current round when the round ends before it.
- Treating a rule with holes, such as a smallest step length or a blocked position, as if the rounds were contiguous.
- Extending a covered stretch with something that starts after its end, which walks over a gap and undercounts.

## Where to read next

- [Jump Game II](../21-greedy-algorithms/notes/08-jump-game-ii.md)
- [Why every level is a range](../21-greedy-algorithms/explanations/rng-levels.md)
- [Why the furthest reach cannot count the jumps](../21-greedy-algorithms/explanations/rng-count.md)
- [Jump Game II](../21-greedy-algorithms/solutions/jump-game-ii-45.md)
- [Video Stitching](../21-greedy-algorithms/solutions/video-stitching-1024.md)
- [Maximum Reach Tracking](maximum-reach-tracking.md)
