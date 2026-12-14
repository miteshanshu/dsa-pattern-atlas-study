# Recursive Binary Search

[Recursion](../README.md) | [Repository root](../../README.md)

## A range is the whole state

A binary search keeps one thing in mind: the range of positions where the answer can still be. A recursive search writes that range as the two arguments of the call. The call for the whole array is `low = 0` and `high = n - 1`. A call looks at the middle position, and the middle either is the answer, or shows that the answer is to its left, or shows that it is to its right. The call then asks the same question about the half that can still hold the answer, and the other half is never looked at again.

Take the sorted array `1 3 5 7 9 11 13` and the target 9. The first call has the range 0 to 6 and its middle is 3, which holds 7. Since 7 is smaller than 9, the target can only be to the right, so the next call has the range 4 to 6. Its middle is 5, which holds 11, so the target can only be to the left, and the next call has the range 4 to 4. Its middle is 4, which holds 9, and that call returns 4. The answer travels back up through the two waiting calls, and each of them returns it unchanged. Three calls looked at three of the seven values.

## When the target is missing

For the target 4 the ranges are 0 to 6, then 0 to 2, then 2 to 2, and then 2 to 1. The last range is empty, because `low` is larger than `high`. That is the base case for a missing target, and it returns -1. The empty range means that every position was ruled out. A search that has no empty-range base case would run forever or read outside the array.

## Halving the answer and not only the array

The same shape works when there is no array. A question such as "what is the first number whose square is at least 50" has a range of possible answers, and the test "is the square at least 50" is false for small numbers and true from some number on. A call looks at the middle number. When the test is true there, the answer is that number or something to its left. When it is false, the answer is to its right. The first call is over 0 to 100, and the middle numbers asked about are 50, 24, 11, 5, 8, 6 and 7. The test is true at 50, 24, 11 and 8, and false at 5, 6 and 7, because 7 squared is 49. After the false answer at 7 the range is 8 to 7, which is empty, and the call returns 8, the first number where the test is true.

The class `HalvingSearch` has both forms: `indexOf` looks for a value in a sorted array, and `firstTrue` looks for the first number in a range where a test turns true. The three practice problems use the second form, and the first form is the one to learn the shape with.

## What the task asks

The PDF row is Recursive Binary Search, and it names one technique, Halving the Search Space. This row adds one new tested template, in the guide [Halving the Search Space](../../patterns/halving-search-space.md). The searching chapter has the lesson on the same family of algorithm in [Recursive Binary Search](../../06-searching-algorithms/notes/04-recursive-binary-search.md), and this lesson looks at what recursion adds: the range as arguments, the base cases, the way the answer returns, and the depth of the calls. Three questions guide the lesson.

1. How many calls can a search make, and why does it stop?
2. What must be true of the array, or of the test, for halving to be allowed?
3. What goes wrong at the ends of a range?

![Diagram: Recursive binary search](../diagrams/09-recursive-binary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start: the range low to high"] --> B
 B["Empty range: return -1"] --> C
 C["Look at the middle"] --> D
 D["Found: return the middle"] --> E
 E["Otherwise call on one half"]
```

</details>

## What halving needs

Halving works only when one look rules out a whole side. In a sorted array, a middle value that is too small rules out every position to its left, because those values are smaller or equal. For a test over numbers, the test must be false up to some point and true from there on. When the data is not ordered like that, a look at the middle says nothing about the sides, and the search is wrong without any error. The class does not check for order, because the check would cost as much as a scan.

## The ends of the range

The middle is computed as `low + (high - low) / 2` and not as `(low + high) / 2`, because the sum of two large values can pass the largest `int`. After a look at the middle, the next range leaves the middle out: `mid + 1` to `high` or `low` to `mid - 1`. A range that keeps the middle can repeat itself forever, since a range of one position would call itself again. Practice problem 441 does keep the middle in one of its two cases, and its solution takes the upper middle so that the range still shrinks.

## Cost

A call leaves at most half of the range for the next call, and a range of `n` positions has no positions left after at most `floor(log2 n) + 1` looks. The search then makes one more call on the empty range, so the most calls are `floor(log2 n) + 2`. A range of 7 makes at most 4 calls, a range of 1000 at most 11, and a range of a billion at most 31. The calls wait on the stack one on top of another, so the stack is as deep as the calls, never more than 31 for a range of a billion.

## Mistakes worth naming

- Searching an array that is not sorted.
- Computing the middle from the sum of two large values.
- Passing the middle again as an end of the next range, so the range does not shrink.
- Forgetting the empty-range base case.
- Returning the result of the recursive call without passing it back, so the answer is lost.
- Asking for the first position with a test that is not monotone.

## Recognizing it in a problem

Look for a sorted array, a monotone test, an answer that is a number in a known range, or a question that asks for the smallest or largest value that satisfies a condition. A time limit that needs `O(log n)` is a strong clue. The method adds little for a small range, and a plain scan is easier to get right when the data has no order.

## Habits that keep it correct

- State what is true of every position outside the range.
- Write the empty-range base case first.
- Compute the middle without adding two ends.
- Make sure the next range is smaller than this one.
- Check the number of calls against the bound.

## Questions to answer before moving on

- How many calls does a miss in a range of 7 make?
- Why is the empty range the base case for a missing target?
- Why can `(low + high) / 2` be wrong?
- What must a test satisfy before `firstTrue` may be used?
- Why does a range of a billion need at most 31 calls?

## Where to go next

Read [why halving is correct](../explanations/recursive-binary-search-proof.md), the [contract of the classes](../explanations/recursive-binary-search-contract.md), and the [comparison with a scan and a loop](../comparisons/recursive-binary-search-versus-loop.md). Then follow the [worked ledger](../worked-examples/recursive-binary-search-ledger.md) and solve the [practice set](../problem-sets/recursive-binary-search-practice.md): 441, 540 and 793. The guide [Halving the Search Space](../../patterns/halving-search-space.md) holds the tested template.
