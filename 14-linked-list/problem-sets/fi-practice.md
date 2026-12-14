[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for aligning two sequences

## The picks

- 415 Add Strings, Easy, free. Two digit pointers start on the last digit of two strings of different lengths, and each runs out when its own string does.
- 844 Backspace String Compare, Easy, free. Two pointers read both strings from the end and skip the backspaces, so the two effective lengths are compared without building either string.

Both are new to this repository and to the handbook, and both were read from their official statements before anything was written.

## Why these two and not 160

Problem 160 is the row itself and is already used in the handbook. Every other problem that finds or removes a node by position on a chain is used in one or both repositories, which the chapter's earlier practice pages record.

The free-and-unused list for the linked-list topic holds nothing left of this shape, so the picks keep the mechanism and change the structure: two sequences of different lengths walked by one pointer each, with the difference handled instead of measured in advance.

That is the row's alignment moved onto strings, and it is stated here rather than dressed up as a chain problem.

## What 415 asks of the alignment

The two numbers are strings, so the digits must be read from the end. The pointers start at different positions, and each one stops when its own string runs out; the other keeps going, and the carry is the only state that crosses the two.

The failure mode is the one the row warns about: stopping when the shorter string runs out, which drops the remaining digits of the longer one, or forgetting that a final carry adds a digit.

## What 844 asks of the alignment

Both strings are read from the end, and a backspace deletes the character before it, so a pointer must count the backspaces it has seen and skip that many characters.

The pointers therefore compare two characters that are at different positions in the two strings, which is the same idea as advancing the longer chain by the difference, only discovered as the walk goes instead of counted first.

The failure mode is a backspace that runs past the start of the string, which must leave the text empty rather than read out of range.

## How to check yourself

For 415, nine plus one must answer ten, which needs the carry to survive the end of both strings. For 844, three hashes must equal an empty text, and a hash on an empty text must stay empty. Both are in the tests.

## What is not covered

Neither pick compares node identity, so neither practices the comparison that decides the row. That is covered by the row's own tests, which check the join, the no-join case, an empty chain and two hundred random pairs.

![Diagram: The two practice alignments](../diagrams/fi-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["415 two digit pointers"]
 A --> B["Each runs out on its own string"]
 B --> C["844 two pointers from the end"]
 C --> D["Each skips its own backspaces"]
```

</details>

## Where to read the solutions

- [415 Add Strings](../solutions/add-strings-415.md)
- [844 Backspace String Compare](../solutions/backspace-string-compare-844.md)
