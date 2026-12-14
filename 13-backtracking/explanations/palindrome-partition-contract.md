[Backtracking](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The methods

The lesson class holds four entry points. One returns the whole walk, with its cuts and its counters. One returns the cuts, one returns how many there are, and one returns the fewest cuts over them.

The walk takes the pieces of the text in order, starting at position zero, and tries every piece length from one letter to the end of the text. A piece is taken only when it reads the same forwards and backwards, and a cut is recorded when the start position reaches the end of the text.

The counters are the number of calls, the number of pieces examined, and the largest number of pieces on one path.

## The limits

The text must be non-empty. A null text or an empty text is refused rather than answered, because an empty answer would hide a mistake in the caller's input. The single text check is also offered on its own, and it refuses the same two inputs.

The text is not changed by the walk. A string cannot be changed in Java, and the walk only reads it, so a caller can walk the same text again and get the same answer.

![Diagram: What a call promises](../diagrams/palindrome-partition-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A text that is not empty"] --> B["The walk takes pieces in order"]
 B --> C["Each piece reads both ways"]
 C --> D["Cuts, calls, pieces and depth"]
 D --> E["The text is unchanged"]
```

</details>

## What is not promised

The order of the cuts is not part of the promise; it follows the order of the piece lengths. The count form keeps no cuts, so it is the form to use when the answer is only how many. The fewest cuts form answers a number and does not say which cut reaches it.

## The practice classes

The three practice classes carry their own promises. The longest palindrome class answers the length of the longest palindrome that can be built from the letters of a text, and refuses a null text. The product class answers the largest product of the lengths of two disjoint palindromic subsequences, and refuses a null or empty text. The change class answers the fewest characters to change so that the text splits into k palindromes, and refuses a null text or a k outside one to the length of the text.
