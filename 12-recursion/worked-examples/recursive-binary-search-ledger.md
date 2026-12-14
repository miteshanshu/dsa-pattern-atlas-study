# Ledger: the searches of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules in the lesson. The demo output is saved in the review evidence of this row.

## indexOf on 1 3 5 7 9 11 13

| Target | Calls as low high mid | Calls | Result |
| --- | --- | --- | --- |
| 9 | 0 6 3, then 4 6 5, then 4 4 4 | 3 | 4 |
| 4 | 0 6 3, then 0 2 1, then 2 2 2, then 2 1 none | 4 | -1 |

For the target 9, the middle values are 7, 11 and 9. For the target 4 they are 7, 3 and 5, and then the range 2 to 1 is empty.

## The most calls for a range

| Values in the range | floor(log2 n) + 2 | Most calls |
| --- | --- | --- |
| 0 | the empty range only | 1 |
| 1 | 0 + 2 | 2 |
| 7 | 2 + 2 | 4 |
| 1000 | 9 + 2 | 11 |
| 1000000000 | 29 + 2 | 31 |

## firstTrue on 0 to 100 with the test x * x >= 50

The numbers asked about are 50, 24, 11, 5, 8, 6 and 7. The answers are true, true, true, false, true, false and false. The last range is 8 to 7, which is empty, so the result is 8. The result is the first number whose square is at least 50, and 7 squared is 49, so 7 is not one.

## Problem 441 Arranging Coins

The class searches the number of rows from 1 to 65535. The first calls for `n = 5` have the ranges 1 to 65535, 1 to 32767, 1 to 16383, and so on down to 1 to 3. Then 2 to 3 and 2 to 2 end the search, so there are 17 calls and the answer is 2. For `n = 8` the last two ranges are 2 to 3 and 3 to 3, there are also 17 calls, and the answer is 3. For `n = 2147483647` the ranges are 1 to 65535, 32768 to 65535, 49152 to 65535, and so on to 65535 to 65535, 17 calls again, and the answer is 65535. The count does not depend on `n` because the range of rows is fixed.

## Problem 540 Single Element in a Sorted Array

For `1 1 2 3 3 4 4 8 8` the ranges are 0 to 8, 0 to 4, 0 to 2 and 2 to 2, so 4 calls. The middle of the first range is 4, which holds 3, and the next item is 4, which is different, so the single element is at 4 or before. The middle of 0 to 4 is 2, which holds 2 and the next item is 3, so the range ends at 2. The middle of 0 to 2 is 1, which is odd and so becomes 0. The items at 0 and 1 are both 1, so the range moves to 2 to 2, and that call returns the item at 2, which is 2.

For `3 3 7 7 10 11 11` the ranges are 0 to 6, 4 to 6 and 4 to 4, so 3 calls. The first middle is 3, which becomes 2. The items at 2 and 3 are both 7, so the range moves to 4 to 6. Its middle is 5, which becomes 4. The items at 4 and 5 are 10 and 11, so the range ends at 4, and the answer is 10.

## Problem 793 Preimage Size of Factorial Zeroes Function

The class searches `x` from 0 to `5 * (k + 1)` for the first `x` whose factorial has at least `k` zeros.

- `k = 0`: the ranges are 0 to 5 (middle 2), 0 to 1 (middle 0) and 0 to -1, which is empty. That is 3 calls. The first `x` is 0, it has 0 zeros, and the answer is 5.
- `k = 3`: the ranges are 0 to 20 (middle 10), 11 to 20 (middle 15), 11 to 14 (middle 12), 13 to 14 (middle 13), 14 to 14 (middle 14) and 15 to 14, which is empty. That is 6 calls. The first `x` is 15, it has 3 zeros, and the answer is 5.
- `k = 5`: the ranges are 0 to 30 (middle 15), 16 to 30 (middle 23), 24 to 30 (middle 27), 24 to 26 (middle 25), 24 to 24 (middle 24) and 25 to 24, which is empty. That is 6 calls. The first `x` is 25, it has 6 zeros, and the answer is 0.

For `k = 3`, the zeros at 10, 12, 13 and 14 are 2, and at 15 they are 3, which is why 15 is the first one. The numbers 15 to 19 have 3 zeros, so the answer is 5. For `k = 5`, the zeros at 24 are 4 and at 25 they are 6, because 25 has two factors of 5, so no number has exactly 5 zeros and the answer is 0. For `k = 1000000000` the search makes 33 calls, finds 4000000015, whose factorial has exactly 1000000000 zeros, and the answer is 5.

![Diagram: the ledger](../diagrams/recursive-binary-search-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["indexOf 9: 3 calls"] --> B
 B["indexOf 4: 4 calls"] --> C
 C["441: 17 calls always"] --> D
 D["540: 4 and 3 calls"] --> E
 E["793: 3, 6 and 6 calls"]
```

</details>

