# Sum of Array

[Recursion](../README.md) | [Repository root](../../README.md)

## One item plus the rest

To add up an array, take the first item and add the sum of the rest. The rest is a shorter array, so the same method can answer it. An array with no items has the sum 0, and that is the base case. This is recursive reduction: a problem on `n` items is replaced by one item and the same problem on `n - 1` items, and one step of work joins the two.

For `[1, 2, 3]` the first call needs the sum of `[2, 3]`, which needs the sum of `[3]`, which needs the sum of the empty array. The empty call returns 0. Then the call for `3` returns `3 + 0 = 3`, the call for `2` returns `2 + 3 = 5`, and the first call returns `1 + 5 = 6`. All the adding happens on the way back, after the calls have gone down.

The method is short:

- stop with 0 when `index` equals the length
- ask for the sum from `index + 1`
- return `values[index]` plus that answer

The method passes an index and not a copy of the rest. A copy of the array at every call would cost `n` steps for each call, which is quadratic. Passing the index keeps each call to one step.

## Why it works

The claim is that the call for `index` returns the sum of the items from `index` to the end. For `index` equal to the length there are no items and the sum is 0, which the base case returns. For a smaller `index`, the items from `index` are the item at `index` plus the items from `index + 1`, and by the claim the call on `index + 1` returns the sum of those. Adding the item gives the right total. Each call has a larger index than its caller, so the calls reach the length and stop.

## What the task asks

The PDF row is Sum of Array, and it names one technique: Recursive Reduction. This row adds one new tested template, in the guide [Recursive Reduction](../../patterns/recursive-reduction.md). Three questions guide the lesson.

1. What is the smaller problem, and how does a call get to it?
2. What does the base case return, and why is that the right answer for nothing?
3. What does each call do with the returned answer?

![Diagram: Sum of array](../diagrams/07-sum-of-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start: the sum from index 0"] --> B
 B["Stop with 0 at the end"] --> C
 C["Ask for the sum from index + 1"] --> D
 D["Add the item at index"] --> E
 E["Return the total"]
```

</details>

## The same idea in two halves

An array can also be split into a left half and a right half. The sum is the sum of the left half plus the sum of the right half. A range of one item is its own sum, and an empty range has the sum 0. This makes two calls for each call that is not a base case, so the number of calls is `2n - 1`, but the chain of waiting calls is only about `log n` deep. The tested class has both forms.

## Cost

The one-item reduction makes `n + 1` calls and has `n + 1` calls waiting at the deepest point, so time is O(n) and the stack is O(n). The halves reduction makes `2n - 1` calls, which is still O(n) time, and its stack is about `log n` deep. The class accepts up to 2000 items, so even the deeper chain stays shallow. A loop does the same additions in constant space and is the better choice for a very long array.

## Mistakes worth naming

- Using `length - 1` as the base case. An empty array then fails, and a one-item array returns 0.
- Adding the item before the call returns and then adding the result again. Each item must be added once.
- Using an `int` for the total. The class returns a `long`, because 2000 items near the largest `int` need more than 32 bits.
- Splitting a range of one item again. The midpoint equals the start, so the same call repeats and never stops.
- Copying the rest of the array at every call. The index does the same work without the copies.

## Recognizing it in a problem

Look for a task that folds a sequence into one value, such as a sum, a count or a digit total, and a task where each step turns the input into a smaller input of the same kind. The input can shrink by one item, by half, or by a whole level such as an array of neighbor sums. The answer comes from one step of work on the returned answer.

## Habits that keep it correct

- Say in one sentence what the call returns for its input.
- Write the base case first and check it for the empty input.
- Make sure the input of each call is smaller.
- Combine in one step, and return the result.
- Check the number of calls, `n + 1`, against the trace.

## Questions to answer before moving on

- How many calls does the sum of 7 items make, and how many wait at once?
- How many calls does the halves reduction make for 7 items?
- Why does the call for the last item return `values[index] + 0`?
- Why is the stack of the halves reduction shallower?
- What goes wrong if a range of one item is split again?

## Where to go next

Read [why the reduction is correct](../explanations/sum-of-array-proof.md), the [contract of the class](../explanations/sum-of-array-contract.md), and the [comparison with a loop](../comparisons/sum-of-array-versus-loop.md). Then follow the [worked ledger](../worked-examples/sum-of-array-ledger.md) and solve the [practice set](../problem-sets/sum-of-array-practice.md): 1945, 2221 and 1639. The guide [Recursive Reduction](../../patterns/recursive-reduction.md) holds the tested template.
