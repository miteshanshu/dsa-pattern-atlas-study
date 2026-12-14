# Generate Permutations

[Recursion](../README.md) | [Repository root](../../README.md)

## Orderings, and two ways to keep track

A permutation uses every item once, and the order matters. The list `1 2 3` has six permutations. The two earlier lessons chose a part of the items, [Generate Subsequences](10-generate-subsequences.md) and [Generate Subsets](11-generate-subsets.md). This lesson uses all the items, so a call must decide which item goes in the next position, and that item must not have been used in this path. The lesson shows the two ways the PDF row names. The first is swapping: the items live in one array, and a call swaps each later item into its position. The second is the used array: a path grows one item at a time, and a flag marks each item that the path holds.

Both forms reach the same permutations with the same number of calls. For 3 items that is 16 calls and 6 permutations. The swapping form reaches `1 2 3`, `1 3 2`, `2 1 3`, `2 3 1`, `3 2 1`, `3 1 2`. The used-array form reaches `1 2 3`, `1 3 2`, `2 1 3`, `2 3 1`, `3 1 2`, `3 2 1`. The last two differ, because a swap moves items that sit later in the array.

![Diagram: Generate permutations](../diagrams/12-generate-permutations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call fixes the next position"] --> B
 B["Swapping: swap an item in"] --> C
 C["Used array: take an unused item"] --> D
 D["Call for the next position"] --> E
 E["Undo, then try the next item"]
```

</details>

## Swapping

The swapping call is given an index. The items before the index are already fixed. The items from the index to the end are the ones still free, in some order. The call swaps each free item, one at a time, into the index, calls for the next index, and swaps back. When the index reaches the end, the whole array is one permutation, and the call records a copy. The swap back matters: it puts the array exactly as the call received it, so the next free item is swapped into the same state. The class `Permute` has this form as `bySwapping`, and the class `SwappingTemplate` is the standalone template in the guide [Swapping permutations](../../patterns/swapping-permutations.md).

## The used array

The used-array call extends a path. It tries each item in turn. If the item is marked used, the path already holds it, so the call goes on to the next item. Otherwise it marks the item, adds it to the path, calls, removes it and clears the mark. When the path holds every item, the call records a copy. The items come out in the order of their positions. The class `Permute` has this form as `byUsedArray`, and the class `UsedArrayTemplate` is the template in the guide [Used-array permutations](../../patterns/used-array-permutations.md).

## Counting the calls

At the top there is 1 call. It makes n calls, and each of those makes n - 1 calls, and so on. So the calls at depth `k` are `n! / (n - k)!`, and the total for `n` items is the sum of these for `k` from 0 to `n`. For 3 items that is 1 + 3 + 6 + 6 = 16. For 8 items it is 109601, and the class was run to confirm it. The leaves are `n!` of them, and the calls waiting at one time are at most `n + 1`. So `MAX_ITEMS` is 8 in this module: 8 items make 40320 permutations, and 9 items would make 362880.

## Repeated values

With the items `1 1 2` both forms above list 6 permutations, and each distinct one appears twice. Each form has its own way to avoid that.

- The swapping form keeps a set of the values it has already swapped into this position, and swaps a value in only once. No sorting is needed.
- The used-array form sorts the items first. It skips an item that equals the one before it when the one before it is not used. That forces equal copies to be used from left to right, so each distinct permutation is made once.

For `1 1 2` both give `1 1 2`, `1 2 1`, `2 1 1`, in 9 calls, against 16 for the plain forms. The two forms need not give the same order in general, so the tests compare the distinct forms with a loop that steps from one permutation to the next.

## Refusing an item

As in the previous lesson, a call may refuse an item, and the refusal cuts the whole branch. Problem 996 refuses an item whose sum with the item just placed is not a perfect square. Problem 2231 swaps only a digit of the same parity into a position. The refusal tests sit in the loop of the call, before the swap or the mark.

## What the task asks

The PDF row is Generate Permutations, and it names two techniques, Swapping and Used-Array Tracking. Each gets its own guide and its own tested template. Both labels are also named by a later row, 13.07, which this row does not review. Three questions guide this lesson.

1. What does a call own, and what must it give back before it returns?
2. How many calls do the forms make, and why?
3. How does each form avoid repeating a permutation when the values repeat?

## Mistakes worth naming

- Recording the array and not a copy of it.
- Forgetting to swap back, so the next item is swapped into a changed array.
- Forgetting to clear the used flag.
- Using the used array on repeated values without sorting first.
- Skipping a copy when the one before it is used, which loses permutations.
- Calling the swapping form's order the same as the order of the used array.
- Using more than about 9 items and being surprised by the count.

## Habits that keep it correct

- Say what is fixed, what is free and what a call must undo, before you write the loop.
- Write the base case first.
- Put a refusal test in the loop, before the change.
- Count the calls for 3 items by hand before trusting a larger run.
- Compare with a loop that makes permutations in another way.

## Questions to answer before moving on

- What is true of the array at the start of a swapping call?
- Why does the swap back put the array in the state the call received?
- How many calls do 4 items make in the swapping form?
- Why must the used-array form for repeated values sort first?
- What does problem 996 refuse, and what does that save?

## Where to go next

Read [why the forms reach every permutation once](../explanations/generate-permutations-proof.md), the [contract of the classes](../explanations/generate-permutations-contract.md), and the [comparison of swapping, the used array and a loop](../comparisons/generate-permutations-versus-loop.md). Then follow the [worked ledger](../worked-examples/generate-permutations-ledger.md) and solve the [practice set](../problem-sets/generate-permutations-practice.md): 1079, 996 and 2231. The earlier guide [Permutation enumeration](../../patterns/permutation-enumeration.md) treats the same family from another side. The previous lesson is [Generate Subsets](11-generate-subsets.md).
