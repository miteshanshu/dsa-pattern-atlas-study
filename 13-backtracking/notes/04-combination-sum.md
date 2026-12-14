# Combination Sum

[Backtracking](../README.md) | [Repository root](../../README.md)

## The decision at every candidate

The row of the PDF is Combination Sum and its techniques are Pick or Not Pick and Reuse Elements: the candidates are walked in one fixed order, and at each index the recursion either takes that candidate or leaves it out. Taking a candidate adds it to a running sum and keeps the same index, so a candidate may be taken as often as the sum allows. Leaving it out moves to the next index, so the candidates are always visited in one order and the same multiset is never built twice.

The row of the chapter before this one, Generate Subsequences, made one decision per character of a text and kept every answer at a leaf. Here the recursion stops early: a partial sum that reaches the target is an answer, and a partial sum that passes the target or runs past the last candidate is a dead end.

![Diagram: Combination Sum](../diagrams/04-combination-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pick a candidate"] --> B
 B["Add it to the sum"] --> C
 C["Same index again"] --> D
 D["Or move to the next index"] --> E
 E["Stop at the target"] --> F
 F["Every multiset once"]
```

</details>

## The two rules that make it correct

Two rules carry the whole search. The first is that the take branch keeps the same index, which is what allows 2 to appear twice in 2, 2, 3. The second is that the skip branch moves forward and the take branch never goes back, so every combination is built in non-decreasing index order, and a combination like 3, 2 can never appear. Together the rules mean every multiset of candidates that sums to the target is built exactly once.

The skip branch also carries a small optimisation that costs nothing: once the skip branch has been taken at an index, the recursion never takes that same candidate again at a later index, because the candidates are walked once from left to right.

## What the lesson code does

`CombinationSum.withReuse(int[], int)` returns every combination, with every candidate usable many times. `CombinationSum.withoutReuse(int[], int)` uses the same shape with one change, the take branch moves to the next index, and returns the combinations that use each candidate at most once. `CombinationSum.countWithReuse(int[], int)` counts the same answers without building any of them, by walking the candidates and adding the number of ways to reach every amount. `CombinationSum.trace(int[], int)` prints the decisions of the search for one small case, which is the fastest way to see the two branches.

The lesson keeps the answers as `List<List<Integer>>`, and every answer is a new list, so a caller may keep it after the call returns. The limits are stated in the code: at most 8 candidates, and a target from 0 to 60. Anything outside those limits throws `IllegalArgumentException`, because the number of answers grows past what a lesson run should build.

## The case the PDF asks for

For the candidates 2, 3, 6 and 7 and the target 7 the answers are 2, 2, 3 and 7. The search makes 55 calls and reaches a depth of 4, which is one call for every candidate plus the call that finds 2, 2, 3. With reuse switched off the only answer is 7, because 2, 2, 3 uses the candidate 2 twice.

For the candidates 2, 3 and 5 and the target 8 the answers are 2, 2, 2, 2, then 2, 3, 3, then 3, 5, which is three answers. The count without building them is 3 as well.

## Cost

The depth of the search is at most the target divided by the smallest candidate, plus one, because every take branch adds at least the smallest candidate to the sum. The number of calls is bounded by the number of nodes of that tree, which for the limits of this lesson stays inside a few thousand for the cases the tests use. The count without building answers costs one pass over the candidates for every amount up to the target, so it is the number of candidates times the target, and it uses one array of that size.

## What to read next

The [invariant](../explanations/combination-sum-invariant.md) page argues why every multiset appears once, the [contract](../explanations/combination-sum-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/combination-sum-orders.md) page puts this order next to two other ways to reach the same answers. The [ledger](../worked-examples/combination-sum-ledger.md) follows one small case call by call.
