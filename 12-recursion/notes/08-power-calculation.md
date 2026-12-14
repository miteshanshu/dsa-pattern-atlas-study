# Power Calculation

[Recursion](../README.md) | [Repository root](../../README.md)

## A power is a product of smaller powers

The power `x` to the `n` is `x` multiplied by itself `n` times. A recursion can say it in a short way: `x` to the `n` is `x` times `x` to the `n - 1`, and `x` to the `0` is 1. For `3` to the `5` the first call needs `3` to the `4`, which needs `3` to the `3`, and so on down to the exponent 0. The call for the exponent 0 returns 1. Then the products come back: 3, 9, 27, 81 and 243. This form makes `n + 1` calls and has all of them waiting at once.

A better form cuts the exponent in two. Since `x` to the `n` is `x` to the `n / 2` times `x` to the `n - n / 2`, one call can ask for each half. Two separate calls for the two halves repeat work, because both halves are the same power or differ by one factor. For the exponent 4 the two calls are for the exponent 2 and for the exponent 2 again, and each of those makes two calls for the exponent 1. That is 7 calls, which is `2 * 4 - 1`. The number of calls is again about `n`, so cutting in two did not help yet.

The help comes from asking for the half once and using it twice. The call for the exponent `n` asks for the exponent `n / 2` one time, squares the answer, and multiplies by one more `x` when `n` is odd. Each call halves the exponent, so only about `log n` calls are made. For `3` to the `5` the calls are for the exponents 5, 2, 1 and 0, which is 4 calls.

## Squaring the base

The same saving has a second form. When the exponent is even, replace the base by its square and halve the exponent, because `x` to the `2k` is `x * x` to the `k`. When the exponent is odd, take one factor of the base out and the exponent becomes even. This is binary exponentiation by recursion. The exponent loses one bit at least every two calls, so the number of calls is the number of binary digits of the exponent plus the number of ones, and 1 for the exponent 0.

## What the task asks

The PDF row is Power Calculation, and it names two techniques: Divide and Conquer and Binary Exponentiation. This row adds two new tested templates, in the guides [Divide and Conquer Power](../../patterns/divide-and-conquer-power.md) and [Recursive Binary Exponentiation](../../patterns/recursive-binary-exponentiation.md). Three questions guide the lesson.

1. How many calls does each form make for the exponent `n`?
2. Why does one call used twice beat two calls for the two halves?
3. What stops a product from overflowing a `long`?

![Diagram: Power calculation](../diagrams/08-power-calculation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start: the power of x to the n"] --> B
 B["The exponent 0 returns 1"] --> C
 C["Ask for the power at n / 2 once"] --> D
 D["Square the answer"] --> E
 E["Multiply by x when n is odd"]
```

</details>

## Staying inside a long

The tests use a modulus, because a power grows very fast. The class accepts a base from 0 to `2^31 - 1` and a modulus from 1 to `2^31 - 1`. The base is reduced first, so every value in a product is below the modulus and below `2^31`. A product of two such values is below `2^62`, which fits in a `long`, and it is reduced right after. A modulus of 1 gives 0 for every power, including the exponent 0, so the base case returns `1 % mod` and not 1.

## Cost

The linear form makes `n + 1` calls with the same stack depth. The two-call form makes `2n - 1` calls, though the stack is only about `log n` deep. The reuse form and the squaring form make about `log n` calls, so the largest exponent `2^31 - 1` needs 32 calls for reuse and 62 for squaring. The linear and two-call forms accept an exponent up to 2000, and the other two accept any exponent.

## Mistakes worth naming

- Returning 1 for the exponent 0 when the modulus is 1. The answer is 0.
- Asking for the half twice and calling it divide and conquer. The two calls make `2n - 1` calls.
- Forgetting the extra factor for an odd exponent when squaring the half.
- Multiplying before reducing the base, so a product can pass `2^63`.
- Mixing the two forms, for example squaring the half and also squaring the base, which gives the wrong power.

## Recognizing it in a problem

Look for an exponent that is large, such as `10^9`, a count such as 2 to the `n` modulo a prime, or a product of the same factor again and again. A power of two also appears when each item has two choices and the choices are independent. The method adds little when the exponent is small, and a table of powers built from the one before is cheaper when every index needs its own power.

## Habits that keep it correct

- Write the base case for the exponent 0 first, with the modulus in mind.
- Reduce the base by the modulus once at the start.
- Reduce after every product.
- Name the form: reuse the half, or square the base.
- Check the number of calls against the trace.

## Questions to answer before moving on

- How many calls does each form make for the exponent 5?
- Why does the two-call form make 7 calls for the exponent 4?
- Why does the squaring form need one multiplication fewer than its calls?
- Which values fit in a `long` when the modulus is `2^31 - 1`?
- Why is the answer 0 for any power when the modulus is 1?

## Where to go next

Read [why the halving is correct](../explanations/power-calculation-proof.md), the [contract of the classes](../explanations/power-calculation-contract.md), and the [comparison with a loop](../comparisons/power-calculation-versus-loop.md). Then follow the [worked ledger](../worked-examples/power-calculation-ledger.md) and solve the [practice set](../problem-sets/power-calculation-practice.md): 326, 2550 and 891. The guides [Divide and Conquer Power](../../patterns/divide-and-conquer-power.md) and [Recursive Binary Exponentiation](../../patterns/recursive-binary-exponentiation.md) hold the tested templates.
