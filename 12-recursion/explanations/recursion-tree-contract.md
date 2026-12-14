# The contract of the lesson class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the contract](../diagrams/recursion-tree-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["RecurrenceTrees: shape and n"] --> B
 B["Output: calls, height, work, levels"] --> C
 C["Bad input is rejected"] --> D
 D["Template: any rule of child sizes"] --> E
 E["Nothing outside is changed"]
```

</details>

## What RecurrenceTrees promises

- The method `profile(shape, n)` runs the recursion of the shape for size n and returns a `Profile` with the calls, the height, the total work and the work of each level from the root down.
- LINEAR, NESTED and FIBONACCI accept n from 0. HALVING and SPLIT accept n from 1. Any other n, a missing shape, or an n above `limit(shape)` throws `IllegalArgumentException`.
- The limits are 2000 for LINEAR and NESTED, 100000 for HALVING and SPLIT, and 30 for FIBONACCI.
- The work of a call is 1 for LINEAR, HALVING and FIBONACCI, n for NESTED, and n for a SPLIT call with n of 2 or more and 0 for a SPLIT leaf.

## What RecurrenceTemplate promises

- A `Rule` gives the sizes of the children of a call of size n and the work of the call.
- The method `profile(n, rule)` runs the recursion. The method `profileByLevels(n, rule)` gets the same answer with a queue and no recursion.
- A child size must be from 0 to n - 1, or the call throws `IllegalArgumentException`. So does a negative n or a missing rule.
- A run of more than 5000000 calls throws `IllegalStateException`, so a rule that branches too much stops.

## What the problem classes promise

- The method `isSymmetric` of `SymmetricTree` takes the root of a tree of 1 to 1000 nodes with values from -100 to 100 and says whether it is a mirror of itself. It does not change the tree.
- The method `countNodes` of `CountCompleteNodes` takes the root of a complete tree of 0 to 50000 nodes and returns the number of nodes. It reads only the spines and does not visit every node. The field `steps` counts the nodes on the spines.
- The method `makeLargestSpecial` of `SpecialBinary` takes a special string of length 1 to 50 and returns the largest string that can be made by swapping consecutive special parts.

## What the classes do not promise

- They do not check inputs outside the official limits, apart from the lesson classes above.
- A tree that is not complete gives a wrong count in 222, and a string that is not special gives nothing in 761.
- The method names follow the official problem names, but the saved official data has no Java method templates, so no online verdict is claimed.
- The standalone natives use no class of the module.
