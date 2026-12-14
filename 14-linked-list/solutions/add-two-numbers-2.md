[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2. Add Two Numbers

Medium. Two chains hold the digits of two non-negative integers, least significant digit first, and the answer is the chain of digits of their sum. Each chain holds between one and a hundred nodes, each digit is between zero and nine, and neither number has a leading zero.

## The examples

- Two, four, three and five, six, four answer seven, zero, eight, because three hundred and forty two plus four hundred and sixty five is eight hundred and seven.
- Zero and zero answer zero.

## The solution

One call takes the two current digits and the carry it was handed. If both chains have run out and the carry is nothing, the call answers nothing, which ends the recursion. Otherwise it adds the two digits and the carry, makes a node of the last digit of that sum, recurses on the next pair with the carry of the sum, and hangs the answer on the node before returning it.

The recursion is the natural form here because the carry travels from the first digit to the last, which is the direction the unwind already goes. Nothing has to be reversed first, and the answer is built from the front of the chain backwards, which is why the built node is the one the caller sees first.

![Diagram: Add two numbers](../diagrams/rec-solution-2.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add the two digits"]
 A --> B["Recurse on the next pair"]
 B --> C["Build the node on the way back"]
 C --> D["The carry travels upward"]
 D --> E["A last carry adds a node"]
```

</details>

## What it costs

One call per digit plus one, so the longer of the two chains plus one, and one new node per digit of the answer. The stack is as deep as the longer chain, which is the one thing to watch on a very long input.

## How it relates to the row

This is the row's unwind used to carry a value back up: the frame cannot make its node until the frame below has answered, which is the same dependency the reversal has.

## Three hints

<details><summary>Hint 1</summary>

The digits line up from the first node, so the two chains can be walked together. Ask what has to be carried from one pair of digits to the next.

</details>

<details><summary>Hint 2</summary>

A chain can run out before the other one does, and the carry can outlive both. Ask what the base case has to check besides the two chains.

</details>

<details><summary>Hint 3</summary>

The node the call builds has to point at the answer of the next call. Ask why that makes the node the last thing each frame makes rather than the first.

</details>

## The accepted source

The class is kept in the chapter at native/add-two-numbers/AddTwo.java, and the judge adapter is judge/add-two-numbers/Solution.java.

```java
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        return add(l1, l2, 0);
    }

    private ListNode add(ListNode a, ListNode b, int carry) {
        if (a == null && b == null && carry == 0) {
            return null;
        }
        int sum = carry + (a == null ? 0 : a.val) + (b == null ? 0 : b.val);
        ListNode node = new ListNode(sum % 10);
        node.next = add(a == null ? null : a.next, b == null ? null : b.next, sum / 10);
        return node;
    }
}
```
