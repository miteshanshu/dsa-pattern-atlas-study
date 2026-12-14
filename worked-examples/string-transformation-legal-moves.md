# Replay legal moves, not only the final string

[Main guide](../05-strings/notes/22-string-transformation.md) | [Repository root](../README.md)

The start is RXXLRXRXL and the target is XRLXXRRLX. Both have token order RLRRL. Their matched positions satisfy every direction check. The [plan builder](../05-strings/src/main/java/atlas/strings/StringTransformation.java) first settles L left to right, then R right to left. Indices below are zero-based left indices of the swapped adjacent pair.

|Step|Swap index|Pair before|String after|
|---|---|---|---|
|Start|None|None|RXXLRXRXL|
|Settle first L|2|XL|RXLXRXRXL|
|Settle second L|7|XL|RXLXRXRLX|
|Settle middle R|4|RX|RXLXXRRLX|
|Settle first R|0|RX|XRLXXRRLX|

The R already at index six does not move. Total token displacement is one plus one plus one plus zero plus one, so four swaps are required and four are returned. The official statement may demonstrate another legal sequence. A local test checks legality and final state, not exact agreement with one particular witness.

At every swap, all other positions keep their values. Tests replay the recorded index against the current array and reject any pair other than XL or RX. A final-string-only check could hide an illegal swap that happens to be cancelled later. The plan's swap list is an immutable copy so a caller cannot alter this evidence after return.

![Diagram: transformation move witness](../05-strings/diagrams/transformation-move-witness.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["RXXLRXRXL"] -->|"XL at 2"| B["RXLXRXRXL"]
 B -->|"XL at 7"| C["RXLXRXRLX"]
 C -->|"RX at 4"| D["RXLXXRRLX"]
 D -->|"RX at 0"| E["XRLXXRRLX"]
```

</details>

## A greedy rule that does not transfer

For deletion-only equality, a rule that always deletes the right mismatched final unit fails on ab and a. Deleting a from the right input leaves empty, so both left units must also be deleted, costing three. Deleting b from the left instead retains a and costs one. Always deleting from the left fails on the reversed input pair a and ab. A mismatch supplies two legal decisions; neither fixed-side preference is safe. Prefix DP compares their future costs.

For sea and eat, the retained subsequence ea has length two. Delete s from the first and t from the second. Cost is 3+3-2*2=2. The [DP guide](../patterns/deletion-only-transformation.md) follows the whole prefix table. Returning a retained value is different from returning original deletion indices; this library promises the former only.

## Questions to check

Would RL to LR pass a frequency check? Why is that not enough? Why does the witness scan L from the left but R from the right? Does returning all intermediate strings change output memory compared with returning just K swap indices? What makes an LR plan impossible rather than merely expensive?
