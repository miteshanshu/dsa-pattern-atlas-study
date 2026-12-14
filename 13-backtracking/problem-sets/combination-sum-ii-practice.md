# Practice route for Combination Sum II

[Backtracking](../README.md) | [Repository root](../../README.md)

## Why these three problems

The row is about equal things that make the same answer twice, and about the one comparison that removes the second one. The three problems below take that rule to two sorted arrays, to bags handed to children, and to jobs handed to workers. All three are free problems, and none of them appeared in the earlier rows of either repository.

![Diagram: Practice route](../diagrams/combination-sum-ii-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["350 two sorted arrays"] --> B
 B["2305 bags into children"] --> C
 C["1723 jobs into workers"] --> D
 D["Equal values or equal loads"] --> E
 E["Skip the branch already tried"] --> F
 F["Three sizes of one rule"]
```

</details>

## 350 Intersection of Two Arrays II, Easy

Given two arrays, return their intersection, with each value appearing as many times as it appears in both arrays, in any order.

Here the equal values are literal: sorting both arrays makes equal values neighbours, and two pointers keep every equal pair once. The official examples are 1, 2, 2, 1 with 2, 2, which gives 2, 2, and 4, 9, 5 with 9, 4, 9, 8, 4, which gives 4, 9.

<details>
<summary>Hint 1</summary>

Sort both arrays first; the pointers only move forward.

</details>

<details>
<summary>Hint 2</summary>

When the values are equal, keep the value and move both pointers, which is what makes a value appear as often as the smaller count allows.

</details>

<details>
<summary>Hint 3</summary>

When they are not equal, move the pointer that holds the smaller value.

</details>

## 2305 Fair Distribution of Cookies, Medium

Hand every bag of cookies to one child, without splitting a bag, and make the largest total any child receives as small as possible.

The equal things here are not values but states: two children with the same current load are the same choice for the next bag, so the search skips the second of them. Sorting the bags largest first is what makes that skip pay, because the largest bag fixes the answer early. The official examples are 8, 15, 10, 20, 8 with 2 children, which gives 31, and 6, 1, 3, 2, 2, 4, 1, 2 with 3 children, which gives 7.

<details>
<summary>Hint 1</summary>

Give the largest bag first, and keep the current load of every child in an array.

</details>

<details>
<summary>Hint 2</summary>

At each bag, skip a child whose load equals the load of the child just tried, because those two children are interchangeable from here on.

</details>

<details>
<summary>Hint 3</summary>

When a child is empty and you undo its bag, stop the loop: every other empty child is the same choice.

</details>

## 1723 Find Minimum Time to Finish All Jobs, Hard

Assign every job to exactly one of k workers and make the largest total working time as small as possible.

This is the same search as the cookie bags at a harder size: twelve jobs and up to twelve workers, with values up to ten million. The skip is the same, and one more prune is needed: a worker whose load already reaches the best answer found so far cannot lead to a better one. The official examples are 3, 2, 3 with 3 workers, which gives 3, and 1, 2, 4, 7, 8 with 2 workers, which gives 11.

<details>
<summary>Hint 1</summary>

Sort the jobs largest first and place them one at a time into the worker loads.

</details>

<details>
<summary>Hint 2</summary>

Skip a worker whose load equals the previous worker load, and skip a worker whose load plus the job reaches the best answer so far.

</details>

<details>
<summary>Hint 3</summary>

After undoing a job from an empty worker, break out of the loop over workers.

</details>

## How the practice code is checked

Each problem has a standalone class in the native folder and a judge adapter with the exact signature the problem asks for. The tests run the official examples, and they compare the code against an independent oracle on random cases: a count map for 350, and for 2305 and 1723 a search that tries every assignment of the bags or the jobs to the children or the workers. That oracle is exponential, so it runs only on small inputs, and the tests add two full size cases of 1723, twelve equal jobs with twelve workers and twelve equal jobs with three workers, whose answers follow from the values without an oracle. The practice page says that 2305 and 1723 are the same search at two sizes, and that the equal values of 350 are literal while the equal states of the other two are not.
