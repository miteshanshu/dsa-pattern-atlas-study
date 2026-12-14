[Backtracking](../README.md) | [Repository root](../../README.md)

# Why every balanced string appears once

## The claim

The walk records every string of n opening and n closing brackets whose prefixes never close more than they open, and it records each of them once.

![Diagram: One string, one path](../diagrams/balanced-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A balanced string of n pairs"] --> B["Every prefix opens at least as many"]
 B --> C["Never more than n opens"]
 C --> D["So every choice passes the counters"]
 D --> E["The walk takes that one path"]
 E --> F["Recorded once, and no other"]
```

</details>

## Why no answer is lost

Take a balanced string and read it from the left. Its prefixes never close more than they open, which is exactly the rule the second counter applies, and it never holds more than n opening brackets in all, which is the rule the first counter applies. So at every position of that string, the bracket it holds is a choice the counters allow, and the walk makes it. The walk ends when the builder holds two n brackets, which is where the string ends, so the string is recorded.

## Why nothing else is recorded

The walk records a string only when both counters have reached n. At that point the builder holds n openings and n closings, and every prefix of it passed the two rules as it was built, so it is balanced by definition. A string with too few closings never reaches the second counter's limit and is never recorded. A string that closes too early is refused before it is built.

## Why there is only one route

A string is a sequence of brackets, and the walk chooses one bracket per position. Two different sequences of choices give two different strings, so no string can be reached twice. The tree of choices is therefore in one to one correspondence with the strings it records, and the count of the leaves is the count of the strings.

## What this does not cover

The argument says nothing about the order the strings come out in, which follows the order the two choices are tried, and nothing about how many there are, which is the Catalan number. It also says nothing about a walk that keeps going past two n brackets, because that walk would record nothing at all: the length test is the only stop.

The argument depends on the two counters being read before the choice is made. A version that places the bracket first and tests the string afterwards records the same strings, and it also carries every illegal prefix on the way, which is what the comparison page measures.
