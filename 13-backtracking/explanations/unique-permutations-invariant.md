# Why each different order appears exactly once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

For a multiset of values, all three forms write every different order once and nothing else. The plain search over copies would write each different order once for every way of arranging the equal copies among themselves, which is the product of their factorials.

The argument has the same two halves as for different values. Everything written is an order of the multiset, because a value is placed only while a copy of it is free. Every different order is written, because following an order through the search chooses, at each slot, the value the order puts there, and a copy of that value is free at that moment.

![Diagram: One order, one path](../diagrams/unique-permutations-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A different order"] --> B["Its first value has a free copy"]
 B --> C["The search takes that copy"]
 C --> D["Equal copies are interchangeable"]
 D --> E["Only one copy is ever taken first"]
 E --> F["The path is unique"] --> G
 G["The order is written once"]
```

</details>

## What stops the extra paths

Without a rule, an order with two equal values has two paths, because the search can reach the first slot through either copy. Each form closes that in its own way.

The sorted form makes the copies interchangeable by ordering them: a copy may not be taken while an equal copy before it is free, so the copies are always taken left to right and only one of the two paths survives. The swap form closes it at the level where the choice happens, by refusing a value it has already tried in that slot. The counting form closes it before the question can arise, because it never has two separate copies to choose between, only a count.

## Why the rule does not lose an order

A rule that drops paths is only safe if it drops every duplicate path and no unique one. Two paths for the same order differ first at a slot where they place equal values, so they are exactly the pair the rule refuses: the sorted form refuses the later copy while the earlier one is free, the swap form refuses the value it has already tried there. Any order has one path that takes the copies in their sorted order, and that path is never refused, which is why nothing is lost.

## What this does not cover

The argument says nothing about how many orders there are, which is the multinomial count the lesson computes, and nothing about the order of the answers inside the list, which is not promised. It also says nothing about values that are equal by some other rule than equality, such as letters that differ only in case, which is a different problem.
