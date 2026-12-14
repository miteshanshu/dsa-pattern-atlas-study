# Three ways to reach the combinations

[Backtracking](../README.md) | [Repository root](../../README.md)

## The three shapes

The same answers can be reached by three shapes of code. The pick and skip shape walks the indices and decides one index per call, which is the shape of this row and of the two rows before it. The loop shape walks the candidates from a start index and takes each one in turn, which is the shape used by the Combinations problem of the practice set. The amount table shape forgets the answers and keeps only how many ways each amount can be reached, which is the shape used by the count method.

![Diagram: Three orders](../diagrams/combination-sum-orders.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pick or skip an index"] --> B
 B["Reuse keeps the index"] --> C
 C["Loop over the next value"] --> D
 D["Count by amount table"] --> E
 E["Same answers three ways"] --> F
 F["Pick by what you need"]
```

</details>

## Pick and skip

Every call decides one index, with a take branch and a skip branch, and the reuse rule is the single change of whether the take branch keeps the index. The shape is easy to argue about, because every path is a number of takes per index. It is also the shape that carries over to the subsets and subsequences rows with no change at all, which is why this chapter teaches it first.

## Loop from a start index

Every call loops over the candidates from a start index and takes one of them, then calls itself with a start that is the same index for reuse and the next index for no reuse. The shape visits fewer dead ends, because the sum is checked once per take instead of once per index, and it is shorter to write. It is harder to see why nothing is built twice, because the order of the answers is fixed by the loop rather than by the index decisions.

## Amount table

The amount table keeps one number per amount and walks the candidates once, adding the ways of the smaller amount. It counts in the number of candidates times the target, it cannot report the answers, and it cannot be asked for a bounded number of uses without a second dimension. The lesson keeps it as the honest way to say what the count of the answers is, and as the proof that the recursion and the count agree.

## How to choose

Choose pick and skip when the row asks for the answers and the recursion is the thing being taught. Choose the loop shape when the answers are wanted and the start index is natural, which is the case when the candidates are the numbers 1 to n. Choose the amount table when only the count is wanted, or when the target is large enough that the answers cannot be built. The practice page uses all three, and says which one each problem uses.
