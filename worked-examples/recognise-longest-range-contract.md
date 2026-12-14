# Recognise the longest-range contract

## Read the goal before choosing state

Suppose the array is [0,1,0]. A question asks for a longest contiguous range. That is still not enough information to choose an algorithm. I need the predicate that makes a range valid. These four complete questions lead to different answers without changing the input.

[Source note](../04-arrays/notes/14-longest-subarray.md) | [Decision comparison](../comparisons/longest-window-vs-earliest-prefix.md)

## Question one, exact sum one

The whole range [0,3) sums to one and has length three. All values are nonnegative, so an overshot start could be discarded safely, although no overshoot occurs in this example. The window keeps left zero while the sums become zero, one and one. Equality must retain the initial zero so the final length reaches three.

The generic earliest-prefix alternative also works: prefix values at boundaries zero through three are zero, zero, one and one. At the last boundary, the needed earlier prefix is zero, first at boundary zero, giving length three. This confirms that both mapped techniques can apply when their respective conditions hold.

## Question two, equal zero and one counts

This is the contract of [Contiguous Array, Medium 525](../problem-sets/contiguous-array.md). Interpret zero as minus one and one as plus one. Boundary balances become zero, minus one, zero, minus one. At boundary two, equal balance zero at boundary zero gives length two. At boundary three, equal balance minus one at boundary one gives another length two.

The full range is not balanced because it has two zeros and one one. A numeric exact-sum-one window would return three, correctly for question one but wrongly for question two. Recognition must change the representation before reusing the longest-prefix idea.

## Question three, no zero flips

This is [Max Consecutive Ones III, Medium 1004](../problem-sets/max-consecutive-ones-iii.md) with k=0. Track zeros. Reading the first zero immediately repairs the window to empty. Reading the one gives width one. Reading the final zero forces removal of the one and then that zero, ending empty again. The best recorded width stays one.

This window restores the inequality zeros<=0. It does not seek equal prefix balances or exact numeric sum one. The underlying cost counts zeros, so future right additions cannot repair an over-budget start.

## Question four, one zero flip

With k=1, read the first zero and the one, giving a valid width two. Reading the final zero creates cost two. Remove the first zero, leaving [1,3), width two and cost one. The answer is two. At most one does not require using the flip when a shorter all-one range is considered.


![Diagram: longest contract switch](diagrams/longest-contract-switch.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One array: 0, 1, 0"] --> B["Exact sum 1: whole range has length 3"]
 B --> C["Equal zeros and ones: best length 2"]
 C --> D["At most zero zero-flips: best length 1"]
 D --> E["At most one zero-flip: best length 2"]
 E --> F["Same array, different validity predicates and answers"]
```

</details>

[Editable diagram source](diagrams/longest-contract-switch.mmd).

## Change signs and recheck the proof

Now use [3,-2] and ask for exact sum one. The whole range has length two. A nonnegative overshoot rule would discard the first value when the sum is three and can never recover its start. The tested nonnegative helper rejects the input instead. The prefix method sees prefixes zero, three and one. At ending boundary two it needs prefix zero at boundary zero, giving length two.

One negative value does not prove every conceivable window algorithm impossible. It invalidates this particular monotone-sum discard argument. The right next step is to use another proved representation, not a blanket slogan about signs.

## Explain the choice in an interview

I would first say that the answer is a length of a contiguous range. Then I would state the validity equation or inequality. For exact sum with signs, prefix cancellation gives the needed earlier value, and earliest positions maximize length. For nonnegative exact sums, overshoot cannot be repaired, so a window can reduce storage. For a flip budget, zero count is the monotone cost. For equal binary counts, a transformed balance has to repeat.

The common reasoning order is objective, predicate, state, invariant, cost and edge cases. The keyword longest only supplies the first item. A memorized template cannot supply the missing predicate.

## Verify and revise

[Independent tests](../04-arrays/src/test/java/atlas/arrays/LongestRangesTest.java) check each contract against its own rescan oracle, rather than asserting that all methods agree across different questions. The [demo](../04-arrays/src/main/java/atlas/arrays/LongestRangesDemo.java) includes signed, nonnegative, zero and binary examples. Large optimized tests do not imply the quadratic baselines should be used at the official maximum.

For revision, change just one word: count instead of longest, maximum sum instead of exact sum, or exactly instead of at most. Explain which metadata or invariant changes before editing code. The [earliest-prefix guide](../patterns/earliest-prefix-boundary.md), [conditional-window guide](../patterns/monotone-valid-window.md) and earlier [prefix-frequency guide](../patterns/prefix-sum-frequency-map.md) keep those decisions separate. Later repeated source categories remain unfinished.

Official sources for the two practice contracts are [Contiguous Array](https://leetcode.com/problems/contiguous-array/) and [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/). The exact-sum examples and comparisons here are independently worked, not claimed as personal online submissions.
