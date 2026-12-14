[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for the mirror question

## The picks

- 345 Reverse Vowels of a String, Easy, free. Two pointers close in from both ends and swap only the vowels, which is the row's mirror walk with a rule about which characters take part.
- 131 Palindrome Partitioning, Medium, free. Every cut is allowed only where the piece so far is a palindrome, so the row's check is asked about every substring before it is placed.

Both are new to this repository and to the handbook, and both were read from their official statements before anything was written.

## Why these two and not 234

Problem 234 is the row itself, and it is already used in the handbook. The free-and-unused list for the linked-list topic holds nothing left of this shape, so the picks keep the mirror and change the structure.

The honest statement of the fit is that neither pick walks a chain. 345 is the row's two ended walk on an array of characters, and 131 is a backtracking search whose filter is the row's comparison. The chain version, where the second end has to be built by reversing, is covered by the row's own code and tests rather than by a practice problem.

## What 345 asks of the mirror

The string is printable ASCII of up to three hundred thousand characters, and only the ten vowel characters move; every other character keeps its place. Two pointers start at the two ends, each skips forward to its next vowel, and the pair is swapped.

The failure mode is treating every character as movable, which reverses the whole string, or swapping before both pointers have found a vowel, which moves consonants.

## What 131 asks of the comparison

The string is lowercase and at most sixteen characters, which is what makes trying every cut affordable. The search walks the string from the left, tries every end for the next piece, keeps the cut only when that piece is a palindrome, and recurses on the rest.

The failure mode is placing a piece and checking it afterwards, which produces partitions that are not palindrome partitions, or checking the whole remainder instead of the piece about to be placed.

## How to check yourself

For 345, IceCreAm must answer AceCreIm with two swaps, and leetcode must answer leotcede. For 131, aab must answer the two partitions a, a, b and aa, b, and a must answer the single partition a. All four are in the tests, with two hundred random strings behind each.

![Diagram: What the two practice problems ask](../diagrams/cp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["345 swaps only the vowels"]
 A --> B["131 cuts where a piece mirrors"]
 B --> C["Both ask what a mirror is"]
 C --> D["Neither walks a chain"]
```

</details>

## Where to read the solutions

- [345 Reverse Vowels of a String](../solutions/reverse-vowels-of-a-string-345.md)
- [131 Palindrome Partitioning](../solutions/palindrome-partitioning-131.md)
