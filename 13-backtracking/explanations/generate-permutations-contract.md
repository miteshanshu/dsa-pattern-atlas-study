# What the lesson code promises

[Backtracking](../README.md) | [Repository root](../../README.md)

## The methods

The lesson class holds five entry points. Two of them build every order of a set of values, one by swapping and one by marking used values. Two of them build every different order when values may repeat, again by swapping and by marking. The fifth answers how many orders n different values have.

Each of the four searches returns a result record holding the orders it found, the number of calls it made, and the most values it placed at once. The calls and the depth are there so a reader can see the shape of the search, and so the tests can hold the shape still while the answers are checked against a second method.

## The limits

The four searches accept at most eight values, because eight values already give forty thousand three hundred and twenty orders and every larger set costs eight times more. A longer array is refused with an illegal argument error rather than answered slowly. A null array is refused the same way. The count method accepts a size from zero to twenty, because twenty factorial still fits in a long and twenty one does not.

The empty set is allowed and gives one order, the empty order. That is the same rule the search follows everywhere: a level with no free value records what it has. The set of values is never changed by the caller's array being reused, because every search works on a copy.

![Diagram: What a call promises](../diagrams/generate-permutations-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An array of values"] --> B
 B["At most eight values"] --> C
 C["A copy is searched"] --> D
 D["Orders, calls and depth"] --> E
 E["The caller's array is unchanged"] --> F
 F["Bad input is refused"]
```

</details>

## What is not promised

The order of the answers inside the list is not part of the promise. The swap form writes the orders in the order its swaps reach them, the used-array form writes them in the order its picks reach them, and the two lists are the same set in a different sequence. The tests compare the two as sorted text for exactly that reason, and the demo prints both lists side by side so the difference is visible rather than hidden.

The searches also do not promise to be fast on a set of eight values; they promise to be correct and to stop, and the row that needs speed on a large n is a different row, where the answer is a count rather than a list.

## The practice classes

The three practice classes carry their own small promises. The DI string class returns an arrangement of zero to n that follows every step, and it also holds a checker the tests use. The gap class returns an arrangement of one to n whose neighbour gaps take exactly k sizes, with a checker for both facts. The counting class returns a count modulo one billion and seven, refuses more than two hundred steps, and carries a slow count for short strings that the tests compare against.
