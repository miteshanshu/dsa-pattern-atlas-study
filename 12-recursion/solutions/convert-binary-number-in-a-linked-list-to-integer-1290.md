# Solution: Convert Binary Number in a Linked List to Integer (1290)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1290](../diagrams/tail-recursion-solution-1290.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the head with value 0"] --> B
 B["End of list: return the value"] --> C
 C["Double the value, add the bit"] --> D
 D["Call on the next node"]
```

</details>

## Problem and contract

[Problem 1290](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/) gives the head of a singly linked list of 0 and 1 bits, most significant bit first, and asks for the decimal value. Official examples: `1 0 1` gives 5 and `0` gives 0. Official constraints: the list is not empty, it has at most 30 nodes, and each value is 0 or 1.

## Approach

A call is given a node and the value of the bits before it. At the end of the list it returns that value. Otherwise it doubles the value, adds the bit of its node and returns the call for the next node. The recursive call is the last action, so this is a true tail call. The proof is the induction of the lesson: the call returns the value so far, shifted left once for each bit that is left, plus those bits read in base 2. Java keeps every frame, so the depth is the length of the list plus one, at most 31.

## Native code

```java
/** Standalone solution: a call is given a node and the value of the bits before it. It doubles that value and adds its bit, then calls on the next node. At the end of the list the value is the answer. */
public final class BinaryListValue {
    /** A singly linked list node. */
    public static final class ListNode {
        public int val;
        public ListNode next;
        public ListNode(int val) { this.val = val; }
    }

    public int getDecimalValue(ListNode head) {
        return go(head, 0);
    }

    private int go(ListNode node, int acc) {
        if (node == null) return acc;
        return go(node.next, acc * 2 + node.val);
    }
}
```

## Complexity

Time O(n) for `n` nodes. Space O(n) for the calls, at most 31 by the official limits.

## What was tested

The official examples above, a single bit 1, a list of 30 ones that gives 1073741823, and 800 random lists of 1 to 30 bits against reading the text of the bits in base 2, in the module tests, plus 6000 random lists from a separate harness (seed 1055) against BigInteger. No online verdict is claimed.

## Mistakes to avoid

- Starting the value at 1.
- Adding the bit first and doubling after, which shifts the whole value by one place.
- Reading the least significant bit first.
- Returning 0 at the end of the list and not the value so far.
- Using a loop variable that is shared by two calls.
