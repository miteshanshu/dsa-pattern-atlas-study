# The contract of the subsequence lesson

[Backtracking](../README.md) | [Repository root](../../README.md)

## What each method promises

- `all(String)` returns one string per set of positions, including the empty string, with the calls and the depth of the tree.
- `distinct(String)` returns the different non-empty strings, in the order they first appear.
- `distinctCount(String)` returns the number of different non-empty strings, modulo 1000000007, for any length.
- `callsFormula(int)` returns 2 to the power n plus 1 minus 1.
- `trace(String)` returns the decisions as lines.

![Diagram: the contract of the subsequence lesson](../diagrams/generate-subsequences-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Text of up to 16 characters"] --> B
 B["all keeps every answer"] --> C
 C["distinct drops the repeats"] --> D
 D["distinctCount needs no answer"] --> E
 E["callsFormula gives the calls"] --> F
 F["Missing text is refused"]
```

</details>

## The result record

`Result` holds the strings, the calls and the depth. The strings are new strings. The calls count every call of the tree, and the depth is the number of decisions on the longest path.

## Inputs that are refused

- A missing text throws `IllegalArgumentException` in `all`, `distinctCount` and `trace`.
- A text longer than `LIMIT`, which is 16, throws `IllegalArgumentException` in `all` and in `trace`, because both keep the answers.
- A negative length throws `IllegalArgumentException` in `callsFormula`.

`distinctCount` accepts any length, because it builds no answer.

## What the caller may rely on

- The number of strings from `all` is 2 to the n and the number of calls is `callsFormula(n)`.
- The depth is n.
- The empty text gives one answer, the empty string, in one call with a depth of 0.
- Every string from `all` is a subsequence of the text, and every subsequence of the text appears.
- `distinct` and `distinctCount` agree for every text of at most 16 characters.
