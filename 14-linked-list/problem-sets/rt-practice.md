[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for lengths and rings

## The picks

- 2946 Matrix Similarity After Cyclic Shifts, Easy, free. Every row of a matrix is shifted cyclically by k, left on even rows and right on odd ones, and the question is whether the result equals the original, which uses the row's length to turn k into a position.
- 1560 Most Visited Sector in a Circular Track, Easy, free. A marathon walks a ring of n sectors in ascending order, and the answer is the sectors visited most, which is the row's closed ring walked one step at a time.

Both were read from their official statements before anything was written, and neither appears in this repository or in the handbook.

## Why these two and not 61

Problem 61 is the row itself and this chapter already holds it, so no practice slot is spent on it here.

The honest statement of the fit is that neither pick rotates a chain. 2946 reduces a shift by a row's length and then compares cells by position, and 1560 walks a ring of numbered sectors and counts visits. The two halves of the row are there, the length and the ring, but the cut and the relinking are not, and those are covered by the row's own code, tests and ledger. The free-and-unused list for this topic holds nothing left that rotates a chain in place.

## What 2946 asks of the length

The matrix has at most twenty five rows and twenty five columns, values up to twenty five, and k up to fifty. Each row shifts by k, so the row's length turns k into a position: a row of length four shifted by eight is unchanged, and the remainder is what matters.

The failure mode is shifting every row the same way, which ignores that even rows shift left and odd rows shift right, or shifting by k without reducing it, which walks off the end of the row. The route compares each cell with the cell that lands on it, which needs no shifted copy at all.

## What 1560 asks of the ring

The track has between two and a hundred sectors, the rounds array holds one more entry than there are rounds, and no two consecutive entries are equal. The walk always moves in ascending order, wrapping from n back to one.

The failure mode is counting only the sectors named in the rounds, which misses every sector passed through, or walking the ring without a bound, which never stops. The route counts each sector and takes the highest, which is a direct walk; the first and last round alone also answer the set, and the tests use that as the independent check.

## How to check yourself

For 2946, the three official examples are false, true and true. For 1560, four sectors with the rounds one, three, one, two answer the sectors one and two; two sectors with the alternating rounds answer two; and seven sectors with the rounds one, three, five, seven answer all seven.

Every official example of each is in the tests, with two hundred random cases behind each, and the second problem is also checked against the first and last round shortcut.

![Diagram: A length, and a ring](../diagrams/rt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2946 shifts each row"]
 A --> B["1560 walks a ring"]
 B --> C["Both use the length"]
 C --> D["Neither turns a chain"]
```

</details>

## Where to read the solutions

- [2946 Matrix Similarity After Cyclic Shifts](../solutions/matrix-similarity-after-cyclic-shifts-2946.md)
- [1560 Most Visited Sector in a Circular Track](../solutions/most-visited-sector-in-a-circular-track-1560.md)
