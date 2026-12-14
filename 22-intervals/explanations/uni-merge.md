# The merge and the length

## The rule

Sort the intervals on the left end. Hold one piece and walk the list: an interval that starts at or before the piece ends extends it to the larger of the two ends, and an interval that starts later closes the piece and starts a new one.

```java
    /** The pieces the union covers, sorted and disjoint. */
    public static List<int[]> mergeUnion(int[][] intervals) {
        List<int[]> pieces = new ArrayList<>();
        if (intervals.length == 0) {
            return pieces;
        }
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        int[] current = new int[] {sorted[0][0], sorted[0][1]};
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                pieces.add(current);
                current = new int[] {sorted[i][0], sorted[i][1]};
            }
        }
        pieces.add(current);
        return pieces;
    }
```

## Why one pass is enough

After sorting, every interval that could join the current piece is next to it. If the next interval starts after the current piece ends, no later interval can bridge the gap either, because the list is sorted on the left end. So the piece is finished and never has to be revisited.

## The length

The covered length is the sum over the pieces of end minus start, which is one line once the pieces exist.

```java
    /** The total length the intervals cover. */
    public static int unionLength(int[][] intervals) {
        int total = 0;
        for (int[] piece : mergeUnion(intervals)) {
            total += piece[1] - piece[0];
        }
        return total;
    }
```

## Counting the pieces and the gaps

Two more readings come off the same pieces: how many there are, and where the uncovered stretches lie.

```java
    /** How many disjoint pieces the union has. */
    public static int pieceCount(int[][] intervals) {
        return mergeUnion(intervals).size();
    }
```

```java
    /** The gaps between the pieces, as pairs of the moment one piece ends and the next begins. */
    public static List<int[]> gaps(int[][] intervals) {
        List<int[]> pieces = mergeUnion(intervals);
        List<int[]> gaps = new ArrayList<>();
        for (int i = 1; i < pieces.size(); i++) {
```

## What it costs

The sort dominates, the scan is one pass, and the pieces take space proportional to the list.

![Diagram: the merge](../diagrams/uni-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort on the left end] --> B[Extend the current piece]
    B[Extend the current piece] --> C[Or close it and start a new one]
    C[Or close it and start a new one] --> D[Sum end minus start]
```

</details>
