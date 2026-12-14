# Frequency Map + Shrinking Window

[Sliding Window](../10-sliding-window/README.md) | [Repository root](../README.md)

## Recognition and preconditions

I use this mapping when a contiguous range has an upper bound on the number of different values. Repetition spends no extra type slot. Removing a prefix cannot increase support. Once a start contains too many types, extending its right end cannot make it valid. Those two facts let left move forward without losing a future optimum.

Equality must agree on insertion and expiry. This implementation compares full int tokens. A frequency map, rather than a set, tells me whether an expired occurrence was the last copy. The exact source occurrence is [10.09](../10-sliding-window/notes/09-longest-substring-with-at-most-k-distinct.md). The [earlier uniqueness mapping](hashset-hashmap-variable-window.md) forbids repeated copies, a different predicate.

## Derive the implementation

Start with the [maintained per-start reference](../10-sliding-window/patterns/distinct-budget-baseline.md). Each start extends until its first invalid end. This is correct but recounts overlapping suffixes. Instead, keep the end moving and subtract only the expired copies. Add the incoming count, then expire left positions until map size fits K. Remove a key only when its count reaches zero.

## Template implementation

This is the unchanged scan method from the [complete tested core](../10-sliding-window/src/main/java/atlas/window/DistinctBudgetWindow.java). Its Range, Step and Scan records are in that class. The [standalone AtMostDistinct](../10-sliding-window/native/distinct-budget-template/AtMostDistinct.java) compiles independently with the same implementation after package and class renaming. Public entry points reject null and negative K before calling this method.

```java
    private static Scan scan(int[] a, int k, int cap) {
        Map<Integer,Integer> counts = new HashMap<>();
        List<Step> steps = new ArrayList<>();
        int left = 0;
        Range best = new Range(0, 0);
        long total = 0;
        for (int right = 0; right < a.length; right++) {
            int before = left;
            counts.put(a[right], counts.getOrDefault(a[right], 0) + 1);
            while (counts.size() > k) {
                int old = a[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            int length = right - left + 1;
            if (length > best.length()) best = new Range(left, right + 1);
            total += length;
            if (steps.size() < cap) steps.add(new Step(right, a[right], before,
                    left, counts.size(), best, total));
        }
        return new Scan(best, total, List.copyOf(steps));
    }
```

## Invariant and correctness

The map describes exactly the positive counts in the current live range. Each repair removes one actual occurrence. A discarded start was invalid when discarded, and extension cannot remove its excess types. The first valid left is therefore the earliest valid start for this right endpoint. Its suffix is the longest valid interval ending here. Compare all such suffixes and update only for strictly longer length to keep the earliest tie.

Every later start through right is also valid, since taking a subrange cannot add a type. Every earlier start is invalid. Exactly right-left+1 nonempty valid suffixes end here. Add that number to a long total. This counting proof needs a genuinely valid settled suffix. It does not apply to a length-only variant that may retain an invalid window.

## Dry run and failure contrast

For [1, 1, 2] and K 1, the incoming 2 makes two types. Expiring the first 1 leaves another 1, so the map still has two keys. Expire the second 1 too. Left becomes 2, and [2, 3) is the valid suffix. The earlier best [0, 2) stays unchanged. One expiry would leave [1, 2], which is not a valid witness. The [full eight-read ledger](../10-sliding-window/worked-examples/distinct-budget-ledger.md) includes cumulative counts and actual Java output.

## Costs and edge cases

Each position enters once and expires at most once. Expected constant hash operations give O(n) time. Transient occupancy is at most min (n, K+1) keys, with at most K after repair. This is a mathematical bound, not an instruction to compute K+1 in int arithmetic. At K 0, the loop removes the incoming value and settles at the empty suffix. No special infinite-loop exception is needed.

The range result uses constant extra space beyond the map. The [contract](../10-sliding-window/patterns/distinct-budget-contract.md) separately accounts for cloned trace input, retained immutable events and Unicode scalar projection arrays. Text offsets are original UTF-16 offsets, not grapheme positions. Null, negative K and malformed surrogate input are rejected. Empty input and K 0 choose [0, 0). A count can exceed int, so countAtMost returns long.

## Alternatives and when not to use this pattern

The [binary feasibility comparison](../10-sliding-window/patterns/distinct-budget-feasibility.md) is correct but costs expected O(n log (n+1)) time and can retain O(n) keys. The [state comparison](../10-sliding-window/comparisons/distinct-budget-state-contracts.md) separates valid witnesses from length-only state. Exactly K is not closed under removal. Signed sum constraints do not inherit the same discard proof. Per-value frequency caps track a different violation condition.

## Practice and revision

Use the [practice route](../10-sliding-window/problem-sets/distinct-budget-practice.md) before reading the separate original 904, 2958 and 992 solutions. The two-pass 992 alternate does not complete later source row 10.10. Explain why a set loses necessary multiplicity, why erasing zero is required, why one expiry can fail and why the settled suffix contributes its length to the count. Distinguish live key occupancy from trace and text-projection costs.

## Visual explanation

![Diagram: frequency repair](../10-sliding-window/diagrams/frequency-map-shrinking-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Contiguous range with type budget] --> B[Count positive copies per type]
 B --> C[Add one incoming occurrence]
 C --> D[While support exceeds K expire left]
 D --> E[Erase a key only at zero copies]
 E --> F[Repeat repair until support fits]
 F --> G[First valid left is earliest valid left]
 G --> H[Update best and count valid suffixes]
```

</details>

[Editable diagram source](../10-sliding-window/diagrams/frequency-map-shrinking-window.mmd).
