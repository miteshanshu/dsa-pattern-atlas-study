# 2095, keep the predecessor before removing the upper middle

[Chapter](../README.md) | [Repository](../../README.md)

## Contract and baseline

[Delete the Middle Node of a Linked List](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/) is Medium. Delete zero-based index floor(n/2) and return the modified head. Official n is 1..100000 and values 1..100000. For even n, the target is upper. A one-node list becomes empty.

A baseline counts n, walks to target-1 when it exists and splices the target. It takes O(n) time/O(1) space. Keeping a reference array also works but costs O(n) storage. The optimized positional pass discovers the target and its predecessor together without an explicit length count.

## Invariant and splice

With both runners at head, after r rounds one is at r and two is 2r or null. Before each slow move, save the old one as before. Once at least one round runs, before is exactly the predecessor of one. For any n>=2, a round occurs, so before is available when the loop ends. The singleton guard handles the only official input where it would remain null.

For [1,3,4,7,1,2,6], slow finishes at index 3/value 7 and before at index 2/value 4. Link before to the following node/value 1, then clear the removed node's next. Survivors are [1,3,4,1,2,6] with original identities. For [1,2,3,4], remove 3 to get [1,2,4]. For [2,1], remove the second node to get [2].

## Complete ordinary Java implementation

The judge supplies ListNode. This [native source](../native/middle-splice-2095/Solution.java) changes links, not payloads. Explicit detachment is our ownership choice and is stronger than merely bypassing the removed node. External aliases can observe it.

```java
class Solution {
  public ListNode deleteMiddle(ListNode head) {
    if (head.next == null) return null;
    ListNode before = null, one = head, two = head;
    while (two != null && two.next != null) {
      before = one;
      one = one.next;
      two = two.next.next;
    }
    before.next = one.next;
    one.next = null;
    return head;
  }
}
```

## Cost, edges and ownership

Time is O(n), extra space O(1). No recursion or reference array is allocated. Official nonempty finite input is trusted, so null or cyclic input is outside this native contract. Exclusive access is needed while links change. This is not a read-only call, even though it uses the same positional relation as 876.

[Tests](../src/test/java/atlas/twopointers/MidpointPracticeTest.java) verify every surviving reference, unchanged payloads and removed-node detachment for lengths 1..1000. Independent native execution checks the same model on seeded inputs. Reproduce the official examples above and check singleton/two-node cases. Local success implies no online verdict or personal solve history. The [comparison](../comparisons/middle-query-splice-or-split.md) explains why copying a successor value is a different operation.

![Diagram: middle splice 2095](../diagrams/middle-splice-2095.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1 3 4 7 1 2 6<br/>target index 3"] --> B["before = index 2/value 4<br/>middle = index 3/value 7"]
 B --> C["before.next = middle.next<br/>bypass target"]
 C --> D["middle.next = null<br/>survivors 1 3 4 1 2 6<br/>payloads unchanged"]
```

</details>

[Editable diagram](../diagrams/middle-splice-2095.mmd) | [SVG](../diagrams/middle-splice-2095.svg)
