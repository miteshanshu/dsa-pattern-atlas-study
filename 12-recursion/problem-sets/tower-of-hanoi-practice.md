# Tower of Hanoi Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are my own, and no online verdict is claimed.

- [3304 Find the K-th Character in String Game I](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/) (Easy): the word doubles each round with the letters of the new half moved on by one. Return the k-th character.
- [390 Elimination Game](https://leetcode.com/problems/elimination-game/) (Medium): remove every other number from `1` to `n`, alternating the direction, and return the last number left.
- [3307 Find the K-th Character in String Game II](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/) (Hard): the same word, but each round either copies the word or copies it with every letter moved on by one. Return the k-th character.

Honest edges. None of the three asks for the moves of a Tower of Hanoi puzzle. The Tower of Hanoi problem I know of, Hanota (LCCI) on the Chinese site, returned no record on leetcode.com when I looked it up, so I did not use it. Among the recursion problems I checked, the ones that fit the puzzle better were already used in earlier rows. What the three share with the lesson is the reduction of a state to a smaller state with a changed parameter. Problem 390 fits best, because the direction of the pass flips as the roles of the pegs do. Problem 3307 fits next, because each call asks the same question about the first half. Problem 3304 is a weak fit. Building the word is simpler for `k` up to 500, and I use that as the oracle. Each of the three makes one call at a time, so none practices the two calls of Hanoi. The oracles are different methods from the recursion: building the word for 3304, a list with removals and a head and step loop for 390, and building the word and reading the bits of `k - 1` for 3307. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/tower-of-hanoi-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3304: weak fit, building is simpler"] --> B
 B["390: the direction flips"] --> C
 C["3307: ask the first half"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 3304 Find the K-th Character in String Game I (Easy)

<details>
<summary>Hint 1</summary>
Write the word after one, two and three rounds. How long is it each time?
</details>

<details>
<summary>Hint 2</summary>
When k is in the second half of the word, which position in the first half has the same letter, and how is it changed?
</details>

<details>
<summary>Hint 3</summary>
Find the smallest length that is a power of two and at least k. If k is 1 the letter is a. Otherwise k is in the second half, so the answer is the letter of position k minus half the length, moved on by one.
</details>

### 390 Elimination Game (Medium)

<details>
<summary>Hint 1</summary>
After the first pass from the left, which numbers are left?
</details>

<details>
<summary>Hint 2</summary>
The numbers left are 2, 4, 6 and so on. That is a list of half the length. What changes about the next pass?
</details>

<details>
<summary>Hint 3</summary>
The next pass runs from the right. In a list of half the length numbered from 1, the survivor of the pass from the right is the mirror of the survivor of the pass from the left. So the survivor of n numbers is 2 times the value of n / 2 plus 1 minus the survivor of n / 2 numbers.
</details>

### 3307 Find the K-th Character in String Game II (Hard)

<details>
<summary>Hint 1</summary>
After m operations how long is the word, whatever the types of the operations?
</details>

<details>
<summary>Hint 2</summary>
Position k lies in the second half of the word of some length. Which operation made that half, and what is the position it came from?
</details>

<details>
<summary>Hint 3</summary>
Find the smallest m for which 2 to the m is at least k. Position k is in the second half made by operation m. It equals position k minus half, moved on by one when that operation has type 1. Repeat for the smaller position until it is 1, which is a.
</details>

## Order

Do 3304 first, since it is the smallest reduction. Then 390, where the direction flips. Then 3307, where the operation decides the letter. The [ledger](../worked-examples/tower-of-hanoi-ledger.md) works small cases by hand, and the three solutions ([3304](../solutions/kth-character-one-3304.md), [390](../solutions/elimination-game-390.md), [3307](../solutions/kth-character-two-3307.md)) embed the byte-for-byte sources the harness checks.
