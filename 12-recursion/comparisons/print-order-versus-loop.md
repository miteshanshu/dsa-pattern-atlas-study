# Recursion in two orders and a loop

[Recursion](../README.md) | [Repository root](../../README.md)

## Four shapes for the same numbers

- Pre-order recursion: add the number, then call on the smaller input.
- Post-order recursion: call on the smaller input, then add the number.
- A loop that counts down, which is the pre-order output.
- A loop that counts up, which is the post-order output.

For a single chain the two loops are as short as the recursions, and they use no stack. The tests compare the pre-order and post-order recursions with the loop oracle for many values of `n`.

## Where each shape wins

The loop wins when the order of the work is simple, as for counting. Post-order recursion wins when the order of the output is the reverse of the order of discovery and there is no simple loop for it. Reading the digits of a number from the left is the example: the loop finds the digits from the right, so it needs a stack or a reversal, while post-order recursion uses the call stack as that reversal. A string of the number is a third way, and the tests use it as the oracle for the digits.

For problem 24 the recursion links each pair after the rest is linked, which is short. A loop with a dummy head does the same in constant extra memory, and the oracle class uses it. For problem 273 a loop over groups of three digits needs to build the pieces from the right and put them in front, while the recursion writes them from the left.

## The stack cost

A recursion has `n + 1` calls waiting at its deepest, which is why `PrintOrder` stops at `5000`. A loop has none. In Java a chain of tens of thousands of calls overflows the stack, so a large input needs a loop or an explicit stack.

![Diagram: the four shapes](../diagrams/print-order-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pre-order recursion: n down to 1"] --> B
 B["Post-order recursion: 1 up to n"] --> C
 C["Loop down: same as pre-order"] --> D
 D["Loop up: same as post-order"] --> E
 E["Only the stack differs"]
```

</details>

## Measured against the tests

The module tests compare both recursions with the loop oracle, the digits with the decimal string, the title with a loop that divides, the swapped list with a loop that relinks nodes, and the words with a loop over groups of three digits. No timing is claimed. The claim is that the orders and the answers match.
