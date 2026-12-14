# Generate Subsequences

[Backtracking](../README.md) | [Repository root](../../README.md)

## The decision at every character

A subsequence of a text keeps some of its characters in their original order, and it may keep none of them. The row of the PDF is Generate Subsequences and its technique is Recursive Decision Tree: at every position the recursion makes one decision, either leave the character out or take it, and the answers are kept when every position has been decided. Unlike the subset lesson of this chapter the input is a text, and unlike the permutations of the later rows the order of the characters is never changed.

The class `Subsequences` has `all(String)` for every subsequence, `distinct(String)` for the distinct ones, `distinctCount(String)` for the count without building an answer, `callsFormula(int)` for the number of calls, and `trace(String)` for the decisions of a small text.

![Diagram: Generate Subsequences](../diagrams/03-generate-subsequences.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Decide one character"] --> B
 B["Leave it out"] --> C
 C["Take it"] --> D
 D["Move to the next position"] --> E
 E["Keep the answer at the leaf"] --> F
 F["Two to the n subsequences"]
```

</details>

## Two texts by hand

For ab the recursion keeps 4 answers in 7 calls with a depth of 2, and the answers come out as the empty string, then b, then a, then ab. For aba it keeps 8 answers in 15 calls with a depth of 3. The empty text is allowed and gives 1 answer, the empty string, in 1 call with a depth of 0.

The count of calls is 2 to the power n plus 1 minus 1, which is 15 for three characters. The count of answers is 2 to the n. Both hold because every position is decided once, so the tree has n levels of decisions and 2 to the n leaves.

## The distinct answers

aba keeps 8 answers but only 6 of them are different: a, b, ba, aa, ab and aba. Two ways of building the same text, such as taking the first a and then the b, or taking the first a and the last a and then the b, give the same answer. The count of distinct non-empty answers is 6, and it can be computed without building anything by tracking, for each letter, how many answers end with that letter.

## Why the tree is complete

Every answer is a choice of positions in increasing order, and the recursion makes exactly one choice per position, so every set of positions appears as one path. Two different paths give different sets of positions, so the leaves are one per set of positions and there are 2 to the n of them. The order of the characters is kept because the recursion moves forward only.

## Cost and limits

The answers are 2 to the n strings and each string costs its own length to copy, so the time is the number of answers times the length. The depth is n, so the stack is safe for the official limits of the practice problems. The lesson refuses a text longer than 16 characters, because it keeps the answers themselves; the count methods accept the full official sizes.

## The three practice problems

- Easy 521 Longest Uncommon Subsequence I: a text is a subsequence of itself, so two different texts answer the longer length and two equal texts answer minus one.
- Medium 1930 Unique Length-3 Palindromic Subsequences: a palindrome of length three is fixed by its outer letter and its middle letter, so the first and the last position of each letter are enough.
- Hard 940 Distinct Subsequences II: the endings of each letter replace the endings of its last use, so the count needs no answer at all.

## Edges worth knowing

- The empty text has one subsequence, the empty string.
- A text of one character has two subsequences: the empty string and the character.
- The empty string is an answer but not a non-empty one, so the distinct count leaves it out.
- Taking every character gives the text itself, which is why 521 answers the longer length.
