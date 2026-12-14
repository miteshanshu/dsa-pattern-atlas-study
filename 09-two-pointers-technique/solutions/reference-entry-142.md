# 142, recover the original entry without changing a link

[Chapter](../README.md) | [Repository](../../README.md)

## Contract before the reset

[142 Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) is currently Medium. Return a ListNode reference, not its value or its index. If no cycle exists, return null. Do not modify the list. pos describes a test connection and is not passed to detectCycle.

A first-visit identity map gives the entry as the first repeated object, taking expected linear time and linear extra space. Floyd keeps constant auxiliary space, but its first collision is not necessarily the requested entry. The [collision proof](../patterns/collision-congruence.md) derives the required second phase rather than relying on a memorized reset.

## Why the second phase returns exactly the entry

With both references initially at head, let d be the number of completed rounds at the moved collision. Slow travelled d and fast 2 d, so d is divisible by lambda. If the tail has mu edges, the meeting offset is(d-mu) modulo lambda.

A fresh reference from head reaches entry after mu hops. The collision reference, also advanced mu times, reaches offset d modulo lambda, which is zero. Before then the fresh reference is on the tail, so it cannot equal a loop node. Their first equality is therefore the original entry object.

For mu=0 they are equal immediately after reset. A self-loop at head therefore needs no second-phase move. Both references at collision are interchangeable; either can remain as the loop reference.

## Complete ordinary Java implementation

The [native source](../native/linked-entry-142/Solution.java) uses the platform-provided ListNode. Its [adapter](../src/main/java/atlas/twopointers/adapters/entry142/Entry142.java) changes only package and outer class. A separate compilation fixture provides the ordinary node constructor and next field.

```java
public class Solution {
  public ListNode detectCycle(ListNode head) {
    ListNode runner = head;
    ListNode scout = head;
    while (scout != null && scout.next != null) {
      runner = runner.next;
      scout = scout.next.next;
      if (runner == scout) {
        ListNode fromHead = head;
        while (fromHead != runner) {
          fromHead = fromHead.next;
          runner = runner.next;
        }
        return fromHead;
      }
    }
    return null;
  }
}
```

## Trace identity rather than just values

For the current[3,2,0,-4] example with tail linked to index 1, the collision is node D at index 3. Reset fromHead to A while runner stays D. One joint move reaches B/B, so return the same B object at index 1. Returning a new ListNode(2) would be wrong even though its value matches.

For[1,2] linked to index 0, detection meets at A. The reset pair is already A/A, so return A. For the single terminal node, detection finds no moved collision and returns null. The [worked ledger](../worked-examples/identity-cycle-ledger.md) adds a longer tail and equal-payload nodes to separate every role.

## Costs and common failures

The collision phase is O(mu+lambda), reset is O(mu), and auxiliary storage stays O(1). No recursive stack, map or cloned node is used. The input remains unchanged. A null guard must check scout before scout.next. Do not compare values, treat initial equality as a collision, or reset one pointer after an unproven altered speed/initial phase.

The [tests](../src/test/java/atlas/twopointers/SuccessorCyclePracticeTest.java) cover the current examples. Independent native oracles check original reference identity and all links. The checked core also compares every split through length 100 and large shapes against an identity-map baseline. These local checks do not claim an online verdict.

For an all-component maximum, use the [2360 extension](current-walk-cycle-2360.md), whose memory and scope differ. The [practice route](../problem-sets/cycle-identity-practice.md) and [main note](../notes/16-linked-list-cycle-detection.md) connect the variants without counting later source rows complete.

![Diagram: reference entry 142](../diagrams/reference-entry-142.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Confirmed collision D<br/>head A, entry B"] --> B["Reset ONE reference<br/>A / D"]
 B --> C["Move both once<br/>B / B"]
 C --> D["Return original B reference<br/>do not allocate a replacement"]
```

</details>

[Editable diagram](../diagrams/reference-entry-142.mmd) | [SVG](../diagrams/reference-entry-142.svg)
