[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for grouping and rewiring

## The picks

- 917 Reverse Only Letters, Easy, free. The letters of a string are reversed among themselves and every other character stays where it is, which is the row's rule that only some members of a sequence are moved.
- 1528 Shuffle String, Easy, free. Each character names the position it belongs in, and the answer is written position by position, which is the row's rewiring done from a map rather than from a group boundary.

Both were read from their official statements before anything was written, and neither appears in this repository or in the handbook.

## Why these two and not 25

Problem 25 is the row itself, and the handbook already holds it, so no practice slot is spent on it here.

The honest statement of the fit is that neither pick groups a chain. 917 picks its members by a rule on the character rather than by a count of k, and 1528 moves every character at once with no boundary at all. The boundary rule, which is the part of this row that a plain reversal does not have, is covered by the row's own code, tests and ledger rather than by a practice problem. The free-and-unused list for this topic holds nothing left that cuts a chain into groups of k.

## What 917 asks of the rule

The string is printable ASCII of one to a hundred characters with no quote and no backslash, and the answer reverses only the letters. Case is kept, so an upper case letter stays upper case and simply moves to the mirror position among the letters.

The failure mode is reversing the whole string, which moves the punctuation and the digits as well, or swapping a letter with a non-letter and leaving one of them in the wrong place. The route walks two references inwards, skips whatever is not a letter on each side, and swaps only when both sides hold a letter.

## What 1528 asks of the rewiring

The string is lowercase letters of one to a hundred characters, and the index array is a permutation of the same length. Each character belongs at the position its index names.

The failure mode is writing in place, which overwrites characters that have not been read yet. The route writes into a new array, so every read is of the original string and every position is written exactly once. The constraint that the indices are a permutation is what makes that safe: no position is written twice and none is left empty.

## How to check yourself

For 917, ab-cd must answer dc-ba, a-bC-dEf-ghIj must answer j-Ih-gfE-dCba, and Test1ng-Leet=code-Q! must answer Qedo1ct-eeLg=ntse-T!. For 1528, codeleet with the indices four, five, six, seven, zero, two, one, three must answer leetcode.

Every official example of each is in the tests, with two hundred random cases behind each, and the second problem also checks that every character lands at the position its index names.

![Diagram: Two rules, one moved sequence](../diagrams/kg-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["917 swaps letters only"]
 A --> B["1528 writes by index"]
 B --> C["Both move by a rule"]
 C --> D["Neither groups a chain"]
```

</details>

## Where to read the solutions

- [917 Reverse Only Letters](../solutions/reverse-only-letters-917.md)
- [1528 Shuffle String](../solutions/shuffle-string-1528.md)
