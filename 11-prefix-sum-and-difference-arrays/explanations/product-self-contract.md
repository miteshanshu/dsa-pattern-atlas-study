# Product Except Self Contract

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `ProductExceptSelf` has these entry points. `prefixProducts` returns `n + 1` cells where cell `i` is the product of the first `i` values. `suffixProducts` returns `n + 1` cells where cell `i` is the product from `i` to the end. `exceptSelf` returns for each position the product of all other values, without division. `exceptSelfByDivision` returns the same numbers by dividing, with the zeros counted first. `signOfProduct` returns 1, -1 or 0. `beautySum` answers problem 2012. The class `ProductExceptSelfOracle` recomputes each answer by a plain loop or a `BigInteger`, and it is the reference in the tests.

![Diagram: Product Except Self Contract](../diagrams/product-self-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the array is not null"] --> B
 B["Left pass: store the product before"] --> C
 C["Right pass: multiply the product after"] --> D
 D["Return the answer array"]
```

</details>

[Editable diagram](../diagrams/product-self-contract.mmd).

## Inputs

- A null array throws `NullPointerException` in every method of the class.
- An empty array is accepted. `prefixProducts` and `suffixProducts` return the single cell 1, `exceptSelf` returns an empty array, `signOfProduct` returns 1 as the empty product is positive, and `beautySum` returns 0.
- `beautySum` returns 0 for fewer than three values, because only the positions 1 to `n - 2` count.
- Values may be negative or zero, except that the official problem 2012 has values from 1 to 100000.

## Outputs

- `prefixProducts[0]` and `suffixProducts[n]` are 1.
- `exceptSelf[i]` equals `prefixProducts[i] * suffixProducts[i + 1]`, which a test checks for every position of random arrays.
- `exceptSelf` and `exceptSelfByDivision` return equal arrays for every input that does not overflow.
- `signOfProduct` is one of -1, 0 and 1 and equals the sign of the product computed with `BigInteger`.
- `beautySum` returns a `long` that is at most `2 * (n - 2)`.

## Overflow

Products are `long`. Every multiplication uses `Math.multiplyExact`, so a product that does not fit throws `ArithmeticException`. A test uses four values of `Integer.MAX_VALUE` and expects the exception, and another test uses `100000 100000 3`, whose largest answer, 10 billion, is larger than an `int` and fits the `long`.

## What stays untouched

The input arrays are never changed. A test compares an array before and after every call.

## The standalone classes

The standalone classes for the practice problems have their own contracts. `SignOfProduct.arraySign` counts the negatives and stops at a zero. `ProductOfNumbers` keeps prefix products since the last zero in an `int` list, as the official problem promises products that fit in 32 bits. `BeautySum.sumOfBeauties` returns an `int`, because the sum is at most about 200000.

## What the contract does not cover

The classes do not support updates to the array. They do not handle products modulo a number, and they do not compute a product of a range other than the one defined by a position and its two sides.
