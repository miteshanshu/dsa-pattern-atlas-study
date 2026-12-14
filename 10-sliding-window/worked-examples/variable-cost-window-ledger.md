# Two objectives on one six-cost input

[Chapter](../README.md) | [Repository](../../README.md)

Use costs [2, 0, 3, 1, 0, 4]. For longest and count, budget is 4. For shortest, target is 4. Positions are original and zero-based. The [demo](../src/main/java/atlas/window/VariableCostWindowDemo.java) prints these results from the compiled implementation.

## Longest at most 4

- End 0: add 2. Remove nothing. Left 0, sum 2, width 1. Best [0, 1).
- End 1: add 0. Remove nothing. Left 0, sum 2, width 2. Best [0, 2).
- End 2: add 3. Remove position 0. Left 1, sum 3, width 2. Best [0, 2).
- End 3: add 1. Remove nothing. Left 1, sum 4, width 3. Best [1, 4).
- End 4: add 0. Remove nothing. Left 1, sum 4, width 4. Best [1, 5).
- End 5: add 4. Remove positions 1, 2 and 3. Left 4, sum 4, width 2. Best [1, 5).

At end 2 the newly added 3 makes sum 5. Removing cost 2 leaves 3. The current width 2 ties the earlier best, so [0,2) remains. At end 5, the sum becomes 8. Removing index 1's zero changes no sum. Removing index 2's 3 gives 5, still over budget. Removing index 3's 1 gives 4 and restores validity. Index 4's zero stays because equality is allowed. One if would not restore this state.

The best result is `Range[start=1, end=5, sum=4]`, containing [0,3,1,0], length 4. The final live window [4,6) is not the global best. The trace's best field intentionally keeps the earlier witness.

## Count at most 4

For successive ends, feasible starts are [0..0], [0..1], [1..2], [1..3], [1..4] and [4..5]. Their counts are 1, 2, 2, 3, 4, 2, totaling 14. The two equal zeros represent different original positions. The count includes every feasible interval, not only maximal ones or distinct value sequences.

## Shortest at least 4

At end 2 the initial sum 5 records [0,3), length 3. Removing index 0's 2 leaves 3 and stops. At end 3, sum 4 records [1,4), another length 3, so earlier start 0 wins that tie. Removing the zero at 1 leaves 4 and records [2,4), length 2. Removing 3 leaves 1 and stops. End 4 adds zero, still 1. End 5 adds 4, making 5: record [3,6), length 3; remove 1 to sum 4, record [4,6), length 2; remove zero, record [5,6), length 1; remove 4 to zero and stop. The minimum is `Optional[Range[start=5, end=6, sum=4]]`.

The shortest loop deliberately records several candidates at one end. Its settled final window is empty and below target. That does not mean it failed. The reason it can discard each start is that every future end for that same start would be longer than the candidate already recorded.

## Read the actual stdout

The demo prints longest<=4 as [1,5), shortest>=4 as [5,6), and count<=4 as 14. Six Step rows report removals 0, 0, 1, 0, 0, 3 and left boundaries 0, 0, 1, 1, 1, 4. Run the documented Java command to see full record field names. Tests compare actual sums and global-prefix optima for every settled row, not only these printed values.

Before looking at code, explain why index 1's zero is retained at end 4 but removed at end 5. It is the same value with a different current feasibility state. No rule says zeros should always be dropped or always be kept.

## Visual explanation

![Diagram: Two objectives on one six-cost input](../diagrams/variable-cost-window-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Costs: 2, 0, 3, 1, 0, 4; bound 4"] --> B["Upper-budget settled widths: 1, 2, 2, 3, 4, 2"]
 B --> C["Longest interval is [1,5), cost 4"]
 C --> D["Counting objective: sum those widths to get 14"]
 D --> E["Separate lower-target scan records before removal"]
 E --> F["Shortest sufficient interval is [5,6), cost 4"]
```

</details>

[Editable diagram source](../diagrams/variable-cost-window-ledger.mmd).
