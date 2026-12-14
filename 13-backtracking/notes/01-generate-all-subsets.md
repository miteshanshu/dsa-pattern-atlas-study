# Generate All Subsets

[Backtracking](../README.md) | [Repository root](../../README.md)

## Two ways to make every subset

A subset is a choice, for every item, of whether to keep it. The PDF row is Generate All Subsets and names two techniques: Pick / Not Pick and Include / Exclude. Both make every subset of an array, and they differ in where the answer is kept. Pick / Not Pick decides at every index and keeps a subset at each leaf of the decision tree. Include / Exclude keeps the current list at every call and then tries every later index as the next item.

The lesson uses an array of small integers. The class `SubsetGeneration` has `pickNotPick(int[])` and `includeExclude(int[])`. Both return the subsets in the order the recursion found them, with the number of calls and the deepest chain of calls.

![Diagram: Generate All Subsets](../diagrams/01-generate-all-subsets.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Decide about one item"] --> B
 B["Keep it or leave it out"] --> C
 C["Every item decided"] --> D
 D["One subset at a leaf"] --> E
 E["Copy the current list"] --> F
 F["2 to the n subsets"] --> G
 G["Check the count with a mask"]
```

</details>

## The decision tree for 1, 2 and 3

For three items the pick or not pick recursion makes 15 calls, keeps 8 subsets and reaches a depth of 3. The subsets come out in this order: the empty list, then 3, then 2, then 2 and 3, then 1, then 1 and 3, then 1 and 2, then all three. Every subset of the array appears once.

The same array through the include or exclude loop makes 8 calls, keeps 8 subsets and also reaches a depth of 3. The order is different: the empty list, then 1, then 1 and 2, then all three, then 1 and 3, then 2, then 2 and 3, then 3. Every subset appears once as well.

The two orders are worth keeping apart. The first is the order of counting in binary with the lowest bit on the last item. The second is the order of a walk that extends the current list and then shortens it again.

## What one call means in each form

- In the pick or not pick form a call decides about one index. The answers live at the leaves, so a call that is not a leaf keeps nothing.
- In the include or exclude form a call is one subset. The current list is copied at every call, and a loop then tries every later index as the next item.

For four items the pick form makes 31 calls and the include form makes 16, and both keep 16 subsets. The pick form pays for a full binary tree, in which half of the calls are leaves. The include form pays once per subset.

## Copy the current list

A recursion that adds the current list to the answer without copying it keeps the same list many times. The method `pickNotPickWithoutCopy` shows this on purpose. For three items it returns 8 entries, but all 8 entries are the same list, and that list is empty when the recursion ends. The demo prints entries=8 distinct=1 value=[]. The copy is what makes a leaf's answer independent of later changes to the list.

## Counting without making the subsets

`countByMask(int)` returns 2 to the power of n by shifting 1 left. It is the cheapest check on any subset recursion. The number of subsets must match it. For n items the pick form must make 2^(n+1) - 1 calls, and the include form must make exactly 2^n.

## The trace of a small array

The method `trace(int[])` writes the decisions for a small array. For 1 and 2 it gives ten lines: not pick 1, not pick 2, subset empty, pick 2, subset 2, pick 1, not pick 2, subset 1, pick 2, subset 1 and 2. Reading the trace is the quickest way to see why the leaves are the subsets and why the order is the binary order.

## Cost and limits

Both forms take time proportional to the number of subsets times the size of a subset, because every subset is copied. The lesson refuses an array longer than 16 items, since 2 to the 16 is 65536 subsets and the answer is already large. The deepest chain of calls is n + 1 for both forms, so the stack is safe for every array the lesson accepts.

## The three practice problems

- Easy 1534 Count Good Triplets chooses three increasing indices with the include or exclude loop and a fixed size of three.
- Medium 784 Letter Case Permutation makes a pick or not pick choice for every letter between its two forms, and a digit has one branch.
- Hard 1994 The Number of Good Subsets turns the ten primes up to 30 into ten bits and counts subsets by masks over those bits.

## Edges worth knowing

- The empty array has exactly one subset, the empty list, and both forms make one call for it.
- Subsets of an array with repeated values are still distinct as index choices, so 1 and 1 has four subsets and two of them look the same.
- The subsets of exactly k items are the include or exclude loop with a stop at k.
- The order of the subsets is not sorted and is not part of an answer unless a problem asks for it.
- A problem that asks only for a count does not need the subsets at all, and a mask count is then enough.
