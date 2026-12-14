# Eight reads separate live conflicts from stale history

[Chapter](../README.md) | [Repository](../../README.md)

## Follow the actual batch

The [demo source](../src/main/java/atlas/window/UniqueTokenWindowDemo.java) reads [9, 4, 6, 4, 9, 7, 6, 8]. Offsets are half-open, and the earliest tied optimum remains best. A previous position of -1 means the token has not appeared. The map stores historical latest positions; the live suffix is recovered from left.

### Read 0, incoming 9

No previous occurrence. Left moves from 0 to 0.

The live range is [0, 1). The earliest best is [0, 1).

### Read 1, incoming 4

No previous occurrence. Left moves from 0 to 0.

The live range is [0, 2). The earliest best is [0, 2).

### Read 2, incoming 6

No previous occurrence. Left moves from 0 to 0.

The live range is [0, 3). The earliest best is [0, 3).

### Read 3, incoming 4

The previous occurrence is at index 1. Left moves from 0 to 2.

The live range is [2, 4). The earliest best is [0, 3).

### Read 4, incoming 9

The previous occurrence is at index 0. Left moves from 2 to 2.

The live range is [2, 5). The earliest best is [0, 3).

### Read 5, incoming 7

No previous occurrence. Left moves from 2 to 2.

The live range is [2, 6). The earliest best is [2, 6).

### Read 6, incoming 6

The previous occurrence is at index 2. Left moves from 2 to 3.

The live range is [3, 7). The earliest best is [2, 6).

### Read 7, incoming 8

No previous occurrence. Left moves from 3 to 3.

The live range is [3, 8). The earliest best is [3, 8).

At right 3, a set repair removes 9 at index 0, then 4 at index 1. A single removal would leave two copies of 4 after insertion. A map repair moves to 2 in one boundary update. At right 4, historical 9 at 0 lies outside the live suffix, so the maximum preserves left 2. The suffix [2, 5) ties the earlier length three, which remains best.

At right 6, the old 6 is live at index 2. Left becomes 3. The new length four ties [2, 6), so best stays there. The last 8 creates the first length-five answer [3, 8). The quadratic and both linear implementations agree.

## Text projection is a separate coordinate example

The text demo uses a, smiling face, b, smiling face, c. Its first unique maximum is three scalar values. The original UTF-16 boundary is [0, 4), not [0, 3), because the supplementary face uses two units. The final text copy is made only after choosing the answer. The [contract](../patterns/unique-token-contract.md) explains full surrogate validation and the absence of normalization or grapheme segmentation.

## Actual Java 17 stdout

The captured output below comes from the staged executable with UTF-8 output encoding. It is not an online judge verdict.

```text
tokens = [9, 4, 6, 4, 9, 7, 6, 8]
quadratic = Range[start=3, end=8]
set = Range[start=3, end=8]
last seen = Range[start=3, end=8]
Step[right=0, incoming=9, previous=-1, leftBefore=0, leftAfter=0, best=Range[start=0, end=1]]
Step[right=1, incoming=4, previous=-1, leftBefore=0, leftAfter=0, best=Range[start=0, end=2]]
Step[right=2, incoming=6, previous=-1, leftBefore=0, leftAfter=0, best=Range[start=0, end=3]]
Step[right=3, incoming=4, previous=1, leftBefore=0, leftAfter=2, best=Range[start=0, end=3]]
Step[right=4, incoming=9, previous=0, leftBefore=2, leftAfter=2, best=Range[start=0, end=3]]
Step[right=5, incoming=7, previous=-1, leftBefore=2, leftAfter=2, best=Range[start=2, end=6]]
Step[right=6, incoming=6, previous=2, leftBefore=2, leftAfter=3, best=Range[start=2, end=6]]
Step[right=7, incoming=8, previous=-1, leftBefore=3, leftAfter=3, best=Range[start=3, end=8]]
scalar witness = TextRange[tokens=Range[start=0, end=3], utf16=Range[start=0, end=4]]
selected = a🙂b
```

The [core tests](../src/test/java/atlas/window/UniqueTokenWindowTest.java) compare every reported best against independent pair checks and recompute the earliest valid boundary from all equal pairs in each prefix. A cap changes only how many diagnostic frames are retained.


## Visual explanation

![Diagram: Eight reads separate live conflicts from stale history](../diagrams/unique-token-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[9 4 6 gives left 0] --> B[Incoming 4 forces left 2]
 B --> C[Incoming 9 has stale old index 0]
 C --> D[Keep left 2]
 D --> E[Incoming 7 grows best length 4]
 E --> F[Incoming 6 forces left 3]
 F --> G[Incoming 8 grows best length 5]

```

</details>

[Editable diagram source](../diagrams/unique-token-ledger.mmd).
