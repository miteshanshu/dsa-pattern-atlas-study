# Why the forms reach every subset once

[Recursion](../README.md) | [Repository root](../../README.md)

## The invariant of the plain form

At a call for position `i`, the list holds exactly the items from positions 0 to `i - 1` that were included, in order, and nothing else. At the first call the list is empty. The include call adds the item at `i`, and its list is the included items from 0 to `i`. The call removes the item when the include call returns, which is correct because that call leaves the list as it found it, and the exclude call gets the list it was given. So the claim holds for both children. A path from the first call to a call at position `n` makes one choice per position, and two different paths differ in some choice, so every subset of the positions is reached once.

## The loop form

A call of the loop form holds a subset and a start position. It records the subset, and then for each position from the start to the end it includes that item and calls with the start one past it. So the items of a subset are always included in increasing position order, and a subset is reached only by the call that holds all its items but the last, and the pass for its last item. Two different sets of positions differ at some first position, so they are reached by different passes. Every set of positions is reached, because the set minus its last item is reached, by induction on the size. There is one call for each subset, so `2^n` calls, and the calls waiting at one time are at most `n + 1`.

## The form for repeated values

After sorting, equal values form runs. In a run of `c` equal values, the form takes the first `j` copies for some `j` from 0 to `c`: including goes one copy on, and excluding jumps past the whole run. So a path has one choice of `j` per run, and different choices of `j` give different lists of values, so no list is made twice. Every list of values that is a subset of the multiset is made, because it takes some `j` copies of each value, and the path that takes `j` copies of each run makes it. The number of leaves is the product, over the runs, of one more than the run length, which is 2 times 3, so 6, for the run lengths 1 and 2.

## The guarded form

The include side refuses an item when the sum plus the item passes the target. All items are positive, so every subset that contains a refused item at that point has a sum above the target, and nothing is lost by refusing. A call that has the sum equal to the target records and stops. Any later item would make the sum larger than the target, so the only subset below this call that reaches the target is the one the call holds. A call that reaches the end of the items with a smaller sum records nothing. So each subset with the exact sum is recorded once. The tests compare the result with a loop over masks for 500 random item lists and targets.

## The proof for the practice problems

Problem 1239: a word that repeats a letter can never be part of a string with unique letters, so it is never included. A word that shares a letter with the words already included is refused. Letters are a bit mask, so the check is one `AND`. The call returns the longest total length from its word on, so the top call returns the best over all subsets of the words whose letters are disjoint.

Problem 1601: a list of requests is achievable when every building has net change zero. A call includes a request by moving one employee out of the first building and into the second, and it undoes that move before it returns. At the end of the requests the call checks every building. The call returns the most included requests, so the top call returns the best over all subsets of the requests.

Problem 2706: the call needs exactly two chocolates. It stops when none are needed, and when too few prices are left. The include side refuses a price above the money left. The call returns the smallest total over the pairs that fit.

![Diagram: the invariant](../diagrams/generate-subsets-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The list holds the included items"] --> B
 B["Include item i if it is allowed"] --> C
 C["Call for i + 1"] --> D
 D["Take item i out again"] --> E
 E["Exclude item i and call for i + 1"]
```

</details>

## What the forms do not prove

They do not prove that a refusal test is right. The tests compare each form with a loop over masks, but a wrong test that refuses too little only makes more calls, and a wrong test that refuses too much loses answers, which only the comparison with the oracle shows. They also say nothing about negative items for the guarded form, which the class rejects.
