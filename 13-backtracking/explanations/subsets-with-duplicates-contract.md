# The contract of the duplicate subset lesson

[Backtracking](../README.md) | [Repository root](../../README.md)

## What each method promises

- `withoutSkipping(int[])` returns one subset per set of indices, so 2 to the n subsets, with repeats.
- `withSkipping(int[])` returns every distinct subset once, in the order of the sorted values.
- `distinctCount(int[])` returns the product over distinct values of one more than the count.
- `trace(int[])` returns the decisions of the skipping recursion as lines.

![Diagram: the contract of the duplicate subset lesson](../diagrams/subsets-with-duplicates-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Array of up to 16 items"] --> B
 B["Sorted copy, input unchanged"] --> C
 C["Plain recursion keeps repeats"] --> D
 D["Skipping recursion is distinct"] --> E
 E["Closed count for the check"] --> F
 F["Missing array is refused"]
```

</details>

## The result record

`Result` holds the subsets, the calls and the depth. The subsets are new lists. The calls count every call, and the depth is the most positions on one path.

## Inputs that are refused

- A missing array throws `IllegalArgumentException`.
- An array longer than `LIMIT`, which is 16, throws `IllegalArgumentException`.

The methods sort a copy, so the array of the caller is never changed. That matters when a caller runs both recursions on the same array.

## What the caller may rely on

- The skipping recursion returns the same number of subsets as `distinctCount`.
- The plain recursion returns 2 to the n subsets.
- Every subset of the skipping recursion is sorted, because the values were sorted.
- The depth is at most n, and it is 0 for the empty array.
- No method changes the array it is given.

## The empty array

The empty array is allowed: one distinct subset, the empty list, one call, a depth of 0, and a count of 1.
