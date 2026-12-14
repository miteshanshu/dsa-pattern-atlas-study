# Nonempty ranges, copied input and long thresholds

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Model before shortcuts

The API accepts int[] values >=0 and long target >=0. It clones the array, then validates every copied value. A later negative value must not hide behind an early one-element answer or an unreachable threshold shortcut. The caller must not mutate the array concurrently while it is copied. The snapshot protects subsequent work, not a race during the copy itself.

Empty input has no nonempty range. Nonempty input with target 0 returns [0, 1), even if its first value is positive. This is not the empty-window convention used by some mathematical formulations. Optional.empty represents no answer. A Range record checks start>=0, end>start, sum>=0. It cannot prove that those coordinates and sum belong to a source it was never given.

## Why long is enough for real sums

A Java array length fits nonnegative int. Even the mathematical upper bound (2^31-1) values each equal to Integer.MAX_VALUE totals 4611686014132420609, less than 2^62 and Long.MAX_VALUE. Actual JVM allocation limits are lower. Every accumulated nonnegative range sum therefore fits long. Subtracting prefix[start] from a later prefix is nonnegative and no greater than that total.

A target is not bounded by the input total. Long.MAX_VALUE is permitted and may be unreachable. Adding it to a positive prefix can overflow, so the prefix method compares a real prefix difference to target instead. The direct and width scans also compare actual sums without target+1 or target+prefix arithmetic.

## Ownership and retained state

Range, Candidate and Trace are immutable records. Trace copies its candidate list. It keeps at most cap candidates, yet scans all n values, counts every sufficient-start retirement and returns the final best. truncated compares retained count to actual candidate count, not to n. A trace with no sufficient range is not truncated merely because n>cap.

The public Candidate is a diagnostic data shape, not a self-validating proof. The public Trace checks basic counts and list ownership, not whether manually supplied candidates are true. Only traces returned by the scan carry the algorithm's semantics. Do not treat a record constructor as a verifier.

## Memory accounting

Every checked method owns O(n) copied input. Prefix search adds O(n) long prefixes. The other algorithms keep O(1) live scan state, apart from immutable output candidates. A bounded trace keeps O(min(n, cap)) records and references in addition to its copied snapshot while running. Candidate range allocation may be linear over the run even when only the final best survives. No range stores a view into mutable caller data.

For primitive native problem classes, use each official contract instead of pretending they share this wider checked API. [209](../solutions/target-minimum-209.md) has strictly positive target/values. [1658](../solutions/target-end-removal-1658.md) permits an empty retained middle. [862](../solutions/target-signed-shortest-862.md) permits signed values and needs another structure.

## Visual explanation

![Diagram: Nonempty ranges, copied input and long thresholds](../diagrams/target-contract-and-overflow.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Require nonnegative long target"] --> B
 B["Copy then validate every input value"] --> C
 C["Never accept an empty result range"] --> D
 D["Compare actual long sums, not prefix plus target"] --> E
 E["Detach diagnostic list and preserve full scan"] --> F
 F["Shape checks are not source-truth verification"]
```

</details>

[Diagram source](../diagrams/target-contract-and-overflow.mmd) | [Sliding Window](../README.md)
