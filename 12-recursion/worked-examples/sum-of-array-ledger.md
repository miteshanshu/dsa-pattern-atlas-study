# Ledger: two sums and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand. The demo prints the same lines against the oracles, with no random input, because it uses fixed examples.

## The array 1, 2, 3

| Call | index | Action | Returns |
| --- | --- | --- | --- |
| 1 | 0 | ask for index 1 | 1 + 5 = 6 |
| 2 | 1 | ask for index 2 | 2 + 3 = 5 |
| 3 | 2 | ask for index 3 | 3 + 0 = 3 |
| 4 | 3 | the end, stop | 0 |

There are 4 calls, which is `3 + 1`, and all 4 wait at once at the deepest point. The returns come in the order 3, 5, 6, and the trace lists `return 2 3`, `return 1 5`, `return 0 6`.

## The array 1, 2, 3, 4 by halves

The range from 0 to 3 splits into 0 to 1 and 2 to 3. Each of those splits into two single items. There are 4 single items and 3 splits, so 7 calls, which is `2 * 4 - 1`. The sums are 1 + 2 = 3 and 3 + 4 = 7, and 3 + 7 = 10. The deepest chain is the whole range, a pair, and a single item, which is 3 calls.

## Problem 1945, the text zbax and k = 2

The letters give 26, 2, 1 and 24. The digits are 2 and 6, then 2, then 1, then 2 and 4, so the first transform is 2 + 6 + 2 + 1 + 2 + 4 = 17. The second transform is 1 + 7 = 8. The answer is 8, which is the official example 3. The class adds the digits of the positions straight away, and one call for each further transform sums the digits of the number again.

## Problem 2221, the array 1, 2, 3, 4, 5

The first call builds 3, 5, 7, 9, because 1 + 2 = 3, 2 + 3 = 5, 3 + 4 = 7 and 4 + 5 = 9. The second builds 8, 2, 6, because 3 + 5 = 8, 5 + 7 = 12 gives 2, and 7 + 9 = 16 gives 6. The third builds 0, 8, because 8 + 2 = 10 gives 0 and 2 + 6 = 8. The fourth builds 8, because 0 + 8 = 8. One item is left, so the answer is 8, the official example 1.

## Problem 1639, the words abba and baab with the target bab

Each column has one a and one b. The target needs b, then a, then b, from three different columns in increasing order. Any three of the four columns work, in one way each, because each column has exactly one of each letter. There are 4 ways to choose three columns, so the answer is 4, the official example 2.

![Diagram: the ledger](../diagrams/sum-of-array-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sum of 1, 2, 3: ask down to the end"] --> B
 B["The end returns 0"] --> C
 C["Index 2 returns 3"] --> D
 D["Index 1 returns 5"] --> E
 E["Index 0 returns 6"]
```

</details>

## The same steps in the code

`RecursiveReduction.returnTrace` records exactly these returns, and the tests compare the trace with the totals worked here for lengths 0 to 300. The demo prints the trace for `[1, 2, 3]`, the call counts for 5 items and the answers of the official examples of 1945, 2221 and 1639.
