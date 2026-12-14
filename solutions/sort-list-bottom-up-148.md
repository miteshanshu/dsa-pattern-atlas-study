# Stable Bottom-Up Sort List, 148

![Diagram: sort-list-bottom-up-148](../07-sorting-algorithms/diagrams/sort-list-bottom-up-148.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Original nodes: 4 to 2 to 1 to 3"]
    N1["Width 1: detach two singleton runs"]
    N2["Relink sorted runs: 2,4 and 1,3"]
    N3["Width 2: stable merge original nodes"]
    N4["Return original node 1 as new head"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

The [official Medium task](https://leetcode.com/problems/sort-list/) asks for an ascending linked list. There are 0 through 50000 nodes, with values from -100000 through 100000. Its follow-up asks for O(n log n) time and O(1) extra memory. That selects an iterative linked merge here, not recursive splitting or an auxiliary value array.

[Merge Sort practice](../problem-sets/merge-sort-practice.md) · [Scheduling comparison](../comparisons/merge-schedules-space-and-stability.md) · [Exact native class](../07-sorting-algorithms/judge/sort-list-bottom-up-148/Solution.java)

## Start with simpler but weaker alternatives

Copying values into an array, sorting them and rebuilding a list can produce ordered values, but costs linear extra storage and may replace node identities. Recursively splitting a list avoids the array, yet still retains logarithmic call frames. Both miss the strongest memory follow-up.

The iterative schedule starts with runs of one existing node, then combines consecutive runs of widths at most two, four and so on. A cut detaches at most width nodes by terminating that run's last next link. Two detached runs can then be merged using only references to their heads and the output tail.

## Keep the pass invariant precise

Before a pass of width w, every consecutive run produced by the previous schedule has at most w nodes and is sorted. Detach the next left and right runs. Save the head after the right run before rewiring either. Merge the two sorted runs after previous, then reconnect that merged tail to the saved remainder.

Choosing the smaller head is safe by the two-frontier invariant. Choose left on equal values to preserve original equal-node order. When one run ends, attach the other and walk its remaining tail. Each node participates in bounded traversal work per pass: cutting, comparing or draining, and finding the attached tail. A tail walk is not a repeated whole-prefix scan.

At the next pass, runs of length at most 2w are sorted. Once width reaches n, one sorted run covers the list. The original null or singleton head requires no merge pass. Long widths keep doubling safe before conversion under the native node bound.

## Complete original Java 17 class

The judge supplies ListNode with int val and next. This class does not include a second competing node definition.

```java
class Solution {
    public ListNode sortList(ListNode head) {
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) n++;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        for (long width = 1; width < n; width *= 2) {
            ListNode previous = dummy, current = dummy.next;
            while (current != null) {
                ListNode left = current;
                ListNode right = cut(left, (int) width);
                current = cut(right, (int) width);
                while (left != null && right != null) {
                    if (left.val <= right.val) {
                        previous.next = left; left = left.next;
                    } else {
                        previous.next = right; right = right.next;
                    }
                    previous = previous.next;
                }
                previous.next = left != null ? left : right;
                while (previous.next != null) previous = previous.next;
                previous.next = current;
            }
        }
        return dummy.next;
    }
    private ListNode cut(ListNode start, int length) {
        if (start == null) return null;
        for (int i = 1; i < length && start.next != null; i++) start = start.next;
        ListNode next = start.next;
        start.next = null;
        return next;
    }
}
```

The function mutates next links and can return a different head. It preserves every original node and value, not the old edge topology. The input contract is an ordinary terminating singly linked list. A cycle detector is not added to the native function or claimed to be part of the problem.

## Trace [4,2,1,3]

The width-one pass merges [4] with [2] to give [2,4], then [1] with [3] to give [1,3]. Reconnect those runs. The width-two pass detaches them, selects 1, then 2, then 3, then drains 4. The resulting head is the original value-1 node.

For [-1,5,3,4,0], an incomplete final run is valid on early passes. The output is [-1,0,3,4,5]. Null input returns null. Equal records across two runs always select the left record first, so repeated values keep their original identity order.

## Cost and local checks

There are logarithmically many width passes. Each pass does O(n) pointer work, including cutting and tail scans. Total time is O(n log n). One dummy node and a fixed number of pointers give O(1) extra space. There is no recursive stack, retained node collection or new output list in the submitted class. The much larger test oracle is separate from that native storage bound.

The exact standalone passed 32528 local cases: all ternary lists through length nine, 3000 seeded native-domain lists, official nonempty examples, null via the generated cases, and 50000-node reverse and all-equal boundaries. The independent stable object-array oracle compares every returned node identity, preserved value and final null termination. This catches lost nodes, repeated nodes, new replacement nodes, cycles and unstable equal-value order. No online acceptance is claimed.

Do not lose current while cutting, leave the old run tail linked into its neighbor, or repeatedly scan from the global head to find the output tail. For revision, show what previous, current, left and right own after every detached merge.


[Repository root](../README.md) | [Sorting chapter](../07-sorting-algorithms/README.md)
