# Practice route for Combination Sum

[Backtracking](../README.md) | [Repository root](../../README.md)

## Why these three problems

The row is about a candidate that may be used again, and about counting or building the answers that follow from it. The three problems below take the same idea to a loop over bottles, to a loop over the numbers from 1 to n, and to a count that never builds an answer at all. All three are free problems, and none of them appeared in the earlier rows of either repository.

![Diagram: Practice route](../diagrams/combination-sum-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1518 exchange the empties"] --> B
 B["77 loop from a start"] --> C
 C["902 count by digit length"] --> D
 D["Same reuse rule three ways"] --> E
 E["Check the limits first"] --> F
 F["Then write the code"]
```

</details>

## 1518 Water Bottles, Easy

You have numBottles full bottles, and numExchange empty bottles can be traded for one full bottle. Return how many bottles you can drink.

The reuse rule is the whole problem: the empty bottles are the resource that is used again, and the trade is the step that spends numExchange of them to get one back. Work the two official examples by hand first, 9 bottles with an exchange of 3, and 15 with an exchange of 4, and check that the first gives 13 and the second 19.

<details>
<summary>Hint 1</summary>

Simulate it literally: drink every full bottle, count the empties, then trade while the empties allow it.

</details>

<details>
<summary>Hint 2</summary>

The loop ends when the number of full bottles is zero, and the answer is the number of bottles drunk, not the number of trades.

</details>

<details>
<summary>Hint 3</summary>

The division and the remainder give the new full bottles and the left over empties in one step, so the loop is short.

</details>

## 77 Combinations, Medium

Given n and k, return every choice of k numbers from 1 to n, in any order.

This is the loop shape of the same search with no reuse: the start index moves forward, so a number is used at most once, and the call stops when the answer has k numbers. The official examples are n equal to 4 with k equal to 2, which has six answers, and n equal to 1 with k equal to 1, which has one.

<details>
<summary>Hint 1</summary>

Take the numbers in increasing order, and pass the next start index as one more than the number just taken.

</details>

<details>
<summary>Hint 2</summary>

Stop as soon as the answer holds k numbers, and copy it before returning.

</details>

<details>
<summary>Hint 3</summary>

A loop over the numbers from the start index to n is enough; the reuse rule of this row is the version that keeps the start index.

</details>

## 902 Numbers At Most N Given Digit Set, Hard

Given a sorted set of digits and a bound n, count how many positive numbers no larger than n can be written with those digits, with each digit usable any number of times.

This one is a count, not a list, and n can be as large as 10 to the 9, so the answers can never be built. The reuse is inside the number: a digit may appear many times in one number. Count the numbers shorter than n first, which is a power of the size of the set for each length, then walk the digits of n from the left and count the choices smaller than the current digit. The official examples are the set 1, 3, 5, 7 with n equal to 100, which gives 20, the set 1, 4, 9 with n equal to 10 to the 9, which gives 29523, and the set 7 with n equal to 8, which gives 1.

<details>
<summary>Hint 1</summary>

Numbers with fewer digits than n are free choices: every position can be any digit of the set.

</details>

<details>
<summary>Hint 2</summary>

For numbers with the same length as n, walk the digits of n from the left; at each position count the set digits smaller than the digit of n, and stop when no set digit equals it.

</details>

<details>
<summary>Hint 3</summary>

The last step adds one for n itself when every digit of n is in the set.

</details>

## How the practice code is checked

Each problem has a standalone class in the native folder and a judge adapter with the exact signature the problem asks for. The tests run the official examples, and they compare the code against an independent oracle on random cases: a literal one bottle at a time simulation for 1518, an enumeration over the bit masks of the numbers for 77, and a loop over every number up to n for 902 on small bounds only. For the 10 to the 9 case of 902 no oracle is used, because a loop to that bound cannot run, so the page reports the official answer and the argument instead.
