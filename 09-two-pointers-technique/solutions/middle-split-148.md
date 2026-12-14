# 148, split after lower middle so recursion actually shrinks

[Chapter](../README.md) | [Repository](../../README.md)

## Official contract and baseline

[Sort List](https://leetcode.com/problems/sort-list/) is Medium. Sort ascending for 0..50000 nodes with values -100000..100000. The follow-up asks O(n log n) time and O(1) extra space. This top-down application teaches midpoint splitting and uses O(log n) recursive stack. It does not satisfy that space follow-up or complete a later full sorting source row.

An insertion-sort baseline walks the growing sorted prefix to place each next node. It preserves node identities with O(1) pointers but can compare O(n²) pairs. Copying references and using an array sort gives O(n log n) comparisons with O(n) storage. A lower-middle split enables balanced recursive merging without a full reference array.

## Progress proof before merge proof

For zero or one node, return directly. Otherwise start twice=head.next. The lower runner stops at floor((n-1)/2). Save right=lower.next, then clear lower.next. Left length ceil(n/2), right floor(n/2): both positive and smaller than n. For n=2 the split is 1+1. Starting twice=head and cutting after upper instead can leave that two-node left side unchanged, causing unbounded recursion.

After each recursive result is sorted, merge selects the smaller front. Choosing left on equality preserves original cross-half order for duplicate values. Each selected node is appended once, and the remaining sorted tail can be attached directly. The result contains exactly the original nodes and unchanged values; only links are rearranged. A sentinel is temporary, never part of the returned chain.

## Dry run

For [4,2,1,3], lower is value 2. Cut into [4,2] and[1,3]. These split into singleton pairs and merge to [2,4] and[1,3]. Final choices are 1,2,3, then append 4. For [-1,5,3,4,0], the left half has three nodes and the right two, not the reverse. Both shrink. Empty input returns null and needs no split.

## Complete ordinary Java implementation

The judge supplies ListNode. The [native source](../native/middle-split-148/Solution.java) recursively splits but merges iteratively. Its separate tested adapter only changes package and outer class.

```java
class Solution {
  public ListNode sortList(ListNode head) {
    if (head == null || head.next == null) return head;
    ListNode lower = head, twice = head.next;
    while (twice != null && twice.next != null) {
      lower = lower.next;
      twice = twice.next.next;
    }
    ListNode right = lower.next;
    lower.next = null;
    return merge(sortList(head), sortList(right));
  }
  private ListNode merge(ListNode left, ListNode right) {
    ListNode dummy = new ListNode(0), tail = dummy;
    while (left != null && right != null) {
      if (left.val <= right.val) {
        tail.next = left;
        left = left.next;
      } else {
        tail.next = right;
        right = right.next;
      }
      tail = tail.next;
    }
    tail.next = left != null ? left : right;
    return dummy.next;
  }
}
```

## Cost and limits

At each recursion level, splitting and merging together scan O(n) nodes; balanced halves give O(log n) levels. Total O(n log n) time. Stack depth is O(log n), while merge uses constant live pointers. There is one new sentinel per non-base merge, O(n) total allocations across the execution, but only O(log n) peak reachable auxiliary storage including pending frames. Total allocation is not the same measure as peak live space. Garbage collection timing is not guaranteed by that abstract bound.

Bottom-up iterative merge sort can address the constant-extra-space follow-up, but is not implemented here. Do not relabel this recursion O(1) simply because no array is copied. The native trusts a finite stable list and needs exclusive access while cutting/relinking.

[Tests](../src/test/java/atlas/twopointers/MidpointPracticeTest.java) check all official examples, every ternary value array through length 8, seeded larger arrays, 50000 nodes and exact stable node-reference order. The independent native oracle uses reference sorting, preserves payloads and checks null termination. No online verdict is claimed. Read the [pattern](../patterns/parity-anchored-middle.md) for lower-middle proof and the [comparison](../comparisons/middle-query-splice-or-split.md) for mutation boundaries.

![Diagram: middle split 148](../diagrams/middle-split-148.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["4 2 1 3<br/>lower = second node"] --> B["Save right, then cut<br/>left 4 2<br/>right 1 3"]
 B --> C["Sort both smaller halves<br/>left 2 4<br/>right 1 3"]
 C --> D["Stable merge<br/>choose 1,2,3; append 4"]
 D --> E["Two-node check: split 1+1<br/>O(log n) stack, not O(1)"]
```

</details>

[Editable diagram](../diagrams/middle-split-148.mmd) | [SVG](../diagrams/middle-split-148.svg)
