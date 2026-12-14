# Product Except Self

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one missing value

Take the array `3 2 5 4`. I want, for each position, the product of all the other values. For position 0 that is `2 * 5 * 4 = 40`. For position 1 it is `3 * 5 * 4 = 60`. For position 2 it is `3 * 2 * 4 = 24`, and for position 3 it is `3 * 2 * 5 = 30`. The answer is `40 60 24 30`.

Doing each of these from scratch multiplies almost the whole array again for every position. The two groups of values that surround a position, the ones before it and the ones after it, are shared with the neighbouring positions, so they do not need to be multiplied again.

The PDF names the technique of this row Prefix Product + Suffix Product. This lesson reads that name as keeping the product of everything before a position and the product of everything after it, and multiplying the two.

## What the task asks

I get an array and I need, for every position, the product of all values except the one at that position. A loop per position costs O(n) each, so O(n squared) in all. The cells of a prefix product and a suffix product are each built in one pass.

## The one idea

Let `pre[i]` be the product of `a[0]` to `a[i - 1]`, with `pre[0] = 1`, the product of no values. Let `suf[i]` be the product of `a[i]` to `a[n - 1]`, with `suf[n] = 1`. The product of everything except `a[i]` is `pre[i] * suf[i + 1]`.

The empty product is 1 for the same reason the empty sum is 0 in the earlier lessons: multiplying by it changes nothing. That is what makes the first and last positions work without a special case.

The class does not need to keep both arrays. It writes `pre[i]` into the answer in a left-to-right pass, then walks right to left with one running variable that holds `suf[i + 1]` and multiplies it into the answer. The second pass reuses the answer array, so the only extra space is one number.

![Diagram: Product Except Self](../diagrams/05-product-except-self.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Left pass: answer i = product before i"] --> B
 B["Right pass: a running product after i"] --> C
 C["Multiply it into answer i"] --> D
 D["Fold in a i, move left"]
```

</details>

[Editable diagram](../diagrams/05-product-except-self.mmd).

The code is the class [ProductExceptSelf](../src/main/java/atlas/productself/ProductExceptSelf.java). Its `prefixProducts` and `suffixProducts` return the two cell arrays, `exceptSelf` is the two-pass form with no division, `exceptSelfByDivision` is the division route kept for comparison, and `signOfProduct` and `beautySum` answer the first and third practice questions.

## Three uses

The first use is the answer itself. For `3 2 5 4` the prefix cells are `1 3 6 30 120` and the suffix cells are `120 40 20 4 1`. Position 2 gets `pre[2] * suf[3] = 6 * 4 = 24`.

The second use is a running product that resets. In problem 1352 the product of the last `k` values of a stream is a prefix product divided by an earlier prefix product, and a zero resets the cells, because no product that spans a zero can be recovered by division.

The third use is a prefix aggregate next to a suffix aggregate that is not a product. In problem 2012 the question for a value is whether everything before it is smaller and everything after it is larger. That is the largest value before it and the smallest value after it, so a running maximum and a stored suffix minimum play the roles of the two products. Problem 1822 only needs the sign of the whole product, which does not need either cell array. The practice page says so.

## A trace of the sample

The ledger on [its own page](../worked-examples/product-self-ledger.md) lists the cells and the answer for `3 2 5 4`, then the cases with one zero and two zeros. The printed run of the class is:

- `pre=[1, 3, 6, 30, 120] suf=[120, 40, 20, 4, 1]`
- `except=[40, 60, 24, 30] oracle=[40, 60, 24, 30]`
- `zero=[0, 24, 0, 0] division=[0, 24, 0, 0]`
- `twoZeros=[0, 0, 0, 0]`
- `sign=1 oracle=1`
- `last2=20 last3=40 last4=0`
- `beauty=2 oracle=2`

## Cost

Two passes, so O(n) time. The space is O(1) beyond the answer array. If both cell arrays are built, the space is O(n). The [comparison page](../comparisons/product-self-versus-division.md) sets this against a loop per position and against division.

## Mistakes worth naming

- Using `pre[i + 1]` instead of `pre[i]`. The product before a position must leave out the value at the position.
- Starting a product at 0. The empty product is 1.
- Dividing the total by the value. That fails when a value is 0, and a zero count has to be handled by hand. The prefix and suffix route needs no case for it.
- Multiplying in `int`. Products grow fast. The class uses `long` and `Math.multiplyExact`, so a product that leaves the `long` range throws and does not wrap silently.
- Updating the running product before it is multiplied into the answer. In the right pass the answer takes the product after the position first, then the value joins it.
- Forgetting that a stream with a zero in it has no usable prefix cells before the zero.

## Recognizing it in a problem

The cues are the words product of the others, everything except this one, all values before and all values after, or a result for every position that depends on both sides. If the operation can be undone by division and has no zero, a total can work. If it cannot be undone, as with a product that may contain zero, a maximum or a minimum, keep one aggregate from each side.

## Habits that keep it correct

Say in words which values are in `pre[i]`, which are in `suf[i + 1]` and where `a[i]` goes. Write the one-value and the empty array first. Put a zero in the array, then two zeros, and check both. Check the answer against a loop on random arrays that include zeros and negative values. The tests in this lesson check 3000 random arrays with values from -4 to 4.

## Questions to answer before moving on

1. Why is the empty product 1?
2. Why does the answer use `pre[i]` and `suf[i + 1]`, and not `suf[i]`?
3. What does the second pass hold in its running variable at position `i`?
4. Why does division need a zero count, and the cell route does not?
5. In problem 2012, which two aggregates take the place of the two products?

## Where to go next

The [proof page](../explanations/product-self-proof.md) turns these claims into an invariant. The [contract page](../explanations/product-self-contract.md) fixes the input rules. The [comparison](../comparisons/product-self-versus-division.md) sets the two passes next to a loop and division. The [worked ledger](../worked-examples/product-self-ledger.md) follows the sample position by position. The [practice set](../problem-sets/product-self-practice.md) lists three problems, and the solutions are [1822](../solutions/sign-product-1822.md), [1352](../solutions/last-k-product-1352.md) and [2012](../solutions/beauty-sum-2012.md). The reusable pattern is [Prefix Product + Suffix Product](../../patterns/prefix-product-suffix-product.md).
