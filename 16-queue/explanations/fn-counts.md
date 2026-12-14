[Queue](../README.md) | [Repository root](../../README.md)

# The Count Table

## What the table holds

The alphabet is fixed at twenty-six lowercase letters, so the counts fit in an array with one slot per letter and no hashing at all. The slot of a character is its distance from `a`, which is a subtraction.

Each arrival bumps one slot. The table also counts how many characters have reached a count of two, which is the moment a character stops being unique, and it refuses anything outside the alphabet rather than quietly counting it in a wrong slot.

## Why a repeat is permanent

Counts only grow, so once a character has reached two it can never be unique again. That is the fact the whole technique rests on: a disqualification is final, which is why a character can be removed from the line and never reconsidered.

It also means the trimming needs no undo. Nothing in the stream can make a trimmed character eligible again.

## The three questions the table answers

- What is the count of this character, which decides whether the front can be trimmed.
- Has this character repeated yet, which the repeat counter reports for the whole stream.
- How many distinct characters have arrived at all, which is the number of non-zero slots.

The first question is the one the engine asks on every trim, and it is a single array read.

## What it costs

- One bump per arrival, so `n` bumps over the stream.
- One array read per trim, so no more reads than dequeues.
- Twenty-six slots, which is constant space regardless of the stream's length.

## Why not a map

A map would answer the same questions, with hashing and boxing on every access. For a fixed alphabet of twenty-six the array is smaller, faster and simpler, and the slot arithmetic is one subtraction.

A map becomes the right choice when the alphabet is unknown or large, such as whole words or Unicode text, and then the same trimming rule still applies.

## Where it goes wrong

- Counting an out-of-range character in a wrapped slot, which silently corrupts another letter's count.
- Resetting the table between arrivals, which loses the history the answer depends on.
- Treating a count of two as a count of "two or more" in the trimming test and then reporting a character with a count of three.
- Reporting the repeat counter as the answer, when it only says how many characters have repeated.


![Diagram: bump, mark, trim](../diagrams/fn-counts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count every letter"]
 A --> B["A repeat marks it"]
 B --> C["Trim from the front"]
```

</details>
