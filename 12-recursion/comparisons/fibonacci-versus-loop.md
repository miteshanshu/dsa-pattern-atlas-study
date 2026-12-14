# Plain recursion, a table and a loop

[Recursion](../README.md) | [Repository root](../../README.md)

## Three shapes for the same number

- Plain recursion: two calls per step, no stored answers. It follows the definition and costs `2 * fib(n + 1) - 1` calls.
- Recursion with a table: the same two calls, with the answer for each input stored. It costs `2n - 1` calls and `n + 1` stored answers.
- A loop: keep the last two numbers and add them `n` times. It costs `n` additions and two numbers of memory, with no stack.

All three return the same value. The tests compare the first two with an exact big-integer loop for every `n` they accept.

## Where each shape wins

The loop wins for Fibonacci itself. It is the shortest, uses no stack and has no limit but the overflow of the number. The table version wins when the order of the states is not simple. In problem 1025 the next state is `n - x` for each divisor `x`, and in problem 1155 each state looks at `k` earlier states. A recursion with a table follows the definition and visits only the states it needs, while a loop needs the order worked out in advance. The plain version wins nowhere here. It exists to show the tree.

## The stack cost

A recursion with a table has `n` calls waiting at its deepest, which is why the modular method stops at `5000`. The loop has none. In Java a chain of tens of thousands of calls overflows the stack, so a large input needs a loop or an explicit stack.

![Diagram: the three shapes](../diagrams/fibonacci-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain: two calls, no memory"] --> B
 B["Table: two calls, answers stored"] --> C
 C["Loop: add the last two values"] --> D
 D["All three agree on the value"] --> E
 E["Only the number of calls differs"]
```

</details>

## Measured against the tests

The module tests compare the plain and the table versions with an exact big-integer loop for every `n` they accept, the modular version for seven values of `n` and four moduli, and the call counts against the formula. No timing is claimed. The claim here is only the count of calls, which is exact.
