# Triples with Bitwise AND Equal To Zero

The reusable idea is a frequency of pair summaries. The compatibility rule is bitwise, and the index contract is different from unordered pair sums.

[Official 982, Hard](https://leetcode.com/problems/triples-with-bitwise-and-equal-to-zero/) | [Practice](../problem-sets/count-pairs-practice.md) | [Repository](../../README.md)

![Diagram: and triples 982](../diagrams/and-triples-982.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 2, 1, 3<br/>All 9 ordered pairs"] --> B["AND mask counts<br/>0:2; 1:3; 2:3; 3:1"]
 B --> C["Third value 2 accepts 0 and 1<br/>Contribution 5"]
 C --> D["Third value 1 accepts 0 and 2<br/>Contribution 5"]
 D --> E["Third value 3 accepts only 0<br/>Contribution 2; total 12"]
```

</details>

## Read the contract before borrowing a loop

Choose i, j, k independently from the entire array. Their order matters and they may be equal. Count triples for which nums[i]&nums[j]&nums[k] is zero. Current official bounds are 1<=n<=1000 and 0<=values<2^16. The native countTriplets method returns int. This is not an arithmetic sum problem and not i<j<k.

For [0, 0, 0], all 3^3=27 ordered index triples work. Choosing three distinct positions would give a different answer. For a one-element array [0], the repeated tuple(0, 0, 0) is valid. These cases expose the wrong index restriction immediately.

## Baseline: inspect every ordered triple

Three full loops generate n^3 index choices, including repeated indices. Check the AND expression and add one for zero. This is O(n^3) time with O(1) extra state. Tests use an arithmetic per-column predicate rather than the native bitwise expression: a common one exists only when all three words have digit 1 in the same column. There are 16 columns under the official bound.

The baseline makes the index domain obvious but repeats the first two choices for every third position. Their only effect on the last check is their pairwise AND result.

## Group equal pair masks, preserve their weight

For every ordered pair(i, j), compute m=nums[i]&nums[j] and increment count[m]. The two loops both cover the whole array. When i andj refer to different positions, reversing them is a different pair even if the AND value is unchanged. Equal values and equal indices also contribute their own choices.

Then process every third index k. A group with maskm contributes count[m] if(m&nums[k])==0. All pairs in that group have exactly the same compatibility result, so they can be tested together. The frequency retains how many original pairs the group represents.

For [2, 1, 3], the ordered-pair mask frequencies are 0:2, 1:3, 2:3, 3:1. With third value 2, compatible masks 0 and 1 contribute 2+3=5. Third value 1 accepts 0 and 2, another 5. Third value 3 accepts only 0, adding 2. Total 12. A set of masks would produce 2+2+1=5 and lose valid index choices.

## Why grouping is exact

Partition the n^2 ordered pairs by their AND result. Every pair belongs to exactly one group. Bitwise AND is associative, so the triple predicate depends on the first pair only through that mask. For a fixed third index, either every pair in a group works or none do. Adding its frequency therefore counts exactly the valid triples ending at that third index. Each ordered triple has one first pair and one third index, so it appears once. The proof does not require distinct indices or subtraction of diagonal cases.

There is no single arithmetic complement to look up. Many masks can be disjoint from a third word, so this implementation scans the present groups. It is a weighted-summary transfer, not a literal sum-complement template. Do not force the source lesson's prefix invariant onto it.

## Complete native Java

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int countTriplets(int[] nums) {
        Map<Integer, Integer> pairMasks = new HashMap<>();
        for (int first : nums) {
            for (int second : nums) {
                int mask = first & second;
                pairMasks.put(mask, pairMasks.getOrDefault(mask, 0) + 1);
            }
        }
        int triples = 0;
        for (int third : nums) {
            for (Map.Entry<Integer, Integer> group : pairMasks.entrySet()) {
                if ((group.getKey() & third) == 0) triples += group.getValue();
            }
        }
        return triples;
    }
}
```

## Actual costs and numeric limits

Let d be the number of distinct pair masks. Building the map takes expected O(n^2) time. Testing each group against each third value takes O(nd) visits, plus HashMap iteration's capacity overhead. With the normal map growth policy capacity is proportional to its size, so expected total time is O(n^2+nd), and space is O(d). Here d<=min(n^2, 65536). It is wrong to call this unconditionally O(n^2) while omitting the scan over masks. At these bounds the scan has at most 65536000 group visits, separate from the pair build. No benchmark speed claim follows from that bound.

One pair frequency is at most n^2<=1000000. The final answer is at most n^3<=1000000000, so int is safe under the actual statement. The code uses no output list. It does not change nums. Values outside the 16-bit nonnegative contract or arrays longer than 1000 require a fresh bound analysis, not just faith in the same return type.

A dense 65536-entry table can replace the map, trading predictable scans and direct addressing for allocation and zero initialization even when few masks occur. Submask enumeration or a subset transform can reduce different parts of the work, but requires its own derivation. They are not stages that this method secretly performs. The present implementation is the frequency-grouping algorithm whose proof is above.

## Tests and revision

JUnit checks every four-element array over values 0..7, 1000 full 16-bit random arrays, the official examples, all-zero length 1000 and all-one masks. The independent triple oracle inspects binary digits through division and remainder. The native class is separately compiled and passes 10000 further random comparisons. [Adapter](../src/main/java/atlas/hashing/nativeadapters/AndTriples982.java), [tests](../src/test/java/atlas/hashing/CountPairsPracticeTest.java). No online submission or acceptance is claimed.

Explain why (0, 1, 2) and (1, 0, 2) are different choices even though AND is commutative. Explain why frequency counts are necessary. Derive the contribution 5+5+2 in the worked example. State d in the complexity instead of hiding it behind a fixed 16-bit bound. Finally contrast this contract with the [i<j pair-count lesson](../notes/06-count-pairs-with-given-sum.md).
