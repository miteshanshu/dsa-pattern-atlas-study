# Multiple Recursion and Memoization Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are our own, and no online verdict is claimed.

- [1025 Divisor Game](https://leetcode.com/problems/divisor-game/) (Easy): try every divisor move and ask the same question about the smaller number, with a table of answers.
- [1155 Number of Dice Rolls With Target Sum](https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/) (Medium): add the ways for each face of the next die, with a table over the dice left and the sum needed.
- [920 Number of Music Playlists](https://leetcode.com/problems/number-of-music-playlists/) (Hard): a playlist ends in a new song or a repeat, which are two calls on a shorter playlist, with a table over the length and the number of different songs.

Honest edges. Problem 1025 is labeled Easy and has a short answer: the first player wins exactly when `n` is even. The page shows the table version because it is the technique of this row, and the tests confirm the parity rule for every `n` up to 1000, so the shortcut is a check and not a source of the solution. Problem 920 is labeled Hard, but once the state of length and different songs is seen, it is a table of at most `101 * 101` entries with two calls per entry, and the difficulty is in finding the two cases. Problem 1155 has up to 30 faces per die, so each state makes up to 30 calls. The labels Easy, Medium and Hard are the official ones. The standalone solutions do not call the module classes, and none of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/fibonacci-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1025: a table over n, one call per divisor"] --> B
 B["1155: a table over dice and sum"] --> C
 C["920: a table over length and songs"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 1025 Divisor Game (Easy)

<details>
<summary>Hint 1</summary>
What happens to a player who is handed n = 1?
</details>

<details>
<summary>Hint 2</summary>
A player wins if at least one move leaves a number from which the other player loses. What is that question for the smaller number?
</details>

<details>
<summary>Hint 3</summary>
Several moves can lead to the same smaller number, and different numbers share smaller ones. Store the answer for each number the first time you find it.
</details>

### 1155 Number of Dice Rolls With Target Sum (Medium)

<details>
<summary>Hint 1</summary>
With no dice left, which sums can still be reached?
</details>

<details>
<summary>Hint 2</summary>
Try every face of the next die. What is left to reach afterward, and with how many dice?
</details>

<details>
<summary>Hint 3</summary>
The state is the dice left and the sum still needed. Store the answer for each state, and return 0 early when the sum is below the dice left or above the dice left times k. Reduce after adding the faces.
</details>

### 920 Number of Music Playlists (Hard)

<details>
<summary>Hint 1</summary>
Look at the last song of a playlist. Is it one that was played before, or one that was never played?
</details>

<details>
<summary>Hint 2</summary>
If it is new, how many songs can it be? If it is a repeat, how many of the songs played so far are allowed again, given that k other songs must come between?
</details>

<details>
<summary>Hint 3</summary>
Use the length and the number of different songs as the state. A new song adds a different song to a shorter playlist, and a repeat keeps the count. The repeat factor is the different songs minus k, and never below 0. Store each state and reduce after each product.
</details>

## Order

Do 1025 first to see a table remove repeated states in the simplest game. Then 1155 to see a state with two numbers and many calls per state, and then 920 to see two calls per state with a factor that depends on `k`. The [ledger](../worked-examples/fibonacci-ledger.md) works the three by hand, and the three solutions ([1025](../solutions/divisor-game-1025.md), [1155](../solutions/dice-rolls-1155.md), [920](../solutions/music-playlists-920.md)) embed the byte-for-byte sources each harness checks.
