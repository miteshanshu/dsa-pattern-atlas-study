[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the min stack row

## What these two problems use from the row

This row carries a running summary beside a stack so a second question can be answered in one step. The two practice problems keep the same habit in other clothes: one halves an array by taking a minimum or a maximum of each pair, and the other counts how many numbers share a frequency instead of scanning for it.

Neither problem asks for a min stack, so neither takes the row's own question as its practice slot. Each one is here because it keeps a summary up to date as the data changes.

## 2293. Min Max Game

An array whose length is a power of two is halved repeatedly: the even positions of the new array take the minimum of a pair and the odd positions take the maximum, until one value is left.

- The official examples answer `1` for eight values and `3` for a single value.
- The edges are a pair, a four value array, and an array where every value is equal.
- The page is [Min Max Game](../solutions/min-max-game-2293.md).

## 2671. Frequency Tracker

A structure takes numbers, removes one copy of a number, and answers whether any number currently has a given frequency. One map counts each number and a second map counts how many numbers have each count, so a frequency question is a lookup.

- The official examples answer `true` after two adds, `false` after an add and a delete, and `false` then `true` around a single add.
- The edges are a delete of a number that was never added, a number removed down to zero, and a frequency of zero.
- The page is [Frequency Tracker](../solutions/frequency-tracker-2671.md).

![Diagram: what each practice problem keeps](../diagrams/ms-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2293 halves the array"]
 A --> B["2671 counts frequencies"]
 B --> C["Both keep a running summary"]
```

</details>

