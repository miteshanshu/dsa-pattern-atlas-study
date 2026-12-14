# Why a base case and a smaller call are enough

[Recursion](../README.md) | [Repository root](../../README.md)

## Correctness by induction

Take `sumTo(n)`. The claim is that `sumTo(n)` returns `1 + 2 + ... + n` for every `n` from 0 up. For `n = 0` the base case returns 0, and the empty sum is 0, so the claim holds. Now suppose the claim holds for `n - 1`. The call `sumTo(n)` returns `n + sumTo(n - 1)`, and by the supposition `sumTo(n - 1)` is `1 + ... + (n - 1)`, so the result is `1 + ... + n`. The claim holds for `n`. Starting from 0 and stepping up one at a time covers every `n`, so the method is correct for all of them.

Every recursive method is argued the same way. Show that the base case is right. Then show that if the call is right for every smaller input it was handed, the combining step makes it right for the current input. This is why you may trust the recursive call without tracing it down: you assume it gives the correct answer for the smaller input, and you check only your own step.

## Why it stops

Give each input a size, here `n` itself. Every recursive call is made with a strictly smaller size, and the size cannot drop below 0 for a non-negative integer. A strictly decreasing sequence of non-negative integers is finite, so it ends. It can only end at the base case, because the recursive case always makes another call. So the calls stop, and the number of calls is at most the starting size plus one. For `sumTo(n)` that is exactly `n + 1`.

A method that does not satisfy this can run forever. If the size can stay the same, or the base case does not cover the smallest size, the argument fails.

## The digit sum of problem 1837

Let `f(n)` be the sum of the base-`k` digits of `n`. For `n = 0` there are no digits, so `f(0) = 0`. For `n > 0`, write `n = k * q + r` with `0 <= r < k`. The last digit in base `k` is `r`, and the digits before it are exactly the digits of `q`. So `f(n) = r + f(q)`, which is `n % k + f(n / k)`. The size `n / k` is smaller than `n` because `k >= 2`, so the calls stop. The depth is the number of digits of `n` in base `k`.

## The rows of problem 38

Let `s(1) = "1"`, and let `s(n)` be the run-length encoding of `s(n - 1)`. This is the definition in the problem, so the recursive method is a direct copy of it, and the proof is that the code and the definition say the same thing. The encoder groups maximal runs of equal characters and writes the length and the character of each run. The size is `n`, it drops by one per call, and the base case is `n == 1`.

## The bits of problem 1545

`S(1) = "0"` and `S(n) = S(n - 1) + "1" + reverse(invert(S(n - 1)))`. The length of `S(n)` is `2^n - 1`, because `len(n) = 2 * len(n - 1) + 1` and `len(1) = 1`. The middle position is `2^(n - 1)`. Three cases cover every `k`:

- `k` is the middle position. The bit is `1`.
- `k` is before the middle. The bit is the k-th bit of `S(n - 1)`.
- `k` is after the middle. The right part is the reversed, inverted copy of `S(n - 1)`. Position `k` on the right corresponds to position `len(n) - k + 1` of `S(n - 1)`, read from the other end, and the bit is flipped. So the bit is the opposite of the `(len(n) - k + 1)`-th bit of `S(n - 1)`.

Each case makes one call with `n - 1`, so the depth is at most `n`, and the base case `n == 1` returns `0`.

![Diagram: the invariant](../diagrams/basic-recursion-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case is correct"] --> B
 B["Assume the smaller call is correct"] --> C
 C["Combine one step to answer this call"] --> D
 D["So this call is correct"] --> E
 E["Sizes shrink, so the calls stop"]
```

</details>

