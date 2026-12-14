# Last Stone Weight with a Max Frontier

![Diagram: stone-reduction](../07-sorting-algorithms/diagrams/stone-reduction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Weights: 2, 7, 4, 1, 8, 1"] --> B["Remove 8 and 7; insert 1"]
 B --> C["Remove 4 and 2; insert 2"]
 C --> D["Remove 2 and 1; insert 1"]
 D --> E["Remove 1 and 1; one 1 remains"]
```

</details>

[LeetCode 1046: Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) is Easy and free. Its Java entry point is `public int lastStoneWeight(int[] stones)`. Live constraints are 1 <= length <= 30 and 1 <= weight <= 1000. The input is preserved. The local adapter also handles an empty array by returning 0, and rejects nonpositive weights; native inputs are always positive and nonempty.

## Recognition, baseline and invariant

The heaviest pair must be found again after each difference is inserted. Repeatedly sort a list, remove the two end values and append their positive difference. That direct simulation is easy to verify but can spend O(n squared log n) time across O(n) full sorts. A max heap avoids reordering values that are not currently needed.

The queue multiset equals the remaining stones before every round. Removing two maxima selects exactly the required pair. If they match, both disappear; otherwise their positive difference represents the only survivor of the smash. Reinsert it. The multiset invariant is restored, and queue size drops by at least one. At termination, empty means 0 and singleton means its only weight.

## Original native-compatible implementation

```java
class Solution {
    public int lastStoneWeight(int[] stones) {
        java.util.Objects.requireNonNull(stones);
        java.util.PriorityQueue<Integer> q = new java.util.PriorityQueue<>(java.util.Comparator.reverseOrder());
        for (int s : stones) {
            if (s <= 0) throw new IllegalArgumentException("positive stones required");
            q.offer(s);
        }
        while (q.size() > 1) {
            int big = q.remove(), small = q.remove();
            if (big != small) q.offer(big - small);
        }
        return q.isEmpty() ? 0 : q.remove();
    }
}
```

The heap uses `Comparator.reverseOrder`, not negated weights. Subtract smaller from larger only after selecting positive ordered weights, so the native range is safe. A priority queue copies the values through insertion; it does not rearrange the input array. Ties can be removed in any identity order because equal weight stones are interchangeable here.

## Dry run and official examples

`[2,7,4,1,8,1]` removes 8 and 7, then 4 and 2, then 2 and 1, then 1 and 1. The single remaining 1 is returned. Input `[1]` performs no smash and returns 1. `[5,5]` returns 0; reinserting a zero would violate the intended set representation.

## Cost, alternatives and checks

Each insertion/removal costs O(log(n+1)) heap work. Initial repeated offers and O(n) rounds give O(n log(n+1)) time and O(n) storage. A custom bottom-up constructor could make initialization linear without changing the total upper bound. A fixed weight-count bucket approach can exploit the small native range, but ties the code to that value limit.

`HeapPracticeTest` compares 10000 seeded legal arrays with an independent full-sorting simulation, preserves source bytes and checks both official examples. The standalone harness repeats that logic against the exact judge file. No online acceptance claim is made.

A heap is useful because insertions and removals interleave. Sorting once and walking backward fails when a newly produced difference belongs above values not yet consumed. See [root extraction](../patterns/shrinking-root-extraction.md), [bounded selection](bounded-selection-215.md) and the [practice set](../problem-sets/heap-frontier-practice.md).

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
