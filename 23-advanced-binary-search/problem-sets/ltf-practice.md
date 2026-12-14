# The practice route

![Diagram: the two practice routes](../diagrams/ltf-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1608 checks one candidate x"] --> B["The count falls while x rises"]
 B --> C["1898 removes the first k indices"]
 C --> D["More removals only hurt"]
 D --> E["Both answers are the last true"]
```

</details>

## 1608. Special Array With X Elements Greater Than or Equal X

An array of non-negative integers, and a number x is special when exactly x entries are at least x. Return x if the array is special and minus one otherwise, and the statement promises that a special x is unique. The count of entries at least x falls as x rises, so the count minus x strictly falls and at most one x can make them equal; the largest x whose count still reaches x is the only candidate, which is the last true of that test over the candidates nought to the length.

Official examples answer 2, minus one and 3. The middle one is the case where the array of two zeros is not special for any x, which is the sentinel case in disguise: the candidate that survives the walk fails the equality check and the answer is minus one.

## 1898. Maximum Number of Removable Characters

Two strings and a list of removable indices, and the largest k such that removing the first k listed characters still leaves the pattern as a subsequence. Removing more can only hurt, so the counts that work are a prefix and the answer is its last element. Each test marks the first k positions, walks the string once and matches the pattern greedily.

Official examples answer 2, 1 and 0. The third is the case where even one removal breaks the pattern, which is the boundary at the bottom of the range.

## Why these two

The first is a last-true question whose test is itself a boundary search, which is why it uses the previous row's class inside this row's predicate. The second is a last-true question whose test is a scan over a string, so it shows that the cost of a test is part of the reading. Between them the row covers a test that is logarithmic and a test that is linear, on the same loop.

## Where to read next

- [1608](../solutions/special-array-with-x-elements-greater-than-or-equal-x-1608.md)
- [1898](../solutions/maximum-number-of-removable-characters-1898.md)
- [Last true and first false](../notes/03-last-true-first-false.md)
- [Chapter 23](../README.md)
