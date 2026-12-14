# Generate Subsets

[Recursion](../README.md) | [Repository root](../../README.md)

## The include side can say no

A subset keeps some of the items of a set and drops the rest, and the order of the items does not matter. The list `1 2 3` has eight subsets. The previous lesson, [Generate Subsequences](10-generate-subsequences.md), built them with one question per item and two calls that always both ran. This lesson looks at what changes when the include side is allowed to refuse. A call for an item asks: may I include this item? If the answer is yes, the call includes it, calls for the next item and takes it back out. In both cases the call then excludes the item and calls for the next item. A refusal means that a whole branch of calls is never made.

The plain form refuses nothing. For `1 2 3` it reaches `1 2 3`, `1 2`, `1 3`, `1`, `2 3`, `2`, `3` and the empty subset, written `-`, with 15 calls. The class `IncludeExclude` has this form as `all`, and three other forms that this lesson explains.

## Three forms of the same idea

- The plain form: a call decides one item, and the subset is recorded when the items run out. It makes `2^(n + 1) - 1` calls.
- The loop form: a call records the subset it holds at once, then includes each later item in turn and calls for the item after it. Every call is a subset, so it makes exactly `2^n` calls. For `1 2 3` the subsets come as `-`, `1`, `1 2`, `1 2 3`, `1 3`, `2`, `2 3`, `3`. The method is `recordEveryCall`.
- The form for repeated values: sort the items, include an item and go on to the next one, and when excluding an item skip every copy of its value. For `1 2 2` it reaches `1 2 2`, `1 2`, `1`, `2 2`, `2` and `-`. There are 6 and not 8, because the plain form would list `1 2` twice and `2` twice. The method is `distinct`.

![Diagram: Generate subsets](../diagrams/11-generate-subsets.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call for the item at i"] --> B
 B["No items left: record"] --> C
 C["May the item be included?"] --> D
 D["Yes: include, call, take it out"] --> E
 E["Exclude it and call for the next"]
```

</details>

## Refusing on a sum

The guarded form is `withSum`. It lists the subsets of positive items whose sum is exactly a target. The include side refuses an item that would take the sum past the target, because every item is positive and the sum could never come back down. A call that reaches the target records the subset at once and stops, since adding more items would pass it. For the items `1 2 3 4` and the target 5, the plain form would make 31 calls, and this form makes 22 and finds `1 4` and `2 3`. For the target 0 it makes 1 call and finds the empty subset. For the target 11, which is more than the sum of all the items, nothing is ever refused, so it makes all 31 calls and finds nothing.

## What the task asks

The PDF row is Generate Subsets, and it names one technique, Include / Exclude Recursion. This row adds one new tested template, in the guide [Include / Exclude Recursion](../../patterns/include-exclude-recursion.md). The earlier guide [Subset enumeration](../../patterns/subset-enumeration.md) treats the same family from the side of enumeration, the guide [Pick / Not Pick](../../patterns/pick-not-pick.md) covers the plain form, and the guide [Recursive branching](../../patterns/recursive-branching.md) covers calls that make more than one call. Three questions guide this lesson.

1. How do the plain, loop and repeated-value forms differ in calls and in the order of the subsets?
2. What must the include side check, and what does a refusal save?
3. How does a call undo an include, and why must it?

## Undoing an include

As in the previous lesson, the included items live in one shared list. A call that includes an item adds it to the end, and removes it when the call for the next item returns, before the exclude call runs. In the loop form the same rule holds inside the loop: each pass adds one item, calls, and removes it. A call that forgets to remove leaves the item in the list for every later call, and the later subsets all contain an item that was meant to be excluded. Each record is a copy, because the list changes after the record. Problem 1601 shows the same rule with numbers: a request moves an employee between two buildings, and the call moves the employee back before the next call.

## Repeated values

With the items `1 2 2` the plain form lists `1 2` twice, because it can include either `2`, and it lists `2` twice. The form for repeated values removes that. It sorts the items first, so equal values are next to each other. Including an item goes on to the next item, so `1 2 2` can take the first `2` and then the second. Excluding an item jumps past all the copies of its value, so a subset that leaves out the first `2` cannot take the second. A subset then takes a prefix of each run of equal values, and each distinct subset is made once. The call count for `1 2 2` is 11, and the plain form makes 15.

## Where it shows up in practice problems

When a problem asks for the best, the count or the list over subsets of at most about 16 items, the method fits. When an item has a cost or a limit, the include side tests it, and when the choice changes some state, the call undoes the change. The practice set has three problems: 1239 joins words that share no letter, 1601 picks transfer requests that keep every building balanced, and 2706 is a weaker fit that chooses two chocolates within a budget.

## Mistakes worth naming

- Recording the shared list and not a copy of it.
- Not taking the included item out before the exclude call.
- Using the loop form and recording only at the end, which loses the subsets that are not full.
- Forgetting to sort before the form for repeated values, so equal values are not next to each other.
- Skipping the copies on the include side and not on the exclude side.
- Refusing an item on a sum when the items can be negative, because the sum could come back.

## Habits that keep it correct

- Say what the position, the list and the carried state mean at the start of a call.
- Write the base case first.
- Put the refusal test on the include side only.
- Pair every change before the include call with its undo before the exclude call.
- Count the calls for 3 items by hand before trusting a larger run.

## Questions to answer before moving on

- Why does the loop form make exactly `2^n` calls?
- Which subsets of `1 2 2` does the plain form list twice?
- Why is it safe to refuse an item that passes a target of positive items?
- How many calls does `withSum` make for `1 2 3 4` and the target 5?
- What does a call in problem 1601 undo?

## Where to go next

Read [why the forms reach every subset once](../explanations/generate-subsets-proof.md), the [contract of the classes](../explanations/generate-subsets-contract.md), and the [comparison of the forms with a loop over masks](../comparisons/generate-subsets-versus-loop.md). Then follow the [worked ledger](../worked-examples/generate-subsets-ledger.md) and solve the [practice set](../problem-sets/generate-subsets-practice.md): 2706, 1239 and 1601. The guide [Include / Exclude Recursion](../../patterns/include-exclude-recursion.md) holds the tested template. The previous lesson is [Generate Subsequences](10-generate-subsequences.md).
