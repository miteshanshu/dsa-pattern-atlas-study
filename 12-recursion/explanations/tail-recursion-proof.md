# Why accumulator passing is correct

[Recursion](../README.md) | [Repository root](../../README.md)

This page proves that a function with an accumulator returns the accumulator combined with what is left, that this is the same as the plain recursion for the sum, and that the calls and the depth are as claimed.

![Diagram: the invariant](../diagrams/tail-recursion-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Claim: go(n, acc) = acc + sum to n"] --> B
 B["Base: n is 0, return acc"] --> C
 C["Step: go(n-1, acc+n)"] --> D
 D["Induction on n"] --> E
 E["Start with acc = 0"]
```

</details>

## What a call promises

Let `go(n, acc)` be the call with a number `n` and an accumulator `acc`. The promise is that it returns `acc + (1 + 2 + ... + n)`. For `n = 0` the sum is empty and the promise is that it returns `acc`.

## The proof by induction on n

If `n = 0`, the call returns `acc`, and the promise holds.

Take `n > 0` and assume the promise for `n - 1` and every accumulator. The call returns `go(n - 1, acc + n)`. By the assumption that is `(acc + n) + (1 + ... + (n - 1))`, which is `acc + (1 + ... + n)`. So the promise holds for `n`.

The first call is `go(n, 0)`, so the answer is `0 + (1 + ... + n)`, the sum. The same two steps prove the factorial, where the base returns the product so far and the step passes `acc * n`, and the reversal of digits, where the step passes `acc * 10 + n % 10`. For the reversal the promise is that the call returns the number made by the digits of `acc` followed by the digits of `n` in reverse order.

## The plain form is the same function

The plain sum returns `n + sum(n - 1)`. By induction it returns `1 + ... + n` as well, since `sum(0) = 0` and the step adds `n` to the sum of the rest. The two forms return the same value because addition can be regrouped: `n + (rest)` and `(acc + n) + rest` differ only in where the brackets are. The tests check the two forms, the loop and the formula `n(n + 1) / 2` for 800 random values of `n` up to 300.

## The calls and the depth

The call for `n` makes one call for `n - 1` and none when `n` is 0, so there are `n + 1` calls. Each call waits for the one below it, so the calls waiting at one time are also `n + 1`. A tail call does not make the depth smaller in Java. The random test of the trace counts both forms and finds `n + 1` for both.

## The loop

Write the call `go(n - 1, acc + n)` as the assignments `acc = acc + n` and `n = n - 1` and a jump to the start of the function. The claim `acc + (1 + ... + n)` is the same before and after the assignments, because the assignments are the call. So the claim holds when the loop stops at `n = 0`, and the loop returns the same value. This is why a tail recursive function can be turned into a loop without a stack.

## What the proof does not prove

It does not prove the three practice solutions. They have their own arguments on their pages. It does not say that a function with an accumulator is faster than the plain one. And it does not apply when the combining step cannot be regrouped, which needs its own argument.
