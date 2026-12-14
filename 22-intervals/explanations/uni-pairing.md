# The pairing reading

## The rule

Sort the starts and the ends apart and walk them together. A piece opens at the smallest unread start, and it closes when the smallest unread end is no later than the next unread start. The length is the sum of the closed pieces.

```java
    /** The same length from the starts and the ends sorted apart and paired by position. */
    public static int unionLengthByPairing(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        int[] starts = new int[intervals.length];
        int[] ends = new int[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int total = 0;
        int open = 0;
        int pieceStart = starts[0];
        for (int i = 0; i < starts.length; i++) {
            if (open == 0) {
                pieceStart = starts[i];
            }
            open++;
            if (i == starts.length - 1 || ends[i] <= starts[i + 1]) {
                total += ends[i] - pieceStart;
                open = 0;
            }
        }
        return total;
    }
```

## Why it agrees with the merge

Both readings are asking the same question at every step: how many intervals are open, and where the last one closed. The merge tracks the current piece's end, and the pairing tracks the smallest end still unread, which is the same moment for the first piece to close.

## Why it needs no pieces

The pairing never builds the merged list, so it is the cheaper reading when the length is the only question. It cannot answer where the pieces are, which is why the row keeps both.

## The boundary

A touching pair joins, because the end that equals the next start is no later than it. Reading the comparison the other way splits every touching pair and adds nothing to the length, which is the same tie rule the chapter's platform row uses.

## What it costs

Two sorts and one walk, with no output list.

![Diagram: the pairing](../diagrams/uni-pairing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the starts and the ends] --> B[Walk them together]
    B[Walk them together] --> C[A piece closes at the next start]
    C[A piece closes at the next start] --> D[Sum the closed pieces]
```

</details>
