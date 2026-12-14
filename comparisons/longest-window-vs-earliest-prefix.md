# Longest window versus earliest prefix

Both approaches scan contiguous ranges and can return a longest length without copying each candidate. They do not use the same reason for forgetting starts. A window eliminates starts that are permanently invalid. A prefix map retains a representative start for every equality key that may matter later.

[Source note](../04-arrays/notes/14-longest-subarray.md) | [Earliest-prefix guide](../patterns/earliest-prefix-boundary.md) | [Conditional-window guide](../patterns/monotone-valid-window.md)

## The shared starting point

A baseline fixes each start, extends its end and checks the requested predicate. It exposes the quadratic number of ranges and makes a useful independent small-input oracle. Both optimized choices avoid revisiting those starts individually, but the validity predicate and objective decide how.

For exact sums, write P[right]-P[left]=target. For at most k zeros, write zeroCount(left,right)<=k. The first is algebraic equality; the second is a monotone cost budget. The same word longest does not turn either into the other.

## Option one, nonnegative exact-sum window

Precondition: all values are nonnegative, with the full domain validated before shortcuts. If sum exceeds target, no future extension at the same left can lower it. Advance left until sum<=target, then compare nonempty width on equality. Keep leading zeros, because they preserve sum but improve length.

Time is Theta(n), including validation, and peak extra state is O(1). It is deterministic and uses less memory than a general prefix map. It deliberately rejects signed inputs. On [3,-2], target one, an overshoot at three can be repaired, so the discard proof fails. A negative target on a validated nonnegative array has no match.

## Option two, signed exact-sum prefix map

Precondition: an additive target equality and a length objective. Positivity and sorted order are unnecessary. Retrieve the earliest earlier boundary with prefix current-target; keep first occurrences using putIfAbsent. An earliest boundary dominates later equal-prefix starts for every fixed end.

Expected time is O(n) with suitable HashMap dispersion; worst-case auxiliary storage is O(n). Repeated prefixes may use fewer keys. The general method supports signed values, but needs more state than the valid nonnegative window. It seeds boundary zero, uses long totals and rejects impossible long targets before a potentially overflowing subtraction.

It does not solve arbitrary predicates merely by adding a map. A distinct-item condition or zero budget needs an appropriate state and proof. Frequencies answer counts rather than longest length. A minimum prefix answers maximum sum rather than target equality.

## Option three, at-most-zero budget window

Precondition: binary input and a nonnegative flip budget. Track zeros, restore zeros<=k, then maximize width. Adding items cannot remove existing zeros, so over-budget starts are permanently useless. The validity rule tolerates fewer than k zeros.

Time is Theta(n) and extra space O(1), including validation. This is the fit for [Max Consecutive Ones III, Medium 1004](../problem-sets/max-consecutive-ones-iii.md). It is not the same as exact numeric sum, and it cannot be repurposed unchanged for [Contiguous Array, Medium 525](../problem-sets/contiguous-array.md). In that problem equal zeros and ones become a repeated transformed prefix, so the map retains earliest balance boundaries.


![Diagram: longest window vs prefix](diagrams/longest-window-vs-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need a longest contiguous range"] --> B["Is its rule exact additive equality?"]
 B --> C["Signed values: retrieve earliest matching prefix"]
 C --> D["Nonnegative values: monotone sum window is also valid"]
 D --> E["Rule is at most k zeros: restore zero budget with a window"]
 E --> F["Rule is equal zeros and ones: earliest repeated balance"]
 F --> G["Choose by proof and objective, not keyword alone"]
```

</details>

[Editable diagram source](diagrams/longest-window-vs-prefix.mmd).

## Dry-run comparison on the same array

Use [0,1,0]. With exact numeric target one, the full range sums to one and length three is valid. With equal zeros and ones, the full range has two zeros and one one, so only length two is valid. With a zero-flip budget, only the singleton one qualifies, giving one. With one allowed zero flip, either adjacent pair qualifies, giving two.

The numeric prefix window, transformed-balance map and zero-budget window are each correct for a different one of these contracts. Their different answers are not a disagreement. The predicate changed.

## How I choose

First state contiguity, the output objective and the validity rule. Derive an equation or cost from that rule. Then ask if a discarded start can become valid later. If a future negative can repair a numeric overshoot, use a representation that keeps needed starts rather than losing them. For an exact equality and maximum length, the needed representative is an earliest prefix boundary.

If nonnegative sums or nondecreasing zero costs justify discarding invalid starts, use the corresponding window and explain equality handling separately. If neither proof applies, return to the baseline and identify more structure; do not force a memorized template. Sorting changes adjacency and is not a free preprocessing step.

## Checks and related work

The compiled [exact-sum class](../04-arrays/src/main/java/atlas/arrays/LongestTargetRanges.java), [balance class](../04-arrays/src/main/java/atlas/arrays/BalancedBinaryRanges.java) and [budget class](../04-arrays/src/main/java/atlas/arrays/ZeroBudgetWindows.java) are checked by [independent exhaustive tests](../04-arrays/src/test/java/atlas/arrays/LongestRangesTest.java). Null, empty inputs, repeated prefixes, zero plateaus, signed counterexamples, ties and long arithmetic are explicit cases. No online acceptance is claimed.

Compare the earlier [minimum-prefix versus frequency](prefix-minimum-vs-prefix-frequency.md) guide. It explains why maximum sum and target count choose other metadata. This checkpoint does not complete the later separate sliding-window, hashing or prefix-sum source topics. Official practice sources [525](https://leetcode.com/problems/contiguous-array/) and [1004](https://leetcode.com/problems/max-consecutive-ones-iii/) and the Java 17 HashMap contract ground the practical domains and qualified costs.
