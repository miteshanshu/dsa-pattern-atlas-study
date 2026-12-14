# Define ranges, totals and retained evidence

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Input and output

The [reusable core](../src/main/java/atlas/window/ExactDistinctWindow.java) accepts int arrays with arbitrary signed values, including both int extremes. Equality is Java int equality. Null input throws NullPointerException. Negative K and negative trace cap throw IllegalArgumentException. Empty arrays and K 0 have zero nonempty exact ranges. K above global support also gives zero. Ordinary count methods do not modify input and require no concurrent mutation while scanning.

This is a token-array API. It does not silently choose UTF-16 units, Unicode scalars, grapheme clusters or normalized text. A caller adapting a string must choose its representation explicitly. Earlier [text budget notes](distinct-budget-contract.md) explain why those choices differ.

## Numeric safety

A length-n array has n(n+1)/2 nonempty positional ranges. Under Java array index bounds this fits long, but it can exceed int. At n 70,000 the count is 2,450,035,000. Tests use that repeated-value case. Counts and cumulative totals use long. A per-right contribution is at most n and fits int. K+1 in the complexity discussion is mathematical, never computed to size storage in this implementation.

## Trace contract

Step stores a right index, incoming token, two exclusive-band boundaries, contribution and running total. Its public constructor checks shape, not whether those fields genuinely came from a particular input. The trace method copies the input before scanning and returns an unmodifiable list. Mutating the original after the call cannot change retained events. Callers must not mutate during copying. Cap zero retains no events. A positive cap keeps a prefix while the algorithm still processes later reads.

## Full space account

For positive K, each live map has at most K keys after repair and at most min(n, K+1) on insertion. The fused scan keeps two independent maps. Auxiliary map storage is O(min(n, K+1)). Count results use O(1) output. A trace additionally copies n tokens and retains t=min(n,cap) Step records, so its total extra memory is O(n + min(n,K+1) + t). At K 0 no map is needed; count may return zero after an empty-effect traversal, and trace still visits every event.

## Scope and practical limits

The baseline is expected quadratic; hash-based optimized methods are expected linear under suitable dispersion, not an unconditional worst-case hash claim. No sorting or input alphabet compression is hidden. Huge requested traces can exhaust available memory despite the cap being an int. The cap controls output volume, not a memory guarantee. The [practice natives](../problem-sets/exact-distinct-practice.md) follow official positive targets and narrower token domains, with checked int conversion for judge answers. They are not replacements for this validating reusable API.

## Revision

Name the difference between input, working state and retained output. Explain why rejecting negative public K does not contradict returning zero from a private negative-threshold helper in a binary-sum solution. Those are different contracts.

## Visual explanation

![Diagram: Define ranges, totals and retained evidence](../diagrams/exact-distinct-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Public array and target"] --> B["Reject null or negative K"]
 B --> C["Count methods: read-only scan"]
 B --> D["Trace: snapshot array"]
 D --> E["Process all reads"]
 E --> F["Retain at most cap immutable steps"]
 C --> G["Return long count"]
 F --> H["Input copy and output costs explicit"]
```

</details>
