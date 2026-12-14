# What the lesson code promises

[Backtracking](../README.md) | [Repository root](../../README.md)

## The methods

The lesson class holds six entry points. Three of them write every different order of a multiset, one by sorting and skipping, one by swapping with a set of values already tried in a slot, and one from how many copies of each value are left. Two more answer the count: the multinomial number of different orders, and n factorial on its own, which the count is built from.

Each of the three searches returns a result record holding the orders it found, the number of calls it made, and the most values it placed at once. The calls and the depth are there so a reader can see the shape of the search, and so the tests can hold that shape still while the answers are checked against a fourth method that has no skip rule at all.

## The limits

The three searches accept at most eight values, because a multiset of eight values already has up to forty thousand three hundred and twenty plain orders and the list is what grows. A longer array is refused with an illegal argument error rather than answered slowly, and a null array is refused the same way. The count methods accept a size from zero to twenty, because twenty factorial, which is 2432902008176640000, still fits in a long and twenty one does not.

The empty multiset is allowed and gives one order, the empty one, and the count of it is one. That follows from the same rule the search uses everywhere: a level with no free copy records what it has, and zero factorial is one.

![Diagram: What a call promises](../diagrams/unique-permutations-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values with repeats"] --> B["At most eight values"]
 B --> C["A copy is searched"]
 C --> D["Orders, calls and depth"]
 D --> E["The caller array is unchanged"]
 E --> F["Bad input is refused"]
```

</details>

## What is not promised

The sequence of the answers inside the list is not part of the promise. The sorted form writes the orders in the order its picks reach them, the swap form in the order its swaps reach them, and the counting form in the order of the distinct values, and the three lists are the same set in a different sequence. The tests compare them as sorted text for that reason.

The searches also do not promise to be fast on eight values, only to be correct and to stop. A problem that needs the number of orders for a large multiset asks the count method instead, which never builds a list.

## The practice classes

The three practice classes carry their own small promises. The difference class returns the total distance between two arrangements of the same letters and refuses strings of different lengths. The swap class returns the largest number one swap can make, and it also holds a pair-by-pair method the tests use on short inputs. The similarity class returns the fewest swaps between two arrangements of the same word, refuses words that are not anagrams, and carries a slow walk over every swap for short words.
