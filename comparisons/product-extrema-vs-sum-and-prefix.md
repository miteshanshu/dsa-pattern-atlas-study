# Product extrema, sum Kadane and prefix/suffix scans

These methods all inspect contiguous ranges, but they discard different information. I choose the state from the operation and input domain, not from the fact that the title contains "maximum subarray".

### Maximum-sum Kadane

Retain the largest sum ending here. Adding the same value preserves candidate order. This state does not handle product sign reversals.

### Running product extrema

Retain the largest and smallest products ending here. Multiplication either preserves or reverses order. Products must be exact or explicitly range-checked.

### Integer prefix/suffix products

Retain products from both ends of zero-free blocks. Nonzero integer magnitudes are at least one, which supports the block argument. Fractional magnitudes below one break that argument.

### All intervals

Enumerate every start and end. This needs no compressed-state assumption, but takes quadratic product updates.

The first three use O(n) arithmetic operations. All-interval enumeration uses Theta(n²). Exact arithmetic can make each operation cost more as products grow. Only a safe fixed-width contract justifies constant-time word operations and constant auxiliary words.

## Why a sum needs only one ending extreme

Suppose one previous ending sum is larger than another. Adding the current value to both preserves that order. The smaller ending sum cannot become the better extension at this step. The new value alone still competes with that extension, so the scan can start a new range.

That proof fails for multiplication by a negative number. If old products are 3 and -6, multiplying by -4 gives -12 and 24. The old minimum becomes the new maximum. Keeping the minimum is the smallest useful change to the state.

The arrows below give a reading order through separate choices, not execution steps of one algorithm.

![Diagram: product extrema vs sum and prefix](diagrams/product-extrema-vs-sum-and-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sum: adding x preserves order"] --> B["Keep one ending maximum"]
 B --> C["Product: negative x reverses order"]
 C --> D["Keep two ending extrema"]
 D --> E["Integer prefix and suffix is an alternative"]
 E --> F["Requires nonzero magnitude at least one"]
 F --> G["Fractions below one break that argument"]
```

</details>

## Why integer prefix/suffix scanning works

Zeros divide the input into zero-free blocks. A zero-containing interval has product zero, so zero itself must compete with the best result from those blocks.

Inside a block, every absolute value is at least one. If its negative count is even, taking the whole block gives a positive product at least as large as any product obtained by dropping factors. Factors with magnitude one can tie, but cannot improve the value.

If its negative count is odd, a positive interval must exclude at least one negative. It can be extended, without reducing its positive magnitude, until it reaches the block's left boundary or right boundary. The best candidate is therefore covered by a block prefix or suffix. Equivalently, compare removing the prefix through the first negative with removing the suffix beginning at the last negative. A one-element negative block has no positive candidate, so retain its negative singleton rather than pretending an empty product of one is allowed.

The implementation scans from both ends. When a running product became zero on the previous step, it restarts at one before multiplying the next value. It compares the resulting zero before any later restart. This keeps zero in the answer set and never returns a restart identity by itself.

## A domain counterexample

For `[0.5,4,0.5]`, the best interval is the middle singleton 4. Left prefixes have products 0.5,2,1; right suffixes have the same values. The prefix/suffix rule returns at most 2 and misses 4. Extending a positive interval can reduce its product when a factor has magnitude below one.

This is a mathematical comparison, not a floating-point API promise. The Java implementation accepts integers. The two-state recurrence is valid over exact ordered real multiplication too, but finite floating-point values add rounding, underflow, overflow and NaN policies that this library does not define.

## Arithmetic is part of the contract

The current [LeetCode 152 statement](https://leetcode.com/problems/maximum-product-subarray/) guarantees every subarray product fits a signed 32-bit integer. That covers both ending extremes, including the negative one. The ordinary-instance adapter uses checked long multiplication and checked int conversion.

A general caller does not inherit that guarantee. For a long chain of tens around one negative, the positive optimum may be small enough for a primitive type while a very negative whole-block product exceeds its range. The exact method handles this with `BigInteger`; the checked-long method throws. Both are honest contracts. Silent wraparound is not a third correct method.

Let B be the largest number of bits needed by a live product. Exact running extrema and exact prefix/suffix retain a constant number of numbers, each using up to O(B) bits. Multiplication and comparison depend on B. For n input integers of at most b bits, O(nb) is a safe upper bound on product bit length. The linear label counts arithmetic operations, not machine instructions or total allocated bytes.

## Choosing by the requested result

If the question asks for maximum product and a witness with a precise tie rule, the explicit two-state recurrence keeps that policy visible. The exact library returns the earliest start, then earliest end. A zero-ending witness needs special care because every earlier start ties at zero.

If the question asks only for maximum integer product value, either exact running extrema or integer prefix/suffix can work. Prefix/suffix does not automatically produce the same witness policy.

If the question asks for longest positive-product length, retain signs and lengths. Multiplying magnitudes adds cost without answering anything useful. If it asks for three arbitrary positions, retain element extrema, not ending ranges. Sorting can help that separate selection problem but destroys the adjacency needed here.

If the question adds a window length cap, a circular range, modular comparison or a changing input, none of these unrestricted scans should be reused without a new proof.

## Practice and related material

The [source note](../04-arrays/notes/25-maximum-product-subarray.md) contains the full runnable implementation and invariant. The [pattern guide](../patterns/running-product-extrema.md) concentrates on recognition and failure conditions. The [worked example](../worked-examples/product-sign-and-zero-trace.md) follows witnesses through sign changes and zeros. The [practice guide](../problem-sets/product-state-contracts.md) separates contiguous product, sign length and three-position selection.

[Arrays](../04-arrays/README.md) · [Repository](../README.md)
