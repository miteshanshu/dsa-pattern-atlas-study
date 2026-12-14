# Why the two orders are mirror images

[Recursion](../README.md) | [Repository root](../../README.md)

## Correctness by induction

The claim is that `countDown(n)` returns `n, n - 1, ..., 1` and that `countUp(n)` returns `1, 2, ..., n`. For `n = 0` both return nothing, which is right. Take `n` of 1 or more and assume both are right for `n - 1`. The pre-order version puts `n` first and then the list for `n - 1`, which is `n, n - 1, ..., 1`. The post-order version puts the list for `n - 1` first and then `n`, which is `1, ..., n - 1, n`. So both are right for `n`, and every call has a smaller input, so the calls stop.

## Why post-order reverses

Let the calls start in the order `c(n), c(n - 1), ..., c(1)`. Each call finishes only after the call it made has finished, so they finish in the opposite order, `c(1), c(2), ..., c(n)`. A pre-order step happens at the start of a call, so it follows the start order. A post-order step happens at the finish, so it follows the finish order. For a single chain the finish order is exactly the reverse of the start order. The tests check, for every `n` they try, that the post-order list is the reverse of the pre-order list.

## The size of the trace

`bothOrders(n)` adds `pre k` for each `k` from `n` down to 1 and `post k` for each `k` from 1 up to `n`. That is `2n` events. The event `pre n - k + 1` is at position `k` and `post k` is at position `n + k`, so the second half is the first half read backwards. The tests check every position for every `n` from 0 to 200.

## Calls waiting

A `pre` event adds one waiting call, and a `post` event removes one. The waiting count rises to `n` after the last `pre`, and falls back to `0` after the last `post`. So the most calls waiting at once is `n`, which is the stack depth, and `maxWaiting` finds it in the trace.

## Digits

Let `n` have `d` digits. The method `leftToRight` calls on `n / 10` before printing `n % 10`. By induction on `d`, the call on `n / 10` prints the first `d - 1` digits from left to right, and then the last digit is printed, so all `d` digits come out from left to right. The method `rightToLeft` prints `n % 10` and then calls on `n / 10`, so the digits come out from right to left. A single digit is the base case, because `n >= 10` is false. The method makes `d` calls, and `n = 0` prints one `0`.

## The three practice problems

Problem 168 builds a title from the title of the leading part and then one letter, so the call on `(n - 1) / 26` runs before the letter is written. Problem 24 links the first pair after the call on the rest of the list returned, so the link is post-order. Problem 273 writes the words of the leading group before the call on the remainder, so the output comes out from the largest group to the smallest. The practice page and the solution pages work through each.

![Diagram: the invariant](../diagrams/print-order-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n = 0 returns nothing"] --> B
 B["Assume the list for n-1 is right"] --> C
 C["Pre-order puts n before that list"] --> D
 D["Post-order puts n after that list"] --> E
 E["Both are right for n"]
```

</details>

