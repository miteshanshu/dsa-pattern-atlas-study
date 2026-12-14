# Ledger: the steps of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

![Diagram: the ledger](../diagrams/divide-and-conquer-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lesson: 5 2 4 1 3 sorts in 9 calls"] --> B
 B["Lesson: 8 comparisons, 7 inversions"] --> C
 C["617: pairs of children, sums"] --> D
 D["241: split at every operator"] --> E
 E["321: split k as i plus k minus i"] --> F
 F["Counts are exact, no times"]
```

</details>

## The lesson, the array 5, 2, 4, 1, 3

The trace of the three steps is this, in the order the calls make it.

- split [0,5) at 2
- split [0,2) at 1, then solve [0,1) = 5 and solve [1,2) = 2
- combine [5] and [2] into [2, 5]
- split [2,5) at 3, then solve [2,3) = 4
- split [3,5) at 4, then solve [3,4) = 1 and solve [4,5) = 3
- combine [1] and [3] into [1, 3]
- combine [4] and [1, 3] into [1, 3, 4]
- combine [2, 5] and [1, 3, 4] into [1, 2, 3, 4, 5]

The sort makes 9 calls, the depth is 3, and the merges make 8 comparisons. The maximum is 5. The inversions are 7: 5 is before 2, 4, 1 and 3, then 2 is before 1, and 4 is before 1 and 3. For 1024 equal values the sort makes 2047 calls, the depth is 10, and the merges make 5120 comparisons. The wrong combine turns 1, 2 and 3, 4, 5 into 1, 2.

## Problem 617 Merge Two Binary Trees

The trees 1 / 3 2 / 5 and 2 / 1 3 / null 4 null 7 merge into 3 / 4 5 / 5 4 null 7. At the root both nodes exist, so the new node holds 1 + 2 = 3. The left children 3 and 1 give 4, and the right children 2 and 3 give 5. Below the left pair, the node 5 exists only in the first tree and the node 4 only in the second, so each is used as it is. The right child of the right pair, 7, exists only in the second tree. The trees 1 and 1 / 2 merge into 2 / 2.

## Problem 241 Different Ways to Add Parentheses

The expression 2-1-1 has two operators. Split at the first minus: the left is 2 and the right is 1-1, which has the one answer 0, so the result is 2 - 0 = 2. Split at the second minus: the left is 2-1, which has the answer 1, and the right is 1, so the result is 1 - 1 = 0. The answers are 2 and 0, in that order. The expression 2*3-4*5 gives -34, -14, -10, -10 and 10, which is 5 answers, the Catalan number for 3 operators. At the limit of 20 characters, ten ones joined by plus give 4862 answers, all 10, and ten twos joined by times give 4862 answers, all 1024.

## Problem 321 Create Maximum Number

For the arrays 3 9 and 8 9 with k = 3 the splits are i = 1 and i = 2. For i = 1 the best digit from the first array is 9 and the best two from the second are 8 and 9, and the merge gives 9, 8, 9. For i = 2 the first array gives 3 and 9, the second gives 9, and the merge gives 9, 3, 9, which is smaller. The answer is 9, 8, 9. For the arrays 6 7 and 6 0 4 with k = 5 every digit is used and the answer is 6, 7, 6, 0, 4: at the tie of the two 6 values the merge looks at the rest, 7 against 0 and 4, and takes the first array.

## Honest limits

- The call counts and the comparisons are from the demo and the tests and are exact. No times are claimed.
- No answer was submitted to an online judge.
