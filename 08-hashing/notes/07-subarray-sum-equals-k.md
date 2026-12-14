# Subarray Sum Equals K

[Hashing](../README.md) | [Repository](../../README.md) | Source coverage

![Diagram: 07 subarray sum equals k](../diagrams/07-subarray-sum-equals-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read next value<br/>Advance the prefix boundary"] --> B["Needed earlier prefix value<br/>Current prefix minus target"]
 B --> C["Add every earlier occurrence<br/>Each is a distinct nonempty start"]
 C --> D["Record current prefix after lookup<br/>Only now eligible for future ranges"]
```

</details>

I start with the output. The question asks how many nonempty contiguous ranges have an exact sum. It does not ask for one pair of values, the largest sum, or the longest matching range. Those differences decide what the map must remember.

This is source row 08.07, page 6, mapped to Prefix Sum + HashMap. The earlier [Arrays row](../../04-arrays/notes/13-subarray-sum-equals-k.md) already provides the complete reusable implementation and arithmetic proof. It remains unchanged. This row develops the Hashing view: what a key means, why its value is a frequency, and when an apparently similar lookup answers the wrong question. Later longest-subarray, XOR and equal-prefix-state rows remain separate coverage.

## Why a prefix becomes a key

Read [frequency counting](03-frequency-counting.md), [pair counting](06-count-pairs-with-given-sum.md) and the earlier [prefix-sum guide](../../patterns/prefix-sum.md). A subarray is a continuous interval of original positions. A prefix is the portion before a boundary. Define P [0]=0 and P [r] as the sum of the first r values. Then the half-open interval [l, r) sums to P [r]-P [l]. No sorting or positivity assumption appears in this identity.

To obtain target k, the earlier boundary must satisfy P [l]=P [r]-k. At the current right boundary, the key is that needed prefix value. The map value tells how many earlier boundaries have it. Each occurrence is a different possible start. The values themselves need not be different.

For [1,-1, 0], target zero, the prefix sequence is [0, 1, 0, 0]. The three zero-prefix boundaries are 0, 2, 3. Their valid ordered boundary pairs give [0, 2), [0, 3) and [2, 3). All three ranges count, although two are formed from the same pair of prefix values.

## Start from a direct count

Choose each start and extend each end, keeping a running long sum. Every nonempty range appears exactly once. This costs Theta(n squared) time and O(1) auxiliary space. If every range is summed from scratch, the extra loop raises time to Theta(n cubed). Neither needs hashing and both are useful small-input oracles.

Building an array of prefixes makes one range query O(1), but checking every boundary pair is still quadratic. Prefix sums remove repeated additions. The frequency map removes repeated searches for earlier boundaries. These are two separate improvements, not two names for the same work.

## The map invariant

Before reading values [i], prefix equals P [i]. The map contains exactly boundaries 0 through i, grouped by their prefix values. The answer already counts all matching nonempty ranges with right boundary at most i.

Add values [i] to obtain P [i+1]. Query the frequency of P [i+1]-k. By cancellation, those and only those earlier boundaries create a valid range ending now. Every contribution has a unique right boundary and a unique earlier boundary, so no range is missed or repeated. Only then record P [i+1]. That restores the invariant for the next item.

The initial map is {0:1}. This is one real boundary before the first value, not one empty answer. A query happens after consuming an item. Inserting the current prefix before querying would allow l=r when k=0. On [0], that incorrect order returns two instead of one. Omitting the initial zero loses ranges starting at index zero.

The loop consumes one item each time and ends after n items. At that point all possible right boundaries have been processed. The [pattern contract](../patterns/ordered-prefix-frequency-contract.md) isolates this proof from the array arithmetic.

## Detailed trace

For [2,-2, 2, 0] and k=2, seed earlier={0:1}, prefix=0, total=0. Reading 2 gives prefix 2, needed 0, contribution 1 and total 1; record 2 once. Reading -2 gives prefix 0, needed -2, contribution 0; record 0 a second time. Reading 2 gives prefix 2, needed 0, contribution 2 and total 3; record 2 a second time. Reading 0 keeps prefix 2, again finds two earlier zeros, and reaches total 5. Record 2 a third time only after that query.

The five ranges are [0, 1), [0, 3), [2, 3), [0, 4) and [2, 4). The [ledger](../worked-examples/subarray-prefix-count-ledger.md) traces both boundaries and map state. A HashMap may print keys in another order; iteration order is irrelevant to correctness.

## Runnable Java without another algorithm copy

The compiled [TargetSubarrays](../../04-arrays/src/main/java/atlas/arrays/TargetSubarrays.java) already implements rescanning, running sums, prefix-pair enumeration and prefix frequencies. Reuse it rather than add a second general-purpose library. Run `mvn -pl 04-arrays,08-hashing -am clean verify`, then `java -cp 04-arrays/target/classes atlas.arrays.TargetSubarraysDemo`. Its actual output is retained in the ledger.

The new [self-contained 560 adapter](../src/main/java/atlas/hashing/nativeadapters/PrefixCount560.java) provides the ordinary judge signature without depending on a second source file. It has the same invariant and checked int return. The [native source](../native/prefix-count-560/Solution.java) differs only by package/class naming. This is a packaging boundary, not a new general algorithm. No online submission or acceptance is claimed.

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Solution {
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
}
```

## Arithmetic and cost

The reusable class accepts an int array and any long target, rejects null, preserves input and returns zero for empty input. Those are helper contracts. Official 560 instead requires 1..20000 values in -1000..1000 and an int target in -10000000..10000000. Its correct count is at most 200010000, so an int result fits. The native wrapper uses Math.toIntExact rather than silently wrapping on extended inputs.

For an int-sized array, every actual prefix and contiguous sum fits long. The generic library also bounds the long target before computing prefix-target. A target outside [n times Integer.MIN_VALUE, n times Integer.MAX_VALUE] cannot match. Within that broad interval, the largest possible prefix-target magnitude is below Long.MAX_VALUE. Read the full bound in the preserved Arrays note. The 560 signature's target is already int, so its native long subtraction is safe without the generic target guard. Casting after an int addition has overflowed would be too late.

For a feasible target, each item performs a constant number of map operations. With HashMap's dispersion assumption, time is expected Theta(n); no unconditional constant-time lookup is promised. At most n+1 distinct prefixes exist, giving O(n) auxiliary storage and O(1) result storage. An all-zero array uses one key but still takes a full scan. Its quadratic answer is accumulated, not enumerated. The generic impossible-target guard can return in O(1).

## Recognition and failure cases

Use this pattern when the range is contiguous, the relation is exact equality, and signed values are allowed. First derive the needed earlier key, then choose metadata from the requested output. A set is enough only for existence. Frequency is required for count. Earliest position is needed for a longest-length contract. The [comparison](../comparisons/prefix-frequency-index-and-pair-counts.md) keeps these meanings separate.

A sum window that shrinks whenever sum exceeds k has no proof for signed values. On [3,-2] and target 1 it can discard the start before the later -2 repairs the sum. Nonnegative input can justify an at-most difference, including zeros, but that is a separate monotonicity proof. [Binary practice](../../problem-sets/binary-subarrays-with-sum.md) teaches that restricted route. Kadane and prefix minima optimize a maximum, not a count at one exact difference. Sorting prefix values can erase the l<r requirement for nonzero k.

## Boundaries, validation and revision

Check a matching singleton, an absent target, negative values and target, repeated zeros, full-range matches, sums beyond int and a count beyond int. Do not reset a negative prefix, omit the seed, overwrite a frequency with one or insert before querying. All input stays unchanged.

The preserved library has a BigInteger direct-range oracle and exhaustive signed arrays. New tests independently compile the official-signature class, compare signed cases with direct BigInteger sums and check the largest official zero count. [Practice](../problem-sets/prefix-count-practice.md) adds known-boundary 303 and row-compressed 1074 as different contracts, with separate original explanations and tests.

Explain why each stored frequency represents contiguous ranges without storing their values. Prove why current boundaries are ineligible starts. Give one case where a set undercounts, one where a signed window discards a valid start, and one where int sums wrap. Explain why returning all matching intervals cannot inherit the count-only output-space claim.
