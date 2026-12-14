[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the predecessor taken twice, and the nearest price not above

Both problems are free on the judge. The first asks for the third largest distinct value, which is the predecessor taken twice from the top, and the second asks for the nearest later value not above each price, which is the same relation along a sequence.

## 414. Third Maximum Number

The third distinct maximum is the largest value, then the largest below it, then the largest below that, so it is the predecessor taken twice.

- Difficulty: Easy.
- What it teaches: a predecessor chain answers a question about the kth value from the top without sorting anything.
- What to watch: fewer than three distinct values means the answer is the largest, not the third, and a repeated value is not a new step of the chain.

## 1475. Final Prices With a Special Discount in a Shop

For each price the discount is the nearest later price that is not above it, which is the predecessor relation read along a sequence rather than a tree.

- Difficulty: Easy.
- What it teaches: the nearest value not above a target can be found by keeping the positions whose answer is still unknown and resolving them as the sequence arrives.
- What to watch: a price equal to an earlier one is its discount, and a price with no later value at or below it keeps its own value.

## The order to try them

1. Read [the note](../notes/11-inorder-predecessor.md) and write the two cases of the predecessor from memory.
2. Do 414 first, because it is the predecessor applied twice with no other machinery.
3. Do 1475 second, because it asks the same relation of a sequence.
4. Compare both against the [ledger](../worked-examples/pd-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/pd-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the largest value] --> B[Take the largest below it twice]
  B --> C[That is the third maximum]
  C --> D[For each price, find the nearest later value not above it]
```

</details>

## Where to read next

[414](../solutions/third-maximum-number-414.md) and [1475](../solutions/final-prices-with-a-special-discount-in-a-shop-1475.md) each have three hints before their solution.
