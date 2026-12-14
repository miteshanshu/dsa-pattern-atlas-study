# Divide and Conquer Recursion

[Recursion](../README.md) | [Repository root](../../README.md)

## Three steps, each with its own job

A divide and conquer recursion answers a problem by cutting it into smaller problems of the same kind. The PDF row is Divide and Conquer Recursion and names three techniques: Split, Solve and Combine. Split cuts a problem into parts that together cover it exactly. Solve answers a small problem directly, and answers a larger one by solving each part with the same method. Combine joins the answers of the parts into the answer of the whole. Each step can be wrong on its own, so the lesson keeps them apart in the code.

The lesson uses an array. The class `DivideConquer` has `split(lo, hi)`, which cuts the range from lo (included) to hi (excluded) at lo + (hi - lo) / 2. The range needs at least 2 items, so both halves are smaller and neither is empty. For the range 0 to 5 the cut is at 2, which gives 2 items on the left and 3 on the right.

![Diagram: Divide and Conquer Recursion](../diagrams/20-divide-and-conquer-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Split the range into two halves"] --> B
 B["Solve one item directly"] --> C
 C["Solve each half the same way"] --> D
 D["Combine the two answers"] --> E
 E["The answer of the whole range"] --> F
 F["Check with a count"]
```

</details>

## The same split with three combines

The same split and solve are used with three different combines.

- Sorting. The combine merges two sorted halves into one sorted array.
- The maximum. The combine keeps the larger of two answers.
- Inversions. The combine merges, and also counts the pairs where a left value is larger than a right value. For 5, 2, 4, 1, 3 the count is 7.

For the array 5, 2, 4, 1, 3 the sort makes 9 calls, which is 2 times 5 minus 1, the deepest chain is 3 calls below the first, and the merges make 8 comparisons. The trace of the three steps is saved in the demo output of this row, and the ledger lists it line by line. For 1024 equal values the sort makes 2047 calls, the depth is 10, and the merges make 5120 comparisons.

## Where the work is

Split does almost nothing here, since it only finds a middle. The work is in Combine: each level of the recursion merges parts that hold n items in all, and a merge makes at most one comparison for each item it writes. So the comparisons are at most n times the number of levels, and the levels are the ceiling of log2 of n. The lesson tests check this bound on random arrays.

## What each step must promise

- Split: the parts cover the range exactly, with no gap and no overlap, and every part is smaller than the range. If a part is as large as the range, the recursion never stops.
- Solve: a small problem has a direct answer, and a larger one has an answer that depends only on the answers of its parts.
- Combine: it uses both answers completely. A merge that stops when one side is empty and forgets the rest of the other side loses items. The class has `mergeDroppingTail`, which turns 1, 2 and 3, 4, 5 into only 1, 2.

## Three questions to ask a recursion

1. Do the parts cover the whole problem exactly, and is each part smaller?
2. What is the direct answer of the smallest problem?
3. How do two answers become one, and does that step see every item?

## Where it is used

In problem 617 the two trees are split into their two pairs of children, and the combine is a new node that holds the sum. In problem 241 the expression is split at every operator, and the combine is every pair of an answer from the left and an answer from the right. In problem 321 the k digits are split as i from one array and k minus i from the other, and the combine is a merge that compares the rest of both sides. The practice page says what fits well and what does not.

## Mistakes worth naming

- A split that leaves a part as large as the problem, or an empty part that is solved as if it had an item.
- A split that drops the middle item, or counts it in both parts.
- A combine that forgets the tail of the longer side.
- A combine that does not take the left item first on equal values, which makes a merge sort not stable.
- Taking the depth of the recursion for the work: the depth is about log2 of n and the work is about n log2 of n.

## Habits that keep it correct

- Write what the parts are, and check that they cover the problem, before writing the recursion.
- Write the direct answer for the smallest problem and test it alone.
- Test the combine on two small answers by hand, with an empty side and with equal values.
- Count the calls and the comparisons and compare them with the bound.

## Questions to answer before moving on

- Where does `split(0, 5)` cut, and how many items does each side get?
- Why does `mergeDroppingTail` give 1, 2 for 1, 2 and 3, 4, 5?
