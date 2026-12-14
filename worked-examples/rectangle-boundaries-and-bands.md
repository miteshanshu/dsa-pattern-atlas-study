# Rectangle boundaries and compressed-band states

[Arrays](../04-arrays/README.md) | [Main lesson](../04-arrays/notes/30-2d-subarray-problems.md) | [Root](../README.md)

## One table entry before a rectangle query

Use `[[2,-1,3],[0,4,-2]]`. P[r][c] covers rows before r and columns before c. A zero row and zero column represent empty prefixes. The build keeps the current row's running sum instead of combining overlapping rectangles.

Each step lists the cell, current row total, prefix above, and new table entry.

- Cell (0,0) is 2. Row total 2 plus P[0][1]=0 gives P[1][1]=2.
- Cell (0,1) is -1. Row total 1 plus P[0][2]=0 gives P[1][2]=1.
- Cell (0,2) is 3. Row total 4 plus P[0][3]=0 gives P[1][3]=4.
- Cell (1,0) is 0. Row total 0 plus P[1][1]=2 gives P[2][1]=2.
- Cell (1,1) is 4. Row total 4 plus P[1][2]=1 gives P[2][2]=5.
- Cell (1,2) is -2. Row total 2 plus P[1][3]=4 gives P[2][3]=6.

The lower-right entry 6 is the whole matrix total. It is not just the last row's total 2. For query `[1,2) x [1,3)`, throughRight is P[2][3]-P[1][3]=6-4=2. beforeLeft is P[2][1]-P[1][1]=2-2=0. Their difference 2 equals 4-2. Empty height makes both strip differences zero. This is the actual grouping in RectangleSums, not a different handwritten implementation.

## Every boundary of the counting example

Now use `[[1,-1],[-1,1]]` with target 0. The matrix has two rows and two columns, so the implementation pairs rows. It starts with a zero band for top 0. Adding row 0 gives [1,-1]. Extending bottom to row 1 adds [-1,1] and gives [0,0]. Starting at top 1 resets the band, then produces [-1,1].

A frequency map belongs to one fixed band. Boundary 0 is before the band's first element. A stored prefix occurrence names an earlier boundary, not a cell with that value.

The following states use `position: prefix / wanted / earlier frequency / added matches / zero frequency after recording`.

**Band [1,-1].** Position 0 gives `1 / 1 / 0 / 0 / 1`. Position 1 gives `0 / 0 / 1 / 1 / 2`. Local total is 1.

**Band [0,0].** Position 0 gives `0 / 0 / 1 / 1 / 2`. Position 1 gives `0 / 0 / 2 / 2 / 3`. Local total is 3.

**Band [-1,1].** Position 0 gives `-1 / -1 / 0 / 0 / 1`. Position 1 gives `0 / 0 / 1 / 1 / 2`. Local total is 1.

Each band begins with `{0=1}`. Its prefix and local count begin at zero. The three band totals are 1,3,1. Adding them yields five coordinate-distinct nonempty rectangles.

![Diagram: rectangle boundary states](diagrams/rectangle-boundary-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["Band [0,0] starts with prefix 0 occurring once"] --> B["First 0: wanted 0 has 1 earlier boundary"]
  B --> C["Record prefix 0: frequency becomes 2"]
  C --> D["Second 0: wanted 0 has 2 earlier boundaries"]
  D --> E["Record prefix 0: frequency becomes 3"]
  E --> F["Matches 1+2=3, not 2 and not 5"]
```

</details>

Editable [source](diagrams/rectangle-boundary-states.mmd). The diagram isolates the middle band. The prefix value never changes, but the number of eligible boundaries does. A set would find only one prior value at each position and undercount. Recording first would count the current boundary, which is an empty interval, and overcount.

## Three mistakes that small states expose

If the map from band [1,-1] survives into [0,0], its old boundaries refer to a different fixed row pair. Their numerical equality does not make them valid starts. If the band is not reset for a new top, row 0 is incorrectly included in later rectangles. If a solver stores only the minimum prefix, it can find a maximum sum but cannot recover every target-count start.

Transpose this 2x2 example and the counts stay the same. More generally, the map `(top, left, bottom, right) -> (left, top, right, bottom)` is a bijection on transposed rectangles. For a 3x1 matrix, the code pairs columns and scans row positions. This is an access-orientation change, not a different target problem.

## Overflow and ownership traces

For `[Integer.MAX_VALUE,1]`, the mathematical whole-row sum is 2147483648. Storing it in int would wrap to Integer.MIN_VALUE and could create a false match for that target. Our long band and prefix preserve it. The general count returns one for target 2147483648 and zero for Integer.MIN_VALUE. Tests compare these results to direct BigInteger cell scans.

A target can be Long.MIN_VALUE while a running prefix is positive. Their mathematical difference is above Long.MAX_VALUE. No stored long prefix can equal it, so skipping that lookup is correct. This does not excuse overflow in a band total or final count. Those operations throw if their result is outside long. No huge allocation is used to pretend to test every possible overflow state.

RectangleSums stores computed totals, not the original row references. Changing matrix[0][0] after construction does not change an old query. Replacing a row reference with null after construction also does not change the owned table. Construction itself and TargetRectangles.count require stable input while running.

## How this was checked

The tests enumerate small binary and ternary rectangular matrices, scan every candidate's actual cells with BigInteger, and compare both region totals and target counts. Seeded full-int cases, transposes, empty/ragged/null shapes, invalid bounds, detached ownership and checked adapter narrowing cover different contracts. The 65536-column zero case checks that a legitimate count can exceed int and that shorter-axis pairing matters. These checks do not certify unlimited memory or arbitrary-precision arithmetic.

Continue with the [prefix guide](../patterns/2d-prefix-sum.md), [compression guide](../patterns/row-compression.md), [selection comparison](../comparisons/rectangle-prefix-vs-compression.md) and [practice](../problem-sets/rectangle-sums-and-target-counts.md).
