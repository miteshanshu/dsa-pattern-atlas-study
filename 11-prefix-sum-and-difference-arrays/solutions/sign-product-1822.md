# Solution: Sign of the Product of an Array (1822)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1822: implement `signFunc(x)` that returns 1 if `x` is positive, -1 if negative and 0 if zero. Given an integer array `nums`, let `product` be the product of all values in the array. Return `signFunc(product)`. Official limits: `1 <= nums.length <= 1000` and `-100 <= nums[i] <= 100`.

![Diagram: Solution: Sign of the Product of an Array (1822)](../diagrams/product-self-solution-1822.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start with sign 1"] --> B
 B["A zero: return 0 at once"] --> C
 C["A negative: flip the sign"] --> D
 D["Return the sign"]
```

</details>

[Editable diagram](../diagrams/product-self-solution-1822.mmd).

## Approach

Only the sign matters, and the sign of a product is decided by whether it contains a zero and how many negatives it has. Start with the sign 1. If a value is 0 the product is 0, so return 0. If a value is negative, flip the sign. This is the empty product 1 from the lesson, taken as a sign. No prefix or suffix cell is built, because the true product is never formed. That is the honest place of this problem in the row: it is the plain whole-array case, with the product replaced by its sign, which shows why the cells are only needed when the product itself has to be split around a position.

## Native code

```java
/** Standalone solution: only the sign of the product matters, so count the negatives and stop at a zero. */
public final class SignOfProduct {
    public int arraySign(int[] nums) {
        int sign = 1;
        for (int v : nums) {
            if (v == 0) return 0;
            if (v < 0) sign = -sign;
        }
        return sign;
    }
}
```

## Complexity

Time O(n). Space O(1). The product itself would reach 100 to the power 1000, which no integer type holds, so forming it would be a mistake.

## What was tested

The native class returns 1, 0 and -1 on the three official examples. In `ProductExceptSelfPracticeTest` the native class and the main class method `signOfProduct` match a `BigInteger` product on 3000 random arrays of length 1 to 30 with values from -100 to 100. A separate harness compares the native class with its own `BigInteger` check on 30000 random cases (seed 1025) and printed `ok 30000 seed 1025`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Multiplying the values, which overflows. Returning the count of negatives. Forgetting that a zero ends the question, even when it comes after a negative. Flipping the sign for a zero. Treating the empty array as having sign 0, although the official limits keep at least one value.

## A dry run on -1 -2 -3 -4 3 2 1

Official example 1 answers 1. The sign starts at 1.

- -1 is negative, the sign becomes -1.
- -2, the sign becomes 1.
- -3, the sign becomes -1.
- -4, the sign becomes 1.
- 3, 2 and 1 are positive, so the sign stays 1.

Example 2, `1 5 0 2 -3`, returns 0 at the third value. Example 3, `-1 1 -1 1 -1`, has three negatives, so the sign ends at -1.

## Why the sign is enough

The product of nonzero values has a magnitude and a sign, and each factor changes only the sign by being negative. An even number of negative factors gives a positive product and an odd number gives a negative one. Any zero makes the whole product 0, whatever the other values are.
