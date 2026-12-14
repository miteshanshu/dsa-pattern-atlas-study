# Running maximum and minimum products

I use this pattern when the next operation can reverse which previous state is useful. For a contiguous product, multiplying by a negative value turns the smallest ending product into a candidate for the largest new product.

The important word is **ending**. The two states describe subarrays ending at the same current position. They are not the largest and smallest values anywhere in the input. The best answer over all endpoints is a third state.

## Recognition and preconditions

The question asks for a contiguous, nonempty range and the value of a multiplicative aggregate. Negative values are allowed. A minimum that looks unhelpful now can become useful after a sign change. These clues point to retaining both extremes rather than copying maximum-sum Kadane unchanged.

The central recurrence assumes exact arithmetic and ordinary ordered integer multiplication. Fixed-width wraparound does not preserve that ordering. The general [ProductSegments](../04-arrays/src/main/java/atlas/arrays/ProductSegments.java) implementation uses `BigInteger`. Its checked-long alternative is appropriate only when the required ending products fit, or when throwing on overflow is the intended policy.

## The template and why it works

For current value `x`, form `x`, `oldHigh*x` and `oldLow*x`. Take their maximum as the new high and their minimum as the new low. Update the global best from the new high.

```text
high = low = best = first value
for each later value x:
    extendHigh = old high * x
    extendLow  = old low  * x
    high = maximum(x, extendHigh, extendLow)
    low  = minimum(x, extendHigh, extendLow)
    best = maximum(best, high)
```

Every ending interval is a singleton or an extension. For positive `x`, multiplication preserves order; for negative `x`, it reverses order; for zero, every extension ties at zero. Interior old products cannot produce a value beyond the products from the two old extremes. The singleton permits a fresh start.

![Diagram: running product extrema](diagrams/running-product-extrema.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read current value x"] --> B["Positive: order preserved. Negative: order reversed. Zero: all products zero."]
 B --> C["Save oldHigh times x and oldLow times x"]
 C --> D["Compare both extensions with singleton x"]
 D --> E["Keep new high and new low"]
 E --> F["Update global best"]
```

</details>

Save both old extensions before either assignment. A sign-swap implementation is another valid value-only form, but the explicit candidates make the dependency easier to inspect. The runnable Java implementation and its exact witness rules are in the [source note](../04-arrays/notes/25-maximum-product-subarray.md).

## Template implementation

```java
  public static Segment maximum(int[] values) {
    requireNonempty(values);
    Segment high = new Segment(BigInteger.valueOf(values[0]), 0, 1);
    Segment low = high;
    Segment best = high;
    for (int i = 1; i < values.length; i++) {
      BigInteger value = BigInteger.valueOf(values[i]);
      if (values[i] == 0) {
        // Every ending product is zero. Its earliest witness starts at index zero.
        high = new Segment(BigInteger.ZERO, 0, i + 1);
        low = high;
        best = larger(best, high);
        continue;
      }
      Segment alone = new Segment(value, i, i + 1);
      // Both extensions use the previous endpoint's states.
      Segment fromHigh = new Segment(high.product().multiply(value), high.from(), i + 1);
      Segment fromLow = new Segment(low.product().multiply(value), low.from(), i + 1);
      high = larger(alone, larger(fromHigh, fromLow));
      low = smaller(alone, smaller(fromHigh, fromLow));
      best = larger(best, high);
    }
    return best;
  }
```

This exact method belongs inside `ProductSegments`. It depends on the `Segment` record, `requireNonempty`, `larger` and `smaller` helpers shown in the linked complete source note. It is not a standalone class. It returns an exact value and the specified witness, so the explicit zero branch carries more information than the value-only pseudocode.

## Work through a sign change

For `[-2,3,-4]`, initialize high, low and best to -2. At 3, the candidates are 3, -6 and -6. High becomes 3, low becomes -6 and best becomes 3. At -4, the candidates are -4, -12 and 24. High becomes 24, low becomes -12 and best becomes 24.

A single-high scan discards -6 after the second position. It therefore has no way to create 24 at the third position. This is a state-definition error, not an unlucky boundary case.

## Zero, initialization and witnesses

Seed from the first element. Zero is not a universal initial answer: `[-3]` must return -3. One is the multiplication identity, but it is not an allowed empty interval in this problem.

At zero, both ending values become zero and the global best stays the larger of its old value and zero. The next value may either start a new interval or extend a zero-containing interval. An explicit reset-to-one implementation must still compare zero before resetting and must never offer an empty identity as a result.

If returning indices, retain a starting index with each extreme and carry it with that extreme. A specified tie rule adds work to the proof. Our earliest-start rule uses `[0,i+1)` for both states at zero because all zero-ending intervals tie, including starts not represented by the old extrema. At nonzero values, strict monotonicity preserves the extrema and their earliest starts. See the [worked witness trace](../worked-examples/product-sign-and-zero-trace.md).

## Variants that change the state

For [maximum positive-product length](https://leetcode.com/problems/maximum-length-of-subarray-with-positive-product/), store lengths rather than products. Positive and negative ending lengths exchange roles at a negative value. A missing interval has length zero; when there is no old negative interval, a negative value cannot create a positive-ending interval. Zero clears both. This avoids product overflow entirely.

For arbitrary three indices, track the three largest and two smallest elements instead. Adjacency is absent, so the ending-state recurrence is the wrong model. For a fixed-length window, deletion changes the transition and zeros need separate handling. For circular ranges or length-bounded ranges, these unrestricted ending extrema are not enough: the winning start may expire. Do not add a length check to this template and assume the proof survives.

## Costs and alternatives

The scan uses O(n) arithmetic operations and a constant number of live numeric states. With exact integers, the bit lengths of those states can grow with the input, so this is not an O(1)-byte claim. With safe fixed-width products, it is Theta(n) time and O(1) auxiliary words. The [comparison guide](../comparisons/product-extrema-vs-sum-and-prefix.md) explains the arithmetic model and the integer prefix/suffix alternative.

Brute force is a useful small-input oracle because it enumerates all starts rather than trusting the compressed state. Integer prefix/suffix scanning is another linear-arithmetic alternative, with a proof based on magnitudes at least one. Maximum-sum Kadane needs one ending extreme because addition never reverses order.

## Practice and revision

Use [the separate practice guide](../problem-sets/product-state-contracts.md) for verified Easy and Medium problems, hints, original solutions and ordinary-instance Java adapters. The source row gains coverage only from its own reviewed material, not because this pattern may apply elsewhere.

Before using the pattern, answer four things: what must end here, what negative multiplication changes, how a new interval starts, and what arithmetic the contract permits. If any answer changes, revisit the state instead of forcing the template.

[Arrays](../04-arrays/README.md) · [Repository](../README.md)
