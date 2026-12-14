# First-occurrence dominance

[Hashing](../README.md) | [Repository](../../README.md) | Source coverage

![Diagram: First-occurrence dominance](../diagrams/first-occurrence-dominance.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Equal prefix key at starts a and b<br/>Assume a is earlier than b"] --> B["Fix any future end r<br/>Both starts satisfy the same key"]
 B --> C["Length from a is r minus a<br/>Length from b is r minus b"]
 C --> D["Earlier a always gives more length<br/>Keep a and discard later b"]
```

</details>

## Central idea and recognition

When every future candidate score is end minus start, smaller starts dominate larger starts with the same key. Keep the smallest start once. This is a lossless compression for the maximum-length objective, not a general permission to discard duplicates.

Look for a contiguous range, an exact state relation and maximum distance. Derive the key before choosing a map. For signed sum k, the needed key is currentPrefix-k. For balanced binary counts, transform zero to-1 and one to+1, then seek the same balance. For digit parity, the eligible keys form eleven nearby masks rather than one integer sum.

## Preconditions and proof

The compatibility of an earlier boundary must depend only on its key, not some hidden property of its position. The score must prefer earlier starts for a fixed future end. If a later occurrence with key q is eligible but the earlier one is not, the dominance proof fails. Range length limits and moving eligibility windows are examples that require a different structure or removal policy.

Suppose a<b and both earlier boundaries have key q. At a future end r, their lengths are r-a and r-b. Since a<b, r-a>r-b. Retaining a never loses a better length. The proof compares alternatives directly; it does not claim they happen in sequence.

Before each read, keep the earliest boundary for each eligible key and the best answer across previous ends. Query eligible keys, compare lengths, then insert the current state only when new. Each read advances the end, so the scan terminates. The sum-specific [template](../../patterns/earliest-prefix-boundary.md) is preserved from the earlier Arrays row; its full compiled owner is linked there.

## Template implementation

The complete compiled owner is [LongestTargetRanges](../../04-arrays/src/main/java/atlas/arrays/LongestTargetRanges.java). Range, better, Map, HashMap and Objects are class dependencies. This method is not a standalone judge class.

```java
  public static Range byEarliestPrefix(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    Range best = new Range(0, 0);
    // Every int-array subarray sum lies in this bound. It also makes subtraction safe.
    long minimum = (long) values.length * Integer.MIN_VALUE;
    long maximum = (long) values.length * Integer.MAX_VALUE;
    if (target < minimum || target > maximum) return best;
    Map<Long, Integer> earliest = new HashMap<>();
    earliest.put(0L, 0);
    long prefix = 0;
    for (int i = 0; i < values.length; i++) {
      prefix += values[i];
      Integer start = earliest.get(prefix - target);
      if (start != null) best = better(best, start, i + 1);
      // Boundary indices, not element indices. A later equal prefix cannot improve length.
      earliest.putIfAbsent(prefix, i + 1);
    }
    return best;
  }
```

## Worked example

On [2,-2, 2, 0], k 2, boundary prefixes are 0, 2, 0, 2, 2. At end 3, the needed key is 0. First [0]=0 gives length 3; replacing it with 2 would give only 1. At end 4, the same first key yields length 4. The current prefix 2 also repeats, but retaining boundary 1 keeps the widest future opportunity for that key.

This yields one range [0, 4), not the count 5 supplied by the frequency contract. It does not need lists of every earlier boundary. If the output were every matching interval, one representative would be insufficient.

## Cost, variants and failures

The general sum map has expected O(n) scan time and O(n) keys under suitable hash dispersion. A finite proved state range can permit a direct-address table. The ten-digit parity exercise uses 1024 slots. That does not mean arbitrary long sums can safely index an array.

Earliest suits longest length. Latest may suit shortest exact equality if queried before updating. Frequency suits count. Membership suits existence. A minimum earlier prefix suits maximum sum and is not an equality-key query. An at-least sum contract may need an ordered structure or a monotonic deque, not this map alone.

For generalized long targets, retain the compiled template's target guard. Boundaries use 0 through n; do not initialize 0 at-1 and then use boundary subtraction. Null input is rejected, empty returns no nonempty range, and input remains unchanged.

## Practice, mistakes and revision

Use [Contiguous Array](../../problem-sets/contiguous-array.md) to derive a transformed zero key. Use [the parity extension](../solutions/longest-awesome-1542.md) to separate compatible states from the metadata stored for each. [Pivot Index](../../problem-sets/find-pivot-index.md) is a simpler boundary exercise, not an earliest-map problem.

Common mistakes are replacing first occurrences, storing a frequency as if it were an index, choosing a state range without proving it, and applying a window to signed values. To revise, prove dominance for two equal-key starts and one arbitrary future end. Then name a contract where that proof no longer applies.

[Main note](../notes/08-longest-subarray-with-sum-k.md) | [Comparison](../comparisons/prefix-first-last-and-frequency.md) | [Ledger](../worked-examples/earliest-prefix-ledger.md)
