# Consume common membership once

[Hashing](../README.md) | [Repository](../../README.md)

## Central idea and recognition

A local membership set can act as the unclaimed part of the answer. When I find a matching value, I remove its eligibility immediately. This fits unique intersection, matched-ID reconciliation and other questions where a value should be reported once. It does not preserve repeated quantities.

Both inputs must use the same equality rule. The input arrays need not be sorted. This template uses all Java int values, rejects null arrays and accepts empty arrays. Its set belongs to the method, so removal cannot mutate a caller's collection.

![Diagram: consume common membership](../diagrams/consume-common-membership.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Candidate set 2,4,9"] --> B["Scan 4: remove succeeds"]
 B --> C["Emit 4<br/>candidate set 2,9"]
 C --> D["Scan 4 again<br/>remove fails"]
 D --> E["No second emission<br/>membership has been consumed"]
```

</details>

[Editable source](../diagrams/consume-common-membership.mmd).

## Why the update works

Before scanning position i, remaining contains precisely those distinct values of the stored input that have not appeared in the scanned prefix. If remove(x) succeeds, x exists on both sides and has not yet been emitted. Removing it preserves the invariant and prevents another occurrence from emitting again. If it fails, either x was never a candidate or it has already matched. Both reasons require no output.

After the scan, take any common value x. Its first occurrence in the scanned side finds x still eligible and emits it. Therefore none is missed. Conversely a value outside the intersection cannot trigger successful removal. This proves completeness, membership and uniqueness separately.

## Template implementation

This exact method belongs to [CommonElements](../src/main/java/atlas/hashing/CommonElements.java). Imports and the array helper are in the [full class](../notes/15-find-common-elements.md).

```java
public static int[] byHashRemoval(int[] first, int[] second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        int[] stored = first.length <= second.length ? first : second;
        int[] scanned = first.length <= second.length ? second : first;
        Set<Integer> remaining = new HashSet<>();
        for (int value : stored) remaining.add(value);
        List<Integer> result = new ArrayList<>();
        for (int value : scanned) if (remaining.remove(value)) result.add(value);
        return array(result);
    }
```

## Worked example and dry run

Store [2,4,4] as {2,4}. Scan [4,4,9,2]. The first 4 succeeds and emits 4. The second 4 fails because the first removed it. 9 never belonged. 2 succeeds. The answer is [4,2], not [2,4], because scan order controls representation. The set never needs an extra emitted-membership table.

The nested baseline separately scans the other input and earlier output, taking O(nm+nk+n) for k output values. The hash template takes expected O(n+m) time under proper dispersion and O(min(n, m)) lookup storage plus O(k) result storage. Conversion holds both boxed and primitive output temporarily, still O(k). These are expected hash costs, not guaranteed constant-time operations under every collision pattern.

## Variants and failure conditions

Use contains plus a separate emitted set if candidate membership must remain available for another pass. Copy a caller-owned set before destructive removal. For multiplicity, replace eligibility with remaining count and decrement one per match. For already-sorted arrays, compare two positions and skip equal runs. For all-array intersection, remove values absent from each next array rather than consuming them permanently at their first successful match.

A repeated-key join is different: one matching value may represent many pairs of indices. Do not erase that information with this template. Do not return HashSet iteration order as if it were scan order. Do not assume first-argument output order when the method chooses its shorter side dynamically.

## Practice and revision

Use [349](../solutions/intersection-349.md) directly. Compare the incremental intersection count in [2657](../solutions/prefix-common-2657.md) and suffix-bucket count in [2306](../solutions/naming-company-2306.md). Explain what is consumed and why a second match must fail. Return to [the full lesson](../notes/15-find-common-elements.md) for independent sorted and nested baselines.
