# Practice

The row's own problem is Partition Labels, which the row teaches through its own class and demo. The practice below is the same reading on two problems where the last occurrence decides the cut.

## 2405 Optimal Partition of String

Split a string into the fewest parts so that no part repeats a character.

1. Walk the string and keep the characters the current part has already used.
2. When a character repeats, close the part at once and start the next one with it.
3. Count the parts.

This is the row's idea run forwards. There the last occurrence told you how far a part must reach; here a repeat tells you a part cannot reach further, and the cut is forced in the other direction.

[Hints and the solution](../solutions/optimal-partition-of-string-2405.md)

## 1525 Number of Good Ways to Split a String

Count the splits where the two sides have the same number of distinct characters.

1. Record how many distinct characters sit to the right of every position.
2. Walk the cut from left to right, adding characters to the left side and removing them from the right count.
3. Count the cuts where the two counts match.

This is the same bookkeeping with two tables instead of one: a character leaves the right side exactly when its last occurrence on that side is passed.

[Hints and the solution](../solutions/number-of-good-ways-to-split-a-string-1525.md)

## What the two add

Both are one pass with a small table of character counts. Both are checked against a second reading: the partition against an exhaustive search over every set of cuts, and the split count against recounting both sides at every cut.

![Diagram: the practice route](../diagrams/plb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One pass with a character table] --> B[2405 cuts when a letter repeats]
    B --> C[1525 counts splits as letters leave]
    C --> D[Both checked by a second reading]
```

</details>
