[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 1019. Next Greater Node In Linked List

Medium. Every node wants the value of the first later node that is strictly larger than it, or zero if there is none. The chain holds up to ten thousand nodes with values up to a billion, so a scan of every later node for every node is a hundred million comparisons at the limit and is not the answer the question is asking for.

## The examples

- Two, one, five answers five, five, zero: the two and the one are both answered by the five, and the five has nothing after it.
- Two, seven, four, three, five answers seven, zero, five, five, zero.

## The solution

Read the chain into values first, because the answer is indexed by position and a chain has no index. Then walk the values once with a stack of positions that are still waiting: while the stack's top holds a value smaller than the current one, that position is answered by the current value and leaves the stack; then the current position waits.

![Diagram: Next greater node](../diagrams/mg-solution-1019.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the chain into values"]
 A --> B["Keep a stack of waiting positions"]
 B --> C["A larger value answers them"]
 C --> D["Unanswered positions stay zero"]
```

</details>

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] nextLargerNodes(ListNode head) {
        int size = 0;
        for (ListNode node = head; node != null; node = node.next) {
            size++;
        }
        int[] values = new int[size];
        int at = 0;
        for (ListNode node = head; node != null; node = node.next) {
            values[at++] = node.val;
        }
        int[] answer = new int[size];
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            while (!waiting.isEmpty() && values[waiting.peek()] < values[i]) {
                answer[waiting.pop()] = values[i];
            }
            waiting.push(i);
        }
        return answer;
    }
}
```

## What it costs

Two passes of the chain to size and read it, then one pass over the values, so time is linear. The stack holds at most one position per node, so space is linear. A stack of nodes instead of positions would be the same algorithm and would not need the first sizing pass; the array is kept because the answer is an array anyway.

## How it relates to the row

This is the row's walking half with the writing half removed: one cursor moves forward once, and nothing it passes is changed. The merge adds the writes, and the discipline that keeps this problem correct, advance once per node and never skip, is the same discipline the merge needs.

## Three hints

<details>
<summary>Hint one</summary>

The answer is indexed by position, and a chain has no index, so something has to remember positions.

</details>

<details>
<summary>Hint two</summary>

A value answers every earlier value that is smaller than it and still waiting, and those are exactly the ones on top of a stack.

</details>

<details>
<summary>Hint three</summary>

A position that never leaves the stack answers zero, which is what an untouched array already holds.

</details>
