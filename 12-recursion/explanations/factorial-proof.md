# Why the chain is correct and how long it is

[Recursion](../README.md) | [Repository root](../../README.md)

## Correctness by induction

The claim is that `factorial(n)` returns `n!` for every `n` from 0 up, where `n!` is the product of the integers from 1 to `n` and `0! = 1`. For `n = 0` the base case returns 1, which is the empty product. Suppose the claim holds for `n - 1`. Then `factorial(n)` returns `n * factorial(n - 1) = n * (n - 1)! = n!`. So the claim holds for every `n`.

## The length of the chain

`factorial(n)` makes one call to `factorial(n - 1)`, which makes one call to `factorial(n - 2)`, and so on, down to `factorial(0)`. That is `n + 1` calls in all, and all `n + 1` are waiting when the base case is reached. The time is `n` multiplications, and the stack depth is `n + 1`. A chain has no repeated work, because each input is called once.

## The modulus

For a modulus `m`, `(a * b) mod m = ((a mod m) * (b mod m)) mod m`. So reducing after each product gives the same answer as reducing the full product at the end, and every value stays below `m`. For `m` up to `2^31 - 1` and `n` up to 5000, the product `n * (value below m)` is at most about `10^13`, which fits in a `long`. For `m = 1` every residue is 0, so the base case returns `1 mod 1 = 0`.

## Problem 1175, primes on prime places

Let `p` be the number of primes from 1 to `n`. The permutation must put each prime number on a prime index, and the number of prime indices is also `p`. So the primes are arranged among the prime indices in any order, which is `p!` ways, and the other `n - p` numbers, including 1, go to the other indices in any order, which is `(n - p)!` ways. The two choices are independent, so the count is `p! * (n - p)!`, taken modulo `10^9 + 7`.

## Problem 1359, pickup and delivery

Let `f(n)` be the number of valid sequences for `n` orders, with `f(1) = 1`. Take a valid sequence of `n - 1` orders. To add order `n`, choose two of the `2n` places in the new sequence for its pickup and its delivery. The earlier of the two places holds the pickup, and the later holds the delivery, so the delivery is after the pickup. The other `2n - 2` places hold the old sequence in its old order, so every earlier order keeps its pickup before its delivery. There are `2n * (2n - 1) / 2 = n * (2n - 1)` choices of two places. Every valid sequence of `n` orders arises from exactly one smaller sequence, by removing order `n`, so `f(n) = n * (2n - 1) * f(n - 1)`.

## Problem 172, the zeros of a factorial

A trailing zero is a factor of 10, which is a factor of 2 and a factor of 5. In `n!` the factors of 2 are more than the factors of 5, so the zeros are the factors of 5. Among `1..n` there are `n / 5` multiples of 5, each with at least one factor of 5. Divide each multiple of 5 by 5 and you get the numbers `1..n / 5`, and the extra factors of 5 in them are the factors of 5 in `(n / 5)!`. So `z(n) = n / 5 + z(n / 5)` for `n >= 5`, and `z(n) = 0` below 5. The integer division makes `n / 5 / 5 = n / 25`, so the numbers match the sum `n / 5 + n / 25 + n / 125 + ...`. The size shrinks by a factor of 5, so the chain stops after about `log5 n` calls.

![Diagram: the invariant](../diagrams/factorial-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case returns the empty product"] --> B
 B["Assume factorial(n-1) is right"] --> C
 C["n times it is n factorial"] --> D
 D["So every n is right"] --> E
 E["Chain has n plus one calls"]
```

</details>

