# Tower of Hanoi

[Recursion](../README.md) | [Repository root](../../README.md)

## A state, and a smaller state

Three pegs hold disks of different sizes. At the start all `n` disks sit on peg A, the largest at the bottom. The task is to move them to peg C, one disk at a time, with one rule: a disk is never put on a smaller disk. Peg B is the spare. The PDF row is Tower of Hanoi and names one technique, Recursive State Reduction.

The state of a call is two things: how many disks it must move, and which peg is the source, which is the target and which is the spare. The reduction is one idea. To move `n` disks from the source to the target, first move the top `n - 1` disks from the source to the spare, with the target acting as the spare. Then move disk `n` from the source to the target. Then move the `n - 1` disks from the spare to the target, with the source acting as the spare. Each of the two calls has a smaller state: one disk fewer, and the roles of the pegs changed. A call for 0 disks does nothing, and that is the base case.

For 3 disks the moves are `1 A>C`, `2 A>B`, `1 C>B`, `3 A>C`, `1 B>A`, `2 B>C`, `1 A>C`. That is 7 moves in 15 calls.

![Diagram: Tower of Hanoi](../diagrams/13-tower-of-hanoi.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Move n disks from source to target"] --> B
 B["Move n - 1 to the spare peg"] --> C
 C["Move disk n to the target"] --> D
 D["Move n - 1 from the spare to the target"] --> E
 E["The base case is 0 disks"]
```

</details>

## Why the roles change

The first call must not disturb disk `n`, so it moves the smaller disks onto the spare peg. In that call the target of the whole task is a peg it may use freely, because every disk it moves is smaller than disk `n`, and a smaller disk can sit on any peg that holds disk `n` or nothing. The second call has the same property from the other side. So the roles are not a trick. They are what makes a call of the same form solve a smaller part of the task. The class `Hanoi` writes the call as `move(n - 1, from, via, to)`, then the move, then `move(n - 1, via, to, from)`, and the template class `RecursiveStateReductionTemplate` is the standalone copy in the guide [Recursive state reduction](../../patterns/recursive-state-reduction.md).

## Counting the moves and the calls

The moves for `n` disks are the moves for `n - 1` twice, plus one. So `M(0) = 0` and `M(n) = 2 * M(n - 1) + 1`, which gives `2^n - 1`. For 3 disks that is 7, for 10 disks 1023, and for 20 disks 1048575. The calls follow the same shape with the base case counted: `C(0) = 1` and `C(n) = 1 + 2 * C(n - 1)`, which gives `2^(n + 1) - 1`. For 3 disks that is 15, and for 20 disks 2097151. The calls waiting at one time are at most `n + 1`, so the stack is shallow even when the number of moves is huge. The move list is what is large, so `MAX_DISKS` is 20 in this module. The count alone can go to 62 disks, where `2^62 - 1` still fits in a `long`.

## No smaller number of moves

The recursion makes `2^n - 1` moves, and no solution makes fewer. The proof is in [why the reduction is correct](../explanations/tower-of-hanoi-proof.md). The tests do not prove it. They check that the recursion makes exactly the moves of an iterative method that is built another way, and that every move is legal.

## What a call owns

A call owns three things. It owns the number of disks it must move. It owns the three roles of the pegs. And it owns the promise that when it returns, those disks have moved from its source to its target and every other disk is where it was. It does not own the board. The board is shared, and the moves it makes are the only change. The class `Hanoi` does not even keep a board. It writes down the moves, and the oracle `HanoiOracle.replay` rebuilds the board from the moves and checks each one.

## What the task asks

The PDF row names one technique, Recursive State Reduction, and no other row of the PDF names it. Three questions guide this lesson.

1. What is the state of a call, and how does each call make the state smaller?
2. Why do the pegs change roles between the two calls?
3. How many moves and calls does the reduction make, and why?

## The shape beyond the puzzle

Hanoi makes two calls. Other tasks make one call and still reduce the state: a call asks the same question about a smaller instance and changes a parameter on the way. The practice set of this row has three such problems. In 3304 and 3307 a position in a doubled word is the same question about the position in the first half. In 390 the survivor of `n` numbers is worked out from the survivor of `n / 2` numbers, and the direction of the pass flips. None of the three lists moves, and each makes one call, so they share the shape of the reduction and not the two calls of Hanoi.

## Mistakes worth naming

- Giving both calls the same pegs. The second call must start where the first one ended.
- Moving disk `n` before the first call, which puts a larger disk on a smaller one.
- Forgetting the base case, so the calls never stop.
- Printing the pegs by position and not by role, so the output names the wrong pegs after the first change of roles.
- Asking for a move list of 30 disks. It has over a billion moves.
- Counting the calls and the moves as the same number.

## Habits that keep it correct

- Say what the state is, and which part of it gets smaller, before you write the call.
- Write the base case first.
- Run 1, 2 and 3 disks by hand and compare with the output.
- Check every move with a replay that does not use the recursion.
- Keep the counts as formulas, and check them against a run.

## Questions to answer before moving on

- What does a call for `n - 1` disks need to promise to its caller?
- Why can the first call use the target peg as a spare?
- How many calls do 4 disks make? How many moves?
- Why is the stack no deeper than `n + 1` calls?
- In problem 390, what is the state and what gets smaller?

## Where to go next

Read [why the reduction is correct](../explanations/tower-of-hanoi-proof.md), the [contract of the classes](../explanations/tower-of-hanoi-contract.md), and the [comparison of the recursion, an iterative method and a formula](../comparisons/tower-of-hanoi-versus-loop.md). Then follow the [worked ledger](../worked-examples/tower-of-hanoi-ledger.md) and solve the [practice set](../problem-sets/tower-of-hanoi-practice.md): 3304, 390 and 3307. The earlier lessons [Recursive Binary Search](09-recursive-binary-search.md) and [Sum of Array](07-sum-of-array.md) also reduce a range to a smaller range. The previous lesson is [Generate Permutations](12-generate-permutations.md).
