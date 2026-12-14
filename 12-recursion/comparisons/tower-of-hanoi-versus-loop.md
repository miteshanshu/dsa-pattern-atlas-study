# The recursion, an iterative method and a formula

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the three methods](../diagrams/tower-of-hanoi-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: two calls and a move"] --> B
 B["Iterative: smallest disk cycles"] --> C
 C["Formula: 2^n - 1 moves"] --> D
 D["Same moves for lists"] --> E
 E["The formula cannot list moves"]
```

</details>

## Three ways to solve it

- The recursion of the lesson. A call moves `n - 1` disks away, moves one disk, and moves `n - 1` disks back.
- An iterative method with no recursion. The smallest disk moves on every odd step, always round the same cycle of pegs: A to C to B for an odd number of disks, and A to B to C for an even number. On every even step the only legal move that does not involve the smallest disk is made. This stops after `2^n - 1` steps. The class `HanoiOracle` has it as `iterative`.
- The formula `2^n - 1` for the number of moves. It lists nothing.

## Moves and orders

The recursion and the iterative method make exactly the same moves in the same order for every `n` from 0 to 14, and for other pegs as well. That is a strong check, because they are built from different ideas, and it is also the reason the oracle is a good one. The formula agrees with the number of moves for every `n` up to 20.

## Where each wins

- The recursion is the shortest to write and to prove, and its calls show the structure of the task.
- The iterative method needs no stack and no call per disk, so it has no depth to worry about. It needs a board of three stacks, and it is harder to prove.
- The formula is the answer when only the number is asked. It takes no time, so it covers up to 62 disks.

## The cost

The recursion makes `2^(n + 1) - 1` calls and is `n + 1` deep. The iterative method makes `2^n - 1` steps and keeps `n` disks on three stacks. Both are exponential in `n`, because the output is, and no method lists the moves faster than the number of moves.

## Measured against the tests

The tests replay every move for 0 to 14 disks, compare the recursion with the iterative method for those sizes and one other set of pegs, check the count formulas for 0 to 20 disks, and list 1048575 moves for 20 disks. The formulas for the practice problems are checked against other methods on the solution pages.
