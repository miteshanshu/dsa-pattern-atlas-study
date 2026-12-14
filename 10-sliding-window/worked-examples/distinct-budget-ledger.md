# Eight settled repairs, one best witness and twenty-one ranges

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Input and actual output

The [Java 17 demo](../src/main/java/atlas/window/DistinctBudgetDemo.java) reads [1, 2, 1, 3, 3, 2, 2, 4] with K 2. Run it after compilation with `java -cp 10-sliding-window/target/classes atlas.window.DistinctBudgetDemo` from the repository root. This is retained actual stdout, not a hand-written expected trace.

```text
Step[right=0, token=1, beforeLeft=0, left=0, distinct=1, best=Range[start=0, end=1], count=1]
Step[right=1, token=2, beforeLeft=0, left=0, distinct=2, best=Range[start=0, end=2], count=3]
Step[right=2, token=1, beforeLeft=0, left=0, distinct=2, best=Range[start=0, end=3], count=6]
Step[right=3, token=3, beforeLeft=0, left=2, distinct=2, best=Range[start=0, end=3], count=8]
Step[right=4, token=3, beforeLeft=2, left=2, distinct=2, best=Range[start=0, end=3], count=11]
Step[right=5, token=2, beforeLeft=2, left=3, distinct=2, best=Range[start=0, end=3], count=14]
Step[right=6, token=2, beforeLeft=3, left=3, distinct=2, best=Range[start=3, end=7], count=18]
Step[right=7, token=4, beforeLeft=3, left=5, distinct=2, best=Range[start=3, end=7], count=21]
best = Range[start=3, end=7]
atMost = 21
scalar = TextRange[tokens=Range[start=0, end=4], utf16=Range[start=0, end=6]]
```

## Read the transitions

At right 0, 1 and 2, the suffix lengths are 1, 2 and 3. Their cumulative valid-suffix counts are 1, 3 and 6. At right 3, adding 3 creates support {1, 2, 3}. Removing the first 1 leaves a second 1, so support remains 3. Removing 2 erases that key. Left 2 gives [1, 3], length 2, and cumulative count 8. The earlier best [0, 3) survives.

At right 4, another 3 spends no extra type; length 3 adds three ranges, total 11. At right 5, adding 2 forces the last 1 out, so left 3 gives [3, 3, 2], length 3, total 14. This ties the old best rather than replacing its earlier start.

At right 6, another 2 extends the settled suffix to [3, 3, 2, 2], length 4. Best becomes [3, 7), and total 18. At right 7, adding 4 forces both 3 copies out before support drops. Final suffix [2, 2, 4] starts 5 and has length 3. Best stays [3, 7), total 21. Returning the final suffix would lose the actual optimum.

## What each event means

beforeLeft and left expose how many positions expired, but distinct is the settled positive support, not a copy of the whole frequency map. best is the earliest maximum found so far. count includes all valid nonempty ranges in the processed prefix. A capped trace retains only its first events while still scanning everything.

The scalar example contains a, smiley, a, smiley, b. With K 2, the earliest four-token witness occupies UTF-16 [0, 6). The smiley is U+1F642 and uses two UTF-16 units each time. This is a scalar contract, not a claim about visible grapheme clusters.

## Check the proof against the numbers

At right 3, all starts below 2 are invalid, and starts 2 and 3 are valid, so exactly two ranges end there. At right 7, starts 5, 6 and 7 are valid, so exactly three more ranges are counted. The [repair proof](../patterns/distinct-budget-shrink.md) explains why every endpoint follows this same boundary argument.

## Visual explanation

![Diagram: Eight settled repairs, one best witness and twenty-one ranges](../diagrams/distinct-budget-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read eight tokens with budget two"] --> B
 B["First new third type expires two positions"] --> C
 C["Zero copies erase a support key"] --> D
 D["Four-token best becomes range 3 through 7"] --> E
 E["Final suffix is shorter than saved best"] --> F
 F["Suffix lengths sum to twenty-one"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-ledger.mmd).
