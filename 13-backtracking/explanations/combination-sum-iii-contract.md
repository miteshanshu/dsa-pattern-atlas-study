# What the lesson code promises

[Backtracking](../README.md) | [Repository root](../../README.md)

## The contract

The class `CombinationSumIII` offers three answers and one trace for the row. Every method checks its two inputs before it does any work, and every method leaves the caller's state alone.

![Diagram: The contract](../diagrams/combination-sum-iii-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["k between 1 and 9"] --> B
 B["n between 1 and 45"] --> C
 C["Answers are new lists"] --> D
 D["Strictly increasing"] --> E
 E["Size k and sum n"] --> F
 F["Caller state unchanged"]
```

</details>

## The methods

- `bySubsets(int k, int n)` visits all 512 subsets of the nine numbers and returns the ones of size k and sum n, with the number of visits and a depth of 9. It is the plain way, kept for the comparison and for the tests.
- `pruned(int k, int n)` returns the same answers by the bounded search, with the number of calls it made and the deepest call it reached.
- `countPruned(int k, int n)` returns how many answers there are, without building any of them.
- `trace(int k, int n)` returns the decisions of the bounded search as lines of text, one line per branch.

Each of the first three returns a `Result` record that holds the answers, the calls and the depth, so a test can check the shape of the search and not only its answers.

## The inputs

`k` must be between 1 and 9, because there are nine numbers, and `n` must be between 1 and 45, because the sum of the nine numbers is 45. Anything else throws `IllegalArgumentException` before a search starts. The two limits are public constants, `MAX_K` and `MAX_N`, so the tests and the pages use the same numbers as the code.

## The outputs

Every answer is a new list of integers, strictly increasing, of size k, with a sum of n and every number between 1 and 9. Two answers are never equal, because a set of numbers has one increasing order and the search builds it once. The lists inside the result are copies, so a caller can change them without touching the search.

The trace is text and nothing else. It exists to be read next to the ledger page, and the tests check three of its lines rather than its whole shape, because a trace is a description and not a contract.

## What is not promised

The class does not promise an order between answers beyond the increasing order inside each one, and it does not promise a particular number of calls, because the bounds and the loop decide that. The count is promised to equal the number of answers, and the test holds it to that on every pair of inputs the limits allow.

The class is a lesson and not a judge submission. The judge adapter for each practice problem is a separate file with the signature the problem asks for, and the row claims no online verdict.
