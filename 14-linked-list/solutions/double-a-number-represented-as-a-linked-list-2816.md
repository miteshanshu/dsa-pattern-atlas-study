[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2816. Double a Number Represented as a Linked List

Medium. A chain holds the digits of a number, most significant first, and the answer is the chain of digits of twice that number. The chain holds at most ten thousand nodes, each digit is between zero and nine, and the number has no leading zeros unless it is zero itself.

## The examples

- One, eight, nine answers three, seven, eight, because a hundred and eighty nine doubled is three hundred and seventy eight.
- Nine, nine, nine answers one, nine, nine, eight, because nine hundred and ninety nine doubled is one thousand nine hundred and ninety eight, which is one digit longer.

## The solution

A carry travels from the least significant digit to the most, and the least significant digit is at the far end of the chain. The row's loop reverses the chain, so the walk starts at the units digit, and each node becomes its doubled value plus the carry, keeping the last digit and passing the rest on. The chain is then reversed back, and a carry left over becomes a new node in front of the head.

No value is ever larger than eighteen plus one, so a single pass is enough and nothing overflows. The chain grows by one node only when the first digit is five or more.

![Diagram: Reverse, double, reverse back](../diagrams/rev-solution-2816.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reverse the digits"]
 A --> B["Double with a carry"]
 B --> C["Reverse back"]
 C --> D["A carry left over grows the head"]
 D --> E["Answer is the chain"]
```

</details>

## What it costs

Three passes over the chain: one to reverse it, one to double the digits, one to reverse it back. A constant number of references, and at most one new node.

## How it relates to the row

This is the row's reversal used to reach the other end and then undone, which is the smallest useful form of the technique: a chain has no way to walk backwards, so the loop that turns it round is how a caller gets a walk that goes the other way.

## Three hints

<details><summary>Hint 1</summary>

A carry travels the opposite way from the digits as the chain holds them. Ask which end the chain would have to start at for one pass to work.

</details>

<details><summary>Hint 2</summary>

Each digit becomes its double plus the carry, and the new digit is the remainder of ten. Ask what the carry is and where it goes when the chain runs out.

</details>

<details><summary>Hint 3</summary>

The answer has to read most significant first again. Ask how many reversals the whole job needs, and what the extra node at the front means.

</details>

## The accepted source

The class is kept in the chapter at native/double-it/DoubleIt.java, and the judge adapter is judge/double-a-number-represented-as-a-linked-list/Solution.java.

```java
class Solution {
    public ListNode doubleIt(ListNode head) {
        ListNode reversed = reverse(head);
        int carry = 0;
        for (ListNode node = reversed; node != null; node = node.next) {
            int digit = node.val * 2 + carry;
            node.val = digit % 10;
            carry = digit / 10;
        }
        ListNode result = reverse(reversed);
        if (carry == 0) {
            return result;
        }
        ListNode grown = new ListNode(carry);
        grown.next = result;
        return grown;
    }

    private ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
}
```
