# Opposite-end recursion, a loop and a reverse

[Recursion](../README.md) | [Repository root](../../README.md)

## Three shapes for the same test

- Opposite-end recursion: compare the two ends and call on the range between them.
- A loop with two indices: the same comparison, written as `while (left < right)`.
- A reverse: build the reversed text and compare it with the original.

All three give the same answer. The tests compare the recursion with the reverse and with the loop, for every random text, and for the largest length the class accepts.

## Where each shape wins

The loop with two indices wins for the test itself. It has the same comparisons, it needs no stack and it has no length limit. The reverse is the plainest and is the oracle in the tests, because it shares nothing with the recursion. It costs a second copy of the text. The recursion is the form to learn here, because a call that compares two ends carries over to problems where each step needs a decision, such as skipping an item or building a mirror.

For problem 1332 a loop is as short as the recursion. For problem 1328 a loop over the first half is shorter and clearer, and the recursion is a plain scan. For problem 564 the recursion only writes the mirror, which a loop does too. The practice page says so.

## The stack cost

The recursion has `n / 2 + 1` calls waiting at the deepest point for a palindrome. A loop has none. In Java a chain of tens of thousands of calls overflows the stack, so a long text needs a loop.

![Diagram: the three shapes](../diagrams/palindrome-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: compare ends, call inside"] --> B
 B["Loop: the same compare and moves"] --> C
 C["Reverse: build and compare"] --> D
 D["All three give the same answer"] --> E
 E["Only the stack differs"]
```

</details>

## Measured against the tests

The module tests compare the recursion with the reverse and with the loop on thousands of random texts, check the filter form against a filtered reverse, and check the exact trace. The problem tests compare each class with a different method: a reverse for 1332, trying every position and letter for 1328, and an outward scan for 564. No timing is claimed.
