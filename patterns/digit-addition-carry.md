# Digit Addition and Carry

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/21-add-two-numbers.md) | [Root](../README.md)

## Central idea and why it works

Two numbers held as lists of digits are added the way a pencil adds them: one column at a time, from the least significant digit, with a single carry passed from each column to the next. The carry is the whole state, and the digit written is the remainder of the column's sum after the carry is taken out.

The technique is worth naming because the same shape answers every "add these digits" problem, whatever holds the digits and whatever base they are in. A chain, an array and a string differ in how the next digit is reached, not in the arithmetic, and the carry rule is written once.

![Diagram: The technique in one column](diagrams/digit-addition-carry.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two numbers, digit lists"]
 A --> B["One column at a time"]
 B --> C["Add digits and the carry"]
 C --> D["Write the ones digit"]
 D --> E["Carry the rest left"]
 E --> F["Carry out: one more digit"]
```

</details>

## Recognition and preconditions

Use this when two numbers arrive as digits rather than as numbers, and the answer has to be digits too.

- The digits must be reachable from the least significant end, or the route has to reverse first and reverse back.
- The base must be known: base ten carries tens, base two carries twos.
- Every column's sum must be built from the digits that exist plus the carry, with a missing digit read as zero.
- The loop must continue while a carry is left, not only while digits are left, or the answer loses its leading digit.
- Nothing in the inputs is written, so the inputs may be read-only.

## Template implementation

The template is the carry loop from the linked-list chapter. A dummy node in front of the answer removes the special case for the first node, the carry is a plain number, and the counters are kept apart from the logic.

```java
    public DigitNode byCarryLoop(DigitNode a, DigitNode b) {
        reset();
        passes = 1;
        DigitNode dummy = new DigitNode(0);
        DigitNode tail = dummy;
        int carry = 0;
        while (a != null || b != null || carry != 0) {
            int left = 0;
            if (a != null) {
                left = a.digit;
                a = a.next;
                moves++;
            }
            int right = 0;
            if (b != null) {
                right = b.digit;
                b = b.next;
                moves++;
            }
            int sum = left + right + carry;
            carry = sum / 10;
            tail.next = node(sum % 10);
            tail = tail.next;
        }
        return dummy.next;
    }
```

## Complexity and when to choose it

One pass over the longer input, one node or one cell written per digit of the answer, and a constant amount of state besides the answer. Extra memory is the answer itself when a new list is built, or a few references when the answer can be written into space already there.

Choose it whenever the digits are lists and the answer must not pass through a machine number. The route that converts to a number first is the one that fails on a long input, and it fails silently on a short one only because the machine is wide enough.

## Where it goes wrong

- Ending the loop when the shorter side ends.
- Forgetting the carry in the loop condition.
- Writing the whole sum instead of the remainder.
- Reversing twice, or not at all, when the answer is built least significant first and read most significant first.
- Using the sum minus the base instead of the quotient, which looks the same only while the sum stays under twice the base.
