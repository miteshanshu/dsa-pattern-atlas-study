# The contract of the subset lesson

[Backtracking](../README.md) | [Repository root](../../README.md)

## What each method promises

- `pickNotPick(int[])` returns every subset, in the order of the decision tree, with the calls and the depth.
- `includeExclude(int[])` returns every subset, in the order of the extending walk, with the calls and the depth.
- `countByMask(int)` returns 2 to the power of n, for n from 0 to 30.
- `pickNotPickWithoutCopy(int[])` returns the same number of entries, but all of them are one list. It exists to show the mistake.
- `trace(int[])` returns the decisions of the pick form as lines.

![Diagram: the contract of the subset lesson](../diagrams/generate-all-subsets-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Array of up to 16 items"] --> B
 B["Both recursions return a result"] --> C
 C["Subsets in recursion order"] --> D
 D["Calls and depth counted"] --> E
 E["Missing array is refused"] --> F
 F["Too long is refused"]
```

</details>

## The result record

`Result` holds the subsets, the calls and the depth. The subsets are new lists, so changing one of them does not change the result. The calls count every call the recursion makes, including the leaves. The depth is the largest number of decisions on one path, which is n for n items.

## Inputs that are refused

- A missing array throws `IllegalArgumentException`.
- An array longer than `LIMIT`, which is 16, throws `IllegalArgumentException`.
- A size outside 0 to 30 in `countByMask` throws `IllegalArgumentException`.

The limit of 16 is a choice of the lesson, not a rule of the technique. It keeps the answer small enough to inspect. A count by mask works for far larger sizes because it never builds the subsets.

## The empty array

The empty array is allowed. It has one subset, the empty list, and both forms make one call and reach a depth of 0. A depth of 0 means that no decision was made.

## What the caller may rely on

- The number of subsets is 2 to the n for every accepted array.
- The two forms return the same subsets as lists, in different orders.
- The pick form makes 2^(n+1) - 1 calls and the include form makes 2 to the n.
- The depth is n for both forms.
- No method changes the array it is given.
