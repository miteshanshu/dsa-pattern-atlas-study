# Ordered prefix-frequency contract

[Hashing](../README.md) | [Repository](../../README.md) | [Main note](../notes/07-subarray-sum-equals-k.md)

![Diagram: ordered prefix frequency contract](../diagrams/ordered-prefix-frequency-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before item i<br/>Map groups boundaries 0 through i"] --> B["Consume item i<br/>Current boundary becomes i plus 1"]
 B --> C["Query earlier matching states<br/>Count ranges ending exactly here"]
 C --> D["Record boundary i plus 1<br/>Invariant holds for next item"]
```

</details>

A useful key is a state at an earlier boundary. The value must retain how many eligible boundaries produced that state. This pattern fits exact contiguous-sum counts because subtracting two prefixes cancels everything outside the range.

## Template implementation and preconditions

Input order is meaningful. Every answer is a nonempty interval between two boundaries. State subtraction must represent that interval's sum without overflow. At each right boundary, the needed earlier state is current prefix minus target. The frequency map must contain strictly earlier boundaries, not all boundaries from the full input.

The following method is an exact excerpt from the compiled native 560 adapter. Its class imports HashMap, Map and Objects. The complete class appears in the [main note](../notes/07-subarray-sum-equals-k.md), and the general long-target library remains [TargetSubarrays](../../04-arrays/src/main/java/atlas/arrays/TargetSubarrays.java).

```java
    public int subarraySum(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Long> earlier = new HashMap<>();
        earlier.put(0L, 1L);
        long prefix = 0;
        long count = 0;
        for (int value : nums) {
            prefix += value;
            count += earlier.getOrDefault(prefix - k, 0L);
            earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1);
        }
        return Math.toIntExact(count);
    }
```

## Why the ordering matters

Before consuming item i, map entries group boundaries 0..i. The next prefix corresponds to boundary i+1. All matching earlier states produce one valid start each, and they all end at i+1. Add their count, then record the current state. Initialization has boundary 0 once and no answers. This is an induction over right boundaries, not a claim that matching values are adjacent in the input.

For [0, 0], the first query sees one zero boundary, then the second sees two. Total 3. Inserting first would see two then three and return 5, including two empty intervals. Using a set would contribute one then one and return 2. Overwriting count with 1 has the same loss.

## Variants and limits

The zero-target case can be counted after the scan by summing choose(frequency, 2) over equal-prefix groups. Any pair of equal states has one earlier and one later position. For nonzero target, simply multiplying whole-array frequencies of s and s+k loses which value came first. For values [1,-1], the prefixes [0, 1, 0] contain two zeros and one one. Target 1 has only one eligible earlier-zero/later-one pair, not the frequency product 2.

A decision about another output changes the map value. One witness needs a position and a choice rule. Longest length needs earliest position. Returning every range needs positions lists and output-sensitive work. A matrix band can create one new one-dimensional signed array per row pair; then the same count contract applies inside each band. These variants do not complete their later source rows automatically.

## Complexity and revision

A scan uses expected O(n) time under hash dispersion and O(n) key storage. A large frequency represents many starts without listing them. Frequency and answer sizes have separate arithmetic bounds from prefix keys. The generic library uses long for all three and checks impossible long targets before subtraction.

Ask what is eligible before each query. If the answer includes the current boundary, or if the map was built from the whole input, the nonempty ordered-range proof is broken. Compare [prefix metadata](../comparisons/prefix-frequency-index-and-pair-counts.md), the [worked trace](../worked-examples/subarray-prefix-count-ledger.md) and [practice](../problem-sets/prefix-count-practice.md).
