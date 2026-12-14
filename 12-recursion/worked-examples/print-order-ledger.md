# Ledger: both orders and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## The events of bothOrders(3)

| Step | Event | Waiting calls |
|------|-------|---------------|
| 1 | pre 3 | 1 |
| 2 | pre 2 | 2 |
| 3 | pre 1 | 3 |
| 4 | post 1 | 2 |
| 5 | post 2 | 1 |
| 6 | post 3 | 0 |

There are `6` events, which is `2 * 3`. The most calls waiting at once is `3`. The first three events are the pre-order output `3, 2, 1`. The last three are the post-order output `1, 2, 3`.

## The digits of 4096

`leftToRight(4096)` calls on `409`, which calls on `40`, which calls on `4`. The call on `4` has `4 >= 10` false, so it adds `4`. Then the call for `40` adds `0`, the call for `409` adds `9`, and the call for `4096` adds `6`. The result is `4, 0, 9, 6`. `rightToLeft(4096)` adds `6` first, then `9`, `0` and `4`, giving `6, 9, 0, 4`. Each makes `4` calls.

## Problem 168, column 28 and column 701

Column `28`: the index is `27`. The call on `27 / 26 = 1` runs first. In it the index is `0`, the call on `0 / 26 = 0` returns an empty string, and the letter `A` is added. Back in the first call the letter for `27 % 26 = 1` is `B`. The result is `AB`, which is official example 2.

Column `701`: the index is `700`. The call on `700 / 26 = 26` runs first. In it the index is `25`, the call on `0` returns an empty string, and the letter for `25` is `Z`. Back in the first call the letter for `700 % 26 = 24` is `Y`. The result is `ZY`, which is official example 3. Column `1` gives `A`, which is example 1.

## Problem 24, a list of three nodes

For `1, 2, 3`: `swapPairs(1)` sets `second` to node `2` and calls on node `3`. That call has a single node, so it returns node `3`. Back in the first call, `1.next` becomes node `3`, then `2.next` becomes node `1`, and node `2` is returned. The list is `2, 1, 3`, as in official example 4. For `1, 2, 3, 4` there are three calls, the last on an empty list, and the result is `2, 1, 4, 3`.

## Problem 273, the number 12345

`words(12345)` finds the unit `Thousand`, because `12345 >= 1000`. It joins `words(12) + " Thousand"` with `words(345)`. `words(12)` is `Twelve`. `words(345)` is `Three Hundred` joined with `words(45)`, which is `Forty` joined with `Five`. The result is `Twelve Thousand Three Hundred Forty Five`, official example 2. The number `123` is `One Hundred` joined with `words(23)`, which is `Twenty Three`, and gives example 1.

![Diagram: the ledger](../diagrams/print-order-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre 3, pre 2, pre 1 go down"] --> B
 B["Base case at 0 returns"] --> C
 C["post 1, post 2, post 3 come back"] --> D
 D["Waiting calls peak at 3"] --> E
 E["Output of both orders: 6 events"]
```

</details>

## The same steps in the code

`PrintOrder.bothOrders` records exactly these events, and the tests compare the trace of `n = 3` with the list above. The demo prints the trace, the depth, the digits and the answers of the official examples of 168, 24 and 273.
