# Two Sum: remember the missing value

![Diagram: two sum prefix choice](../diagrams/05-two-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Target 6; values 1, 1, 5"] --> B["Read index 0: value 1<br/>Need 5; no match"]
 B --> C["Keep first index: 1 maps to 0"]
 C --> D["Read index 1: value 1<br/>Need 5; preserve index 0"]
 D --> E["Read index 2: value 5<br/>Need 1; found index 0"]
 E --> F["Return original indices 0 and 2"]
```

</details>

I start with the output: two different original positions whose values add to the target. Values alone are not enough. A set can answer whether a partner exists, but it cannot return its position. A map from value to an earlier index keeps exactly that missing information.

[Hashing](../README.md) | [Repository](../../README.md) | [Complement Lookup](../../patterns/two-sum-complement-lookup.md)

This is source row 08.05 and its Complement Lookup mapping. It does not complete the later pair-counting row. Returning one witness, counting all index pairs and returning unique value pairs are different problems. Read the earlier [HashMap](01-hashmap-basics.md), [HashSet](02-hashset-basics.md) and [frequency notes](03-frequency-counting.md) first. The examples below use Java int inputs and mathematical sums, not wrapped int arithmetic. The [practice route](../problem-sets/two-sum-practice.md), [worked ledger](../worked-examples/two-sum-prefix-ledger.md) and [storage comparison](../../comparisons/two-sum-witness-order-and-storage.md) develop the same contracts from different angles.

## Start with all pairs

For every right index, inspect left indices from zero up to right minus one. If their long sum equals target, return the pair. Every unordered pair occurs once because left is smaller than right. A pair can never reuse one position. If all comparisons fail, no answer exists.

The baseline uses O(n^2) time in the worst case and O(1) auxiliary state. More precisely it may test n(n-1)/2 pairs. A successful first comparison gives an early return, but does not change the worst-case claim. The input is not changed.

The library chooses the earliest second index, then the earliest first index. That is a local deterministic contract, not a rule imposed by LeetCode 1, which guarantees one solution and accepts either index order. Optional.empty represents no answer in this library. Null input is refused.

## Replace only the repeated search

At right, the inner scan is looking for one value: target minus values[right]. Store the first earlier index of every value. Ask the map for the complement before inserting the current value.

Before iteration right, each map entry points to the smallest index of its key in the prefix [0,right). A found index is therefore different from right. If a valid pair ends at right, the earlier value is already represented, so the lookup finds it. When there is no match, putIfAbsent adds the current value only if it has not appeared. That preserves the invariant and its first-index tie rule. Increasing right then proves the same witness order as the baseline.

For [1,1,5], target 6, the first 1 is stored at index 0. The second 1 cannot complete the target and does not overwrite index 0. The 5 at index 2 asks for 1 and returns (0,2). Ordinary put would still find a valid pair, but would return (1,2), breaking this library's stated tie contract.

For [3], target 6, the map is empty when 3 asks for another 3. No pair exists. Inserting first would incorrectly allow index 0 to match itself. With [3,3], the second arrival can use the first, so (0,1) is valid. Duplicate values are allowed; duplicate use of one index is not.

## Arithmetic belongs to the contract

Compute long needed = (long) target - values[right]. Casting after subtraction is too late because the int operation may already have wrapped. If needed is outside int range, no element of this int array can equal it, so skip that lookup and still remember the current value.

Two Integer.MAX_VALUE values do not sum to -2 mathematically. An int-only baseline and an int-only complement implementation can both make that false match, so agreement between them is not enough validation. The test oracle widens before addition. Integer.MIN_VALUE plus Integer.MAX_VALUE does equal -1 and must still be found.

The map never stores null indices. Therefore a null result from get means no stored partner, while index zero is a normal successful result. Do not unbox before checking for null. Do not reject a value merely because it exceeds target: negative partners make that filter invalid.

## Sorting is a different alternative

Make records containing both value and original index, then sort the copy by value and index. Start low and high at opposite ends. If their long sum is too small, no remaining partner paired with this low value can reach target, so remove low. If the sum is too large, no remaining partner paired with high can reach target, so remove high. Equality gives a pair of distinct positions because low is strictly smaller than high.

Each failed comparison removes one boundary, so the scan terminates after O(n) pointer moves. Sorting costs O(n log n) time and the owned record copy needs O(n) space, including object-array sorting workspace of the same order. This is not an O(1)-space method just because its final scan has two pointers. Comparator.comparingInt avoids subtraction overflow inside the ordering relation.

Sorting preserves the ability to recover original indices only because those indices travel with their values. It does not preserve prefix witness priority. On [2,3,3,4], target 6, the prefix scan returns (1,2), but the sorted-boundary method returns (0,3). Both are valid pairs. Tests compare exact pairs only for methods that promise the same tie rule.

Already sorted input with no index-copy requirement is different. LeetCode 167 gives a sorted array and asks for one-based indices with constant extra space. Its native solution can scan the original array directly. Sorting an unsorted array in place would destroy the original positions required by problem 1.

## Costs and choice

Complement lookup visits at most n positions and retains at most d distinct earlier values. Its expected time is O(n), under well-dispersed hashing, with O(d) map space and O(1) result space. Java's HashMap documentation conditions basic-operation cost on hash dispersion. Do not turn that into an unconditional worst-case O(n) promise. A conservative collision-heavy bound for repeated associative lookups is O(n^2); implementation tree-bin details are not the proof of this algorithm.

Use the baseline for a small input, an independent oracle or a strict constant-memory setting. Use complement lookup when unsorted original indices matter and linear extra memory is allowed. Use sorted two pointers when order is already available, or when paying for a copy and sort fits the surrounding work. A sliding window does not replace this search: the chosen positions need not form a contiguous range and negative values give no monotone range condition.

## Edge cases and revision

Empty and singleton arrays return no witness. Two equal values can form a pair only at different indices. Zero and negative targets need no separate algorithm. An unchanged input and an immutable index record avoid aliasing with later array changes. The result stores positions, not copied values, so those positions still refer to the original call's array state.

Explain why query precedes insertion. Derive the map invariant. Show why putIfAbsent is needed for the tie rule but not basic existence. Produce a wrapped-int false match and a valid extreme pair. Explain why the sorted copy may return another valid witness. Finally, state what information is lost when the map stores one index instead of all earlier indices or frequencies. That last question leads to later pair-counting work, not a completion claim here.

## Validation and sources

The compiled library and native practice implementations passed local validation. Two complete clean Java 17 validations passed 1359 tests in 161 suites each. The native practice classes separately passed 75000 independent checks. Registration, audits and publication remain separate gates. No online acceptance or personal solving history is claimed.

Java 17 HashMap defines lookup and dispersion assumptions. Arrays supplies object sorting contracts. The current statements for [1](https://leetcode.com/problems/two-sum/) and [167](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) distinguish original and one-based sorted indices. Independent and community reasoning is recorded in the scoped source ledger, not copied into implementations.

## Complete Java implementation

```java
package atlas.hashing;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Original indices, distinct positions and mathematical sums, without mutation. */
public final class TwoSum {
    private TwoSum() { }
    public record Pair(int firstIndex, int secondIndex) {
        public Pair {
            if (firstIndex < 0 || firstIndex >= secondIndex) {
                throw new IllegalArgumentException("ordered distinct nonnegative indices required");
            }
        }
    }
    private record Entry(int value, int index) { }

    /** Earliest second position, then earliest first position. */
    public static Optional<Pair> byEarlierScan(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int right = 0; right < values.length; right++) {
            for (int left = 0; left < right; left++) {
                if ((long) values[left] + values[right] == target) {
                    return Optional.of(new Pair(left, right));
                }
            }
        }
        return Optional.empty();
    }

    /** Same witness order as byEarlierScan. The map contains only earlier indices. */
    public static Optional<Pair> byComplement(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> firstIndex = new HashMap<>();
        for (int right = 0; right < values.length; right++) {
            long needed = (long) target - values[right];
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                Integer left = firstIndex.get((int) needed);
                if (left != null) return Optional.of(new Pair(left, right));
            }
            firstIndex.putIfAbsent(values[right], right);
        }
        return Optional.empty();
    }

    /** Any witness. A sorted copy preserves indices but not the prefix tie policy. */
    public static Optional<Pair> bySortedCopy(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Entry[] sorted = new Entry[values.length];
        for (int i = 0; i < values.length; i++) sorted[i] = new Entry(values[i], i);
        Arrays.sort(sorted, Comparator.comparingInt(Entry::value).thenComparingInt(Entry::index));
        int low = 0, high = sorted.length - 1;
        while (low < high) {
            long sum = (long) sorted[low].value() + sorted[high].value();
            if (sum < target) low++;
            else if (sum > target) high--;
            else {
                int a = sorted[low].index(), b = sorted[high].index();
                return Optional.of(new Pair(Math.min(a, b), Math.max(a, b)));
            }
        }
        return Optional.empty();
    }
}
```
