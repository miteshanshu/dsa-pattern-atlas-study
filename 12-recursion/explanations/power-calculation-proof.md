# Why the halving is correct and how many calls it makes

[Recursion](../README.md) | [Repository root](../../README.md)

## Correctness by induction

The claim for the reuse form is that the call for the exponent `e` returns `x` to the `e` modulo `m`. For `e` equal to 0 it returns `1 % m`, which is the right value of the empty product. For a larger `e`, assume the claim for every smaller exponent. The call for `e / 2` returns `x` to the `e / 2`. Squaring it gives `x` to the `2 * (e / 2)`. When `e` is odd, `e` is `2 * (e / 2) + 1`, so one more factor of `x` gives `x` to the `e`. When `e` is even, `e` is `2 * (e / 2)` and no factor is added. Reducing after each product keeps the value equal to the true power modulo `m`, because the remainder of a product depends only on the remainders of its factors. The exponent shrinks in every call, so the calls stop at 0.

## The squaring form

The claim is that the call for a base `b` and an exponent `e` returns `b` to the `e` modulo `m`. For `e` equal to 0 it returns `1 % m`. For an odd `e` the call returns `b` times the call for `e - 1`, and by the claim that call returns `b` to the `e - 1`. For an even `e` the call is for the base `b * b` and the exponent `e / 2`, and `b * b` to the `e / 2` is `b` to the `e`. Every call has a smaller exponent, since `e - 1` and `e / 2` are both below `e` for `e` above 0.

## Counting the calls

The linear form has one call for each exponent from `n` down to 0, so `n + 1` calls. The two-call form is a tree. A call for the exponent 0 or 1 has no children, and any larger exponent splits into two calls whose exponents add up to the exponent. The leaves are the calls for exponents 0 or 1, and the exponents of all leaves add up to `n`. For `n` at least 1 every leaf is a call for 1, so there are `n` leaves and `n - 1` inner calls, which is `2n - 1` calls in all. The exponent 0 makes 1 call.

The reuse form makes one call for each value `n`, `n / 2`, `n / 4` and so on down to 0. The value `n / 2^k` reaches 0 when `2^k` passes `n`, which takes as many halvings as `n` has binary digits. So the calls are the number of binary digits plus the call for 0. The exponent 5 has 3 digits and makes 4 calls. The exponent `2^31 - 1` has 31 digits and makes 32 calls.

The squaring form removes one bit with each even call and turns each odd exponent into an even one with one extra call. So it makes one call for every binary digit and one for every digit that is a one, and one for the exponent 0. The exponent 5 is 101, with 3 digits and 2 ones, so it makes 5 calls. The exponent `2^31 - 1` has 31 ones and makes 62 calls.

## Why the product fits

Both forms reduce the base first. Every value in a product is then a remainder below `m`, and `m` is at most `2^31 - 1`. The product of two such values is below `2^62`, which is below the largest `long`. The product is reduced before it is used again.

![Diagram: the invariant](../diagrams/power-calculation-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Exponent 0 returns 1 mod m"] --> B
 B["Ask once for exponent e / 2"] --> C
 C["Square the half and reduce"] --> D
 D["Odd exponent: multiply by x"] --> E
 E["The result is x to the e mod m"]
```

</details>

## The three practice problems

Problem 326 divides a number by 3 again and again, which counts an exponent down. Problem 2550 needs 2 to the `n` modulo a prime, which is the power form directly. Problem 891 needs 2 to the `i` for every index, and each power comes from a call that solves the half exponent once.
