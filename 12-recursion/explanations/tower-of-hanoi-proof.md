# Why the reduction is correct

[Recursion](../README.md) | [Repository root](../../README.md)

This page proves four things: that the recursion solves the task, that every move is legal, that it makes the fewest moves, and that the counts are right. The proofs use the three roles of the pegs and the size of the stack of disks.

![Diagram: the invariant](../diagrams/tower-of-hanoi-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Claim: move(n, s, t, v) is correct"] --> B
 B["Base: 0 disks need no move"] --> C
 C["Assume it for n - 1 disks"] --> D
 D["Both calls are legal and end right"] --> E
 E["So it holds for n disks"]
```

</details>

## What a call promises

Let `move(n, s, t, v)` be a call with source `s`, target `t` and spare `v`. The promise is this. Suppose the `n` smallest disks are on `s`, in order, and every disk that lies below them on any peg is larger than all `n` of them. Then the call makes legal moves only, and when it returns the `n` smallest disks are on `t`, in order, and the board is as it was otherwise.

## The proof by induction

For `n = 0` there are no disks, the call makes no move, and the promise holds. Assume it for `n - 1`, for every choice of the three pegs.

For `n` disks the first call is `move(n - 1, s, v, t)`. The `n - 1` smallest disks are on `s` above disk `n`, and everything below them is larger than disk `n`, so it is larger than all of them. The assumption applies. It moves them to `v`, legally, and leaves the rest alone. Now disk `n` is the top disk of `s`. The peg `t` holds only disks larger than disk `n`, or nothing, because the first call did not touch `t` and every disk below the `n` smallest was larger. So the move of disk `n` from `s` to `t` is legal. Then the call `move(n - 1, v, t, s)` has the `n - 1` smallest disks on `v`, and everything below them, on any peg, is larger than them, including disk `n` now on `t`. The assumption applies again, and the `n - 1` disks arrive on `t` above disk `n`, in order. The `n` smallest disks are on `t`, and the board is otherwise unchanged. The promise holds for `n`.

## Every move is legal, and the board is unchanged

The same argument shows every move legal. Each call changes the board only through its own moves, and each call hands the board back as it received it except for the disks it moved. This is what the tests check with the replay.

## The fewest moves

Look at disk `n`, the largest. It must move from `s` to `t` at least once. At the moment it moves, the `n - 1` smaller disks are all on the third peg, because they cannot sit on `s` above it, or on `t` where it is going. Reaching that state from the start needs at least `M(n - 1)` moves, since it is the same task for `n - 1` disks. After disk `n` has moved, the `n - 1` disks must get from the third peg to `t`, which needs at least `M(n - 1)` moves again. So `M(n) >= 2 * M(n - 1) + 1`, with `M(0) = 0`. The recursion makes exactly `2 * M(n - 1) + 1` moves, so it is the fewest, `2^n - 1`.

## The counts

The calls: `C(0) = 1` and `C(n) = 1 + C(n - 1) + C(n - 1)`. By induction `C(n) = 2^(n + 1) - 1`. For `n = 0` that is 1. If it holds for `n - 1`, then `C(n) = 1 + 2 * (2^n - 1) = 2^(n + 1) - 1`. The moves: `M(n) = 2^n - 1` in the same way. The calls waiting at one time are at most `n + 1`, because each call waits on one call of one disk fewer.

## What the proof does not prove

It does not prove anything about the three practice problems. Their reductions have their own proofs, on the solution pages. It does not show that the order of the moves is the only optimal one. And it does not cover four pegs, which the PDF row does not ask for.
