# Ledger: the states of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

![Diagram: the ledger](../diagrams/repeated-states-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lesson: C(5,2) 19 calls, memo 13"] --> B
 B["1646: 31 calls, memo 17"] --> C
 C["120: 15 calls, memo 13"] --> D
 D["312: 81 calls, memo 41"] --> E
 E["Counts are exact, no times"]
```

</details>

## The lesson, C(n, k)

- C(5, 2) is 10. The plain recursion makes 19 calls and asks for 11 different pairs. The memo makes 13 calls on the same 11 pairs: 1 first call and 2 for each of the 6 pairs that are not base cases, which are (5, 2), (4, 1), (4, 2), (3, 1), (3, 2) and (2, 1).
- The pair (3, 1) is asked for twice by the plain recursion, once from (4, 1) and once from (4, 2). The memo computes it once and returns the stored 3 the second time.
- C(10, 5) is 252. The plain recursion makes 503 calls and the memo makes 51, both on 35 pairs.
- C(24, 12) is 2704156. The plain recursion makes 5408311 calls and the memo makes 289, both on 168 pairs.
- C(60, 30) is 118264581564861424. The memo makes 1801 calls on 960 pairs. The plain recursion is not run, since it would make 2 times that value minus 1 calls.
- The wrong key gives 10 for C(6, 2). The right answer is 15.

## Problem 1646 Get Maximum in Generated Array

The array for n = 7 is 0, 1, 1, 2, 1, 3, 2, 3 and the maximum is 3. The index 3 is asked for by the index 6 and by the indexes 5 and 7, so it repeats. With a table the loop over the indexes 0 to 7 makes 17 calls and stores the 6 values of the indexes 2 to 7. Without a table it makes 31 calls. For n = 100 the loop without a table makes 2448 calls, so the table helps little and this problem fits memoization only weakly.

## Problem 120 Triangle

The triangle 2 / 3 4 / 6 5 7 / 4 1 8 3 has 10 cells and 8 paths. The best path is 2, 3, 5, 1 and the sum is 11. With a table the search makes 13 calls and solves 10 states, and without it the search makes 15 calls, since the cell 5 of the third row is reached from both cells above it, and the table does not ask below it a second time. The triangle of one cell with the value -10 gives -10. At the official limit of 200 rows there are 20100 states and 2 to the power 199 paths.

## Problem 312 Burst Balloons

The balloons 3 1 5 8 are padded to 1 3 1 5 8 1 and the answer is 167. The states are the intervals between two positions of the padded array that have at least one balloon between them, and there are 10 of them. With a table the search makes 41 calls, and without it 81 calls, which is 3 to the power 4. The balloons 1 5 give 10: burst the 1 first for 5 coins and then the 5 for 5 coins. The other order gives 5 and then 1, which is 6. At 300 balloons there are 45150 states and 4545100 steps in all, and the plain recursion would make 3 to the power 300 calls.

## Honest limits

- The call counts are from the demo and the tests and are exact. No times are claimed.
- No answer was submitted to an online judge.
