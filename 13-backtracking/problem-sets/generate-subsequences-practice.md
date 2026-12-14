# Practice route for Generate Subsequences

[Backtracking](../README.md) | [Repository root](../../README.md)

## One problem of each difficulty

- Easy 521 Longest Uncommon Subsequence I. Return the length of the longest subsequence that is a subsequence of exactly one of two strings.
- Medium 1930 Unique Length-3 Palindromic Subsequences. Count the different palindromes of length three that are subsequences.
- Hard 940 Distinct Subsequences II. Count the different non-empty subsequences, modulo 1000000007.

![Diagram: the practice route](../diagrams/generate-subsequences-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Easy 521 Longest Uncommon"] --> B
 B["A text is its own subsequence"] --> C
 C["Medium 1930 Palindromes"] --> D
 D["Outer letter and middle letter"] --> E
 E["Hard 940 Distinct Count"] --> F
 F["Endings replace the last use"]
```

</details>

## The official contracts

- 521 has two strings of 1 to 100 lowercase letters.
- 1930 has a string of 3 to 100000 lowercase letters.
- 940 has a string of 1 to 2000 lowercase letters.

All three are free and none of them was used in the Handbook or in the Atlas before this row.

## How each problem fits

- 521 is the degenerate case of the tree: taking every character gives the text itself, so a text is always a subsequence of itself and the longer string answers when the two differ. No enumeration is needed, and the page says that plainly.
- 1930 is the tree with a rule and a count: a palindrome of length three needs a first and a last copy of the same letter with any letter between them, so the first and last position of each letter are enough.
- 940 is the count of different answers: the endings of each letter are replaced by the endings of its last use, which is the decision tree folded into one pass.

## What is checked and what is not

- 521 is checked against a search over every subsequence of both strings on 200 random pairs, and against the three official examples.
- 1930 is checked against a search over every index triple on 200 random strings, and against the three official examples.
- 940 is checked against a set of every subsequence on 200 random strings, and against the three official examples, and one string of 2000 characters is run at the full size.
- No online judge verdict is claimed for any of the three, and the saved official data carries no Java method templates, so the method names follow the official problem names.

## The order of the work

1. Write the tree for ab by hand and count 4 answers in 7 calls.
2. Add the depth and check 2 for two characters and 3 for three.
3. Count the different answers of aba by hand and check 6.
4. Solve 521 and confirm that a text is a subsequence of itself.
5. Solve 1930 with the first and last position of each letter.
6. Solve 940 with the endings of each letter, then check it against the set.

## The honest edges

- 521 is a weak fit for generation: the answer is decided by the lengths, and the decision tree only explains why.
- 1930 needs the count of different answers, so the tree alone is too slow at 100000 characters.
- 940 at 2000 characters is checked at the full size but without an oracle, because a set of every subsequence is too large.
- The depth is small in all three, so no thread with a larger stack is needed.
