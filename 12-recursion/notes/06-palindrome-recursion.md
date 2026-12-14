# Palindrome Recursion

[Recursion](../README.md) | [Repository root](../../README.md)

## Comparing the two ends

A palindrome reads the same from both ends. The text `abcba` is one, and `abca` is not. A recursion can check this with the same two indices as the last lesson, `left` and `right`, but the step is different. The reversal swapped the two end cells. This lesson only compares them. If the two end items differ, the answer is false at once. If they agree, the answer for the whole range is the answer for the range between them. This is opposite-end comparison.

For `abcba` the first call has `left = 0` and `right = 4`. The items are `a` and `a`, so it calls on `left = 1` and `right = 3`. Those items are `b` and `b`, so it calls on `left = 2` and `right = 2`. One item is its own mirror, so the call stops and the answer is true. For `abca` the first call compares `a` and `a`, and the second call compares `b` and `c`. They differ, so the answer is false and the call on the middle never happens.

The method is short:

- stop with true when `left >= right`
- stop with false when the two items differ
- otherwise call on `left + 1` and `right - 1`

The first stop is the same one as in the reversal lesson. It covers an odd length that ends on one item and an even length whose pointers pass each other. The second stop is new. It lets a failed comparison end the work early, so the method is a short circuit: it returns as soon as it knows.

## Why it works

A text is a palindrome when its first item equals its last item and the text between them is a palindrome. A range of at most one item is a palindrome, which is the base case. If the ends differ, no choice of the middle can repair it, so false is correct. If the ends agree, the whole range is a palindrome exactly when the middle is, and the call on the shorter middle answers that by the same claim. Each call has a shorter range than its caller, so the calls stop.

## What the task asks

The PDF row is Palindrome Recursion, and it names one technique: Opposite-End Comparison. This row adds one new tested template, in the guide [Opposite-End Comparison](../../patterns/opposite-end-comparison.md). Three questions guide the lesson.

1. Which two positions does a call compare, and how do they move?
2. When does the call stop with true, and when with false?
3. What does a call remember while it waits? Nothing but its two indices, because the answer is a single yes or no passed back.

![Diagram: Palindrome recursion](../diagrams/06-palindrome-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start: left = 0, right = n - 1"] --> B
 B["Stop true when left >= right"] --> C
 C["Stop false when the ends differ"] --> D
 D["Call on left + 1 and right - 1"] --> E
 E["The answer is the inner answer"]
```

</details>

## The same idea on other inputs

An array of numbers is tested the same way. A text where only letters and digits count, and case is ignored, needs one more step: when the item at `left` is not a letter or a digit, move only `left`, and when the item at `right` is not, move only `right`. Those calls do not compare anything, so the chain can be as long as the text rather than half of it. The tested class has all three forms.

## Cost

For a palindrome of `n` items the recursion makes `n / 2` comparisons and `n / 2 + 1` calls, so time is O(n) and the stack is `n / 2 + 1` deep. A text that fails early stops early. The class accepts up to 2000 items, so the stack stays shallow. A loop with two indices does the same comparisons in constant space and is the better choice for a very long text.

## Mistakes worth naming

- Testing `left == right` as the only stop. An even length passes over it, and the calls read out of bounds.
- Comparing the first item with the second. The mirror of position `i` is `n - 1 - i`.
- Forgetting the false stop, so the recursion keeps going after a mismatch and still returns the wrong answer.
- Returning the result of the comparison but not the result of the call. The inner answer must be returned.
- Skipping non-letters by moving both indices. Only the index that sits on the skipped item moves.

## Recognizing it in a problem

Look for a task that asks whether a sequence equals its reverse, or that needs the first half only because the second half mirrors it, or that changes one end to fix the other. The check can be a yes or no, a position of the first mismatch, or a decision made from the first half. If the task needs a different step for each end, such as skipping an item, the shape is the same but the moves differ.

## Habits that keep it correct

- Name the two indices and say what range they enclose.
- Write both stop tests before the recursive call.
- Trace an odd length and an even length by hand, such as 5 and 4.
- Return the inner answer, not a new one.
- Check the count of comparisons, `n / 2`, against the trace.

## Questions to answer before moving on

- How many comparisons and how many calls does a palindrome of 7 items make?
- Why does `abca` make two comparisons and not three?
- Why is the stop test `left >= right`?
- What does the call remember while it waits?
- Why does skipping punctuation make the chain longer than half of the text?

## Where to go next

Read [why the ends can be compared](../explanations/palindrome-proof.md), the [contract of the class](../explanations/palindrome-contract.md), and the [comparison with a loop](../comparisons/palindrome-versus-loop.md). Then follow the [worked ledger](../worked-examples/palindrome-ledger.md) and solve the [practice set](../problem-sets/palindrome-practice.md): 1332, 1328 and 564. The guide [Opposite-End Comparison](../../patterns/opposite-end-comparison.md) holds the tested template.
