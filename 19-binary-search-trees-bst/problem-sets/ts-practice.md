[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the pair question on a sorted array and on a plain one

Both problems are free on the judge. The first is the two-pointer reading on an array that is already sorted, which is exactly the order a search tree's walk produces. The second is the set reading on an array with no order at all.

## 167. Two Sum II - Input Array Is Sorted

- Difficulty: Medium.
- What it teaches: on a sorted array one comparison removes one value for good, so the pair costs the length of the array in moves and nothing more.
- What to watch: the positions are counted from one, and the two ends are where the search starts.

## 1. Two Sum

- Difficulty: Easy.
- What it teaches: without an order each value asks whether its complement has already been read, which a map answers in one lookup.
- What to watch: the answer is a pair of indices, the first index of a repeated value is the one that pairs, and a value cannot pair with itself.

## The order to try them

1. Read [the note](../notes/13-two-sum-in-bst.md) and write the two-pointer step from memory.
2. Do 167 first, because it is the row's own reading on the order the walk produces.
3. Do 1 second, because it is the same question with the order taken away.
4. Compare both against the [ledger](../worked-examples/ts-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/ts-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[167: the array is sorted] --> B[Two pointers from the ends]
  B --> C[1: the array is not sorted]
  C --> D[A map of the values seen]
  D --> E[Both count from a different place]
```

</details>

## Where to read next

167 and 1 each have three hints before their solution.
