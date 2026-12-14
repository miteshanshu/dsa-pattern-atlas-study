# 876, return the actual upper-middle node

[Chapter](../README.md) | [Repository](../../README.md)

## Contract and baseline

[Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) is Easy. Given 1..100 nodes with values 1..100, return the middle node, choosing the second when two exist. Output [3,4,5] for input [1,2,3,4,5] displays the suffix beginning at the returned node. It does not ask for a new suffix or an integer value.

Count n, then walk floor(n/2) edges from head. This baseline is O(n) time/O(1) space and provides a simple correctness oracle. Double speed removes the explicit length count from the positional search, not an asymptotic factor.

## Why this guard returns upper

After r rounds, one is at index r and two at 2r or null. For 2m nodes, m rounds leave two=null and one at index m. For 2m+1, m rounds leave two on the tail and one at index m. Both are the official target. The guard checks two before reading two.next. The final assignment may safely make two null. No special even-length correction is needed.

For [1,2,3,4,5,6], indices progress (0,0),(1,2),(2,4),(3,null), so node 4 is returned. With two nodes, one round returns the second. With one node, no round is needed. Equal values have no effect on positions.

## Complete ordinary Java implementation

The judge supplies ListNode. The [native source](../native/middle-position-876/Solution.java) is complete for its starter and writes no links or values. Its [adapter](../src/main/java/atlas/twopointers/adapters/p876/Middle876.java) changes only package and outer class; the separate test fixture models judge-owned nodes.

```java
class Solution {
  public ListNode middleNode(ListNode head) {
    ListNode one = head, two = head;
    while (two != null && two.next != null) {
      one = one.next;
      two = two.next.next;
    }
    return one;
  }
}
```

## Cost, preconditions and checks

O(n) time follows from monotone forward progress; O(1) extra space comes from two references and no recursion. The official finite list is trusted; no cycle validation pass is hidden in this native. It naturally returns null on empty input, although official inputs are nonempty. The wider [checked core](../src/main/java/atlas/twopointers/MidpointQuery.java) supports both conventions and explicitly rejects cycles.

[Tests](../src/test/java/atlas/twopointers/MidpointPracticeTest.java) assert target identity and every original link for lengths 1..100, including both official examples. Local execution is not an online verdict. Return the node rather than copying values, and do not call this a numeric median. See the [main lesson](../notes/17-find-middle-of-linked-list.md) for the parity proof and diagnostics costs.

![Diagram: middle position 876](../diagrams/middle-position-876.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Indices 0 1 2 3 4 5"] --> B["Both start 0<br/>slow one, fast two"]
 B --> C["Pairs (0,0), (1,2)<br/>(2,4), (3,null)"]
 C --> D["Return node index 3<br/>upper middle<br/>same original identity"]
```

</details>

[Editable diagram](../diagrams/middle-position-876.mmd) | [SVG](../diagrams/middle-position-876.svg)
