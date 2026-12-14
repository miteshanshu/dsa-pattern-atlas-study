# The contract of the Hanoi class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the contract](../diagrams/tower-of-hanoi-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Hanoi lists moves or counts them"] --> B
 B["Input: disks 0 to 20 and three pegs"] --> C
 C["Output: moves as text, in call order"] --> D
 D["Counts are formulas checked by a run"] --> E
 E["Rejected input throws"]
```

</details>

## What Hanoi promises

- `moves(disks, from, to, via)` returns the moves as text, one per move, in the form `disk from>to`, in the order the calls make them. `disks` is from 0 to 20 and the three pegs are three different characters.
- A move list for 0 disks is empty. For 1 disk it is one move. For `n` disks it has `2^n - 1` moves.
- `callsByRunning(disks)` runs the recursion and counts the calls. `callCount(disks)` and `moveCount(disks)` give the formulas `2^(n + 1) - 1` and `2^n - 1` without running anything. `moveCount` accepts up to 62 disks and `callCount` up to 61.
- A disk count outside the range, or a repeated peg, throws `IllegalArgumentException`.
- The class keeps no board. It writes the moves, and the test oracle checks them.

## What the problem classes promise

- `KthCharacterOne.kthCharacter(k)` returns the k-th character of the word of problem 3304, for `k` from 1 to 500 by the official limits. `calls(k)` counts the calls.
- `KthCharacterTwo.kthCharacter(k, operations)` returns the k-th character for problem 3307, with `k` up to 10^14 and up to 100 operations by the official limits. It does not change the array. It relies on the official guarantee that the word is long enough, so an `operations` array that is too short fails with an index error and is not checked.
- `EliminationGame.lastRemaining(n)` returns the last number of problem 390, for `n` up to 10^9 by the official limits. `calls(n)` counts the calls.

## What the classes do not promise

- They do not move disks. The class `Hanoi` writes a list of moves.
- They do not handle more than 20 disks for a list, and they do not handle four pegs.
- The problem classes do not check inputs outside the official limits.
- The method names of the problem classes are my own, because the saved official data has no Java method templates, and no online verdict is claimed.
