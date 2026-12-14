# Why the levels add up to the cost

[Recursion](../README.md) | [Repository root](../../README.md)

This page shows that the work of a recursion is the sum of the work of its levels, and gives the arguments for the closed forms that the lesson checks.

![Diagram: the invariant](../diagrams/recursion-tree-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Claim: total work equals sum over levels"] --> B
 B["Each call sits on exactly one level"] --> C
 C["Level work is the sum of its calls"] --> D
 D["Add the levels from the root down"] --> E
 E["Closed forms follow from the levels"]
```

</details>

## The sum over levels

A call has a depth, the number of calls above it, and the root has depth 0. Every call has exactly one depth, so the calls are split into levels without overlap. The total work is the sum over all calls of the work of the call. Group the calls by depth and the sum becomes the sum of the level sums. This is only a regrouping of the same numbers, so it cannot be wrong, and it is what the class does when it fills `workPerLevel`.

## LINEAR and NESTED

In LINEAR the call of size m has one child of size m - 1, so the level d has one call of size n - d, until the size is 0. There are n + 1 levels, and the work is 1 on each. In NESTED the level d has work n - d, so the sum is n + (n - 1) + ... + 0, which is n times n plus 1 over 2. The tests check this in the random runs with n up to 300 and for n = 2000.

## HALVING and SPLIT

A call of size m has a child of size m / 2 in HALVING, and the size reaches 1 after floor of log2 of n halvings, so the calls are floor of log2 of n plus 1. In SPLIT with n a power of 2, say 2 to the power k, the level d has 2 to the power d calls of size 2 to the power k - d. The calls with a size of 2 or more do a pass of their own size, so the level work is 2 to the power d times 2 to the power k - d, which is n. The levels 0 to k - 1 have this work, and the level k has leaves of work 0. So the work is k times n. The tests check this for every power of 2 up to 65536. For other n the children are floor and ceiling halves, and the tests compare the run with an independent level by level count.

## FIBONACCI

Let C(n) be the number of calls of the recursion for size n. Then C(0) = C(1) = 1 and C(n) = 1 + C(n - 1) + C(n - 2). Put C(n) = 2 F(n + 1) - 1 where F(1) = F(2) = 1. This holds for n = 0 since 2 F(1) - 1 = 1, and for n = 1 since 2 F(2) - 1 = 1. If it holds for n - 1 and n - 2 then 1 + (2 F(n) - 1) + (2 F(n - 1) - 1) = 2 (F(n) + F(n - 1)) - 1 = 2 F(n + 1) - 1. So the calls grow as fast as the Fibonacci numbers, which is the reason that the plain recursion is exponential.

## Counting the height

The height of a run is the longest chain of calls. It is computed as the largest depth in the recursion and in the level by level count, and the tests compare both for 800 random shapes and sizes.

## What the proof does not prove

It does not give a bound for a recurrence that is not in the lesson. For one that splits unevenly the levels do not have equal work, and the sum has to be bounded with care. It does not prove the three practice solutions, which have their own arguments. And a count from a run is a fact about that n and not a proof for all n.
