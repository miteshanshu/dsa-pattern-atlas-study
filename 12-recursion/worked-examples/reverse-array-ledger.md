# Ledger: two reversals and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## Five cells

| Call | left | right | Action | Array after |
|------|------|-------|--------|-------------|
| 1 | 0 | 4 | swap 1 and 5 | 5, 2, 3, 4, 1 |
| 2 | 1 | 3 | swap 2 and 4 | 5, 4, 3, 2, 1 |
| 3 | 2 | 2 | stop | 5, 4, 3, 2, 1 |

There are `2` swaps and `3` calls, which is `5 / 2` and `5 / 2 + 1`. The last call has `left == right`.

## Four cells

For `1, 2, 3, 4` the calls are `(0, 3)` which swaps `1` and `4`, `(1, 2)` which swaps `2` and `3`, and `(2, 1)` which stops because `left > right`. There are `2` swaps and `3` calls, and the result is `4, 3, 2, 1`.

## Problem 832, the row 1, 1, 0

The call for `(0, 2)` holds the left value `1`, writes the inverse of the right value `0` into the left cell, which is `1`, and writes the inverse of the held value into the right cell, which is `0`. The row is `1, 1, 0`. The call for `(1, 1)` has one cell, holds `1`, and writes its inverse twice, so the cell is `0`. The row is `1, 0, 0`, which is the first row of official example 1. The row `1, 0, 1` becomes `0, 1, 0` and the row `0, 0, 0` becomes `1, 1, 1`, so the matrix is `[[1,0,0],[0,1,0],[1,1,1]]`.

## Problem 1190, the text (u(love)i)

The first call reads `(` and starts a call. That call reads `u`, then `(` and starts another call. The innermost call reads `love` and meets `)`, so it returns `love`. The call that started it reverses it to `evol` and appends it, which gives `uevol`. It reads `i`, giving `uevoli`, and meets `)`. The outermost call reverses `uevoli` to `iloveu`. That is official example 2. The text `(abcd)` gives `dcba`, and `(ed(et(oc))el)` gives `leetcode`.

## Problem 546, the boxes 1, 1, 1 and the first example

For `1, 1, 1` the call joins the three equal boxes at the start into one run of `3`, and scores `3 * 3 = 9`, as in official example 2. For one box it scores `1`. For the boxes `1, 3, 2, 2, 2, 3, 4, 3, 1` the best order removes the three `2` boxes for `9`, then the lone `4` for `1`, then the three `3` boxes that are now together for `9`, and finally the two `1` boxes for `4`, which is `9 + 1 + 9 + 4 = 23`, official example 1. The table keeps each state: a range and the number of boxes of the first color waiting on its left.

![Diagram: the ledger](../diagrams/reverse-array-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five cells: swap 0 and 4"] --> B
 B["Swap 1 and 3"] --> C
 C["Call with left = right stops"] --> D
 D["Four cells: the pointers pass over"] --> E
 E["Both end in a stopping call"]
```

</details>

## The same steps in the code

`TwoPointerRecursion.swapTrace` records exactly these swaps, and the tests compare the trace for lengths 4 and 5 with the lists above. The demo prints the reversed arrays, the trace, the call counts and the answers of the official examples of 832, 1190 and 546.
