# Generate Subsequences Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are my own, and no online verdict is claimed.

- [401 Binary Watch](https://leetcode.com/problems/binary-watch/) (Easy): list the times a binary watch can show with `turnedOn` LEDs on.
- [2044 Count Number of Maximum Bitwise-OR Subsets](https://leetcode.com/problems/count-number-of-maximum-bitwise-or-subsets/) (Medium): count the subsets whose OR is the largest possible.
- [1255 Maximum Score Words Formed by Letters](https://leetcode.com/problems/maximum-score-words-formed-by-letters/) (Hard): pick words to spell with limited letters for the best score.

Honest edges. Problem 2044 is the clearest fit: it is a count over all subsets of at most 16 items, which is exactly what the method does. Problem 1255 fits well, because picking a word spends letters and the call gives them back. Problem 401 is a weaker fit. It only enumerates subsets of 10 LEDs, any order is accepted, and a loop over the 12 hours and 60 minutes is simpler, which is the oracle I use. I did not look for a better fitting unused Easy problem beyond the ones I checked. Several close ones are already used in the Handbook or the Atlas, such as subsets, subsets II, sum of all subset xor totals and permutations. The standalone solutions do not call the module class. The labels Easy, Medium and Hard are the official ones. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/generate-subsequences-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2044: keep or leave each item"] --> B
 B["1255: keep or leave each word"] --> C
 C["401: keep or leave each LED"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 401 Binary Watch (Easy)

<details>
<summary>Hint 1</summary>
The watch has 10 LEDs. What does each LED add to the hour or to the minute?
</details>

<details>
<summary>Hint 2</summary>
A call decides one LED. How many LEDs may still be turned on after it?
</details>

<details>
<summary>Hint 3</summary>
Use the values 8, 4, 2, 1 for the hour LEDs and 32, 16, 8, 4, 2, 1 for the minute LEDs. Stop a call when it has used more LEDs than turnedOn. When all 10 are decided with none left to use, keep the time only if the hour is at most 11 and the minute is at most 59. Write the minute with two digits and the hour without a leading zero.
</details>

### 2044 Count Number of Maximum Bitwise-OR Subsets (Medium)

<details>
<summary>Hint 1</summary>
Can adding an item to a subset ever lower its OR?
</details>

<details>
<summary>Hint 2</summary>
So what is the largest OR of any subset? Compute it first.
</details>

<details>
<summary>Hint 3</summary>
Each call decides one item and carries the OR of the items kept so far. At the end of the items it returns 1 when the OR equals the largest, and 0 otherwise. The answer is the sum of the two calls. The empty subset never counts, because its OR is 0 and every item is at least 1.
</details>

### 1255 Maximum Score Words Formed by Letters (Hard)

<details>
<summary>Hint 1</summary>
Count how many times each letter is available. Which words can be spelled at all?
</details>

<details>
<summary>Hint 2</summary>
A call decides one word. What happens to the letter counts when the word is kept, and what must happen when the call returns?
</details>

<details>
<summary>Hint 3</summary>
A call for word i takes the better of leaving the word out and keeping it. To keep it, subtract the counts of its letters, and if any count goes below 0 the word cannot be spelled. Add the score of its letters to the best of the words after it. Add the counts back before returning, so the other call sees the letters that it was given.
</details>

## Order

Do 2044 first, because it is the plain form of the method. Then 1255, where the call spends something and gives it back. Then 401, which only needs the stop on too many LEDs. The [ledger](../worked-examples/generate-subsequences-ledger.md) works small cases by hand, and the three solutions ([401](../solutions/binary-watch-401.md), [2044](../solutions/max-or-subsets-2044.md), [1255](../solutions/word-score-1255.md)) embed the byte-for-byte sources the harness checks.
