# Generate Subsequences

[Recursion](../README.md) | [Repository root](../../README.md)

## One question per item

A subsequence keeps some of the items of a list, in their original order, and drops the rest. The list `1 2 3` has eight of them: `1 2 3`, `1 2`, `1 3`, `1`, `2 3`, `2`, `3`, and the empty one. The pick or not pick method builds them with one question per item: do I keep this item, or leave it out? A call is given the position of the item it must decide and the items kept so far. It keeps the item and calls itself for the next position. When that call has returned, it takes the item back out and calls itself for the next position again. When the position is past the last item, the kept items are one subsequence, and the call records it.

The order in which the class reaches the subsequences follows from that: the call that keeps an item comes first. For `1 2 3` the order is `1 2 3`, `1 2`, `1 3`, `1`, `2 3`, `2`, `3` and the empty one, which is written `-` in the traces. The first subsequence keeps everything and the last one keeps nothing.

## Counting the calls

Every call for a position before the end makes two calls, and every call at the end makes none. With `n` items that is a tree in which each level has twice as many calls as the one above it. The level of the call for position 0 has 1 call, the next has 2, and the level past the last item has `2^n` calls, which are the `2^n` subsequences. All the levels together have `2^(n + 1) - 1` calls. For 3 items that is 15 calls and 8 subsequences, and for 16 items it is 131071 calls and 65536 subsequences. The count grows with every item, so the class accepts at most 16 items.

![Diagram: Generate subsequences](../diagrams/10-generate-subsequences.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call for the item at position i"] --> B
 B["Past the last item: record the path"] --> C
 C["Otherwise keep the item"] --> D
 D["Call for position i + 1"] --> E
 E["Take the item back out"] --> F
 F["Call for position i + 1 again"]
```

</details>

## What the task asks

The PDF row is Generate Subsequences, and it names one technique, Pick / Not Pick. This row adds one new tested template, in the guide [Pick / Not Pick](../../patterns/pick-not-pick.md). The earlier guide [Subset enumeration](../../patterns/subset-enumeration.md) treats the same family from the side of enumeration, and the guide [Recursive branching](../../patterns/recursive-branching.md) covers calls that make more than one call. This lesson looks at the decision in each call and at what the call must undo. Three questions guide it.

1. Why does one question per item reach every subsequence once?
2. How many calls does the method make, and what can cut them?
3. What must a call undo before it asks the second question?

## Undoing the choice

The kept items live in one list that all the calls share. A call that keeps an item adds it to the end of the list, and the call for the next position sees the item. When that call returns, the list is the same as before it was called, so the kept item is the last one, and the call removes it. Only then does the second call run, and the list is back to what the call was given. A call that does not remove the item would leave it in the list for the second call, which would then record subsequences that contain an item that was meant to be left out. The recorded subsequence is a copy of the list, because the list keeps changing after the record.

## Stopping a call early

The class also has `pickExactly`, which wants only the subsequences with exactly `k` items. It stops a call in two cases besides the end: the list already has `k` items, so the call records it, and the items left are too few to reach `k` even if all are kept, so the call stops without a record. For 4 items and `k = 2` that reduces the calls from 31 to 19. The six subsequences found are `1 2`, `1 3`, `1 4`, `2 3`, `2 4` and `3 4`. For `k = 0` it makes 1 call, and for `k = 5` with 4 items it makes 1 call as well, and finds nothing.

## Where it shows up in practice problems

When a problem asks for the best, the count or the list over all subsets of at most about 16 items, the method fits. When the items have limited use, such as letters that can be spent once, the call that keeps an item spends something and gives it back when it returns. The practice set has three problems: 2044 counts subsets by their OR, 1255 picks words to spell with limited letters, and 401 is a weaker fit that picks which LEDs are on.

## Mistakes worth naming

- Recording the shared list and not a copy of it.
- Not taking the kept item out before the second call.
- Forgetting the base case at the end of the items.
- Counting the empty subsequence by accident, or leaving it out by accident.
- Using the method for more items than about 20, where `2^n` is too many.
- Keeping a limited resource spent after the call returns.

## Habits that keep it correct

- Say what the position and the list mean at the start of a call.
- Write the base case first.
- Pair each change before the first call with its undo before the second.
- Count the calls for 3 items by hand before trusting a larger run.
- Prune only with a test that is true for every call it cuts.

## Questions to answer before moving on

- Why does a list of 3 items have 15 calls?
- Which subsequence is reached first, and which is reached last?
- What would be recorded if the kept item were not taken out?
- Why does `pickExactly` make only 19 calls for 4 items and `k = 2`?
- Why is 16 the limit of the class?

## Where to go next

Read [why the method reaches every subsequence once](../explanations/generate-subsequences-proof.md), the [contract of the classes](../explanations/generate-subsequences-contract.md), and the [comparison with a loop over masks](../comparisons/generate-subsequences-versus-loop.md). Then follow the [worked ledger](../worked-examples/generate-subsequences-ledger.md) and solve the [practice set](../problem-sets/generate-subsequences-practice.md): 401, 2044 and 1255. The guide [Pick / Not Pick](../../patterns/pick-not-pick.md) holds the tested template. The previous lesson is [Recursive Binary Search](09-recursive-binary-search.md).
