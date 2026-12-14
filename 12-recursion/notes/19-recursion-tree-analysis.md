# Recursion Tree Analysis

[Recursion](../README.md) | [Repository root](../../README.md)

## Draw the calls, then add up the work

A recursive method makes calls, and each call makes calls of its own. Drawn on paper this is a tree: the first call is the root, and the calls that a call makes are its children. The PDF row is Recursion Tree Analysis and names one technique, Recurrence Relations. A recurrence relation writes the cost T(n) of a call of size n as the work of the call itself plus the cost of its children. The tree shows how to solve it: add up the work of every call on one level, then add up the levels.

The lesson uses five recurrences. Each has a short name in the class `RecurrenceTrees`, and the class runs the recursion and counts. In this lesson the sizes of the children are written as n - 1, n / 2 and so on, and n / 2 means the floor.

- LINEAR: T(n) = T(n - 1) + 1. One child, one unit of work. For n = 5 there are 6 calls, the height is 5, and the work is 6.
- HALVING: T(n) = T(n / 2) + 1. One child of half the size. For n = 16 there are 5 calls, the height is 4, and the work is 5.
- SPLIT: T(n) = T(n / 2) + T(n - n / 2) + n for n of 2 or more, and 0 for n of 1. Two children and a pass over the whole input. For n = 8 there are 15 calls, the height is 3, and the work is 24. It is 8 on each of the three levels above the leaves and 0 on the leaves.
- FIBONACCI: T(n) = T(n - 1) + T(n - 2) + 1. Two children that are only a little smaller. For n = 5 there are 15 calls, the height is 4, and the work is 15.
- NESTED: T(n) = T(n - 1) + n. One child, and a pass over the input in each call. For n = 5 the work is 5 + 4 + 3 + 2 + 1 + 0 = 15.

![Diagram: Recursion Tree Analysis](../diagrams/19-recursion-tree-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Write the recurrence of the call"] --> B
 B["Draw the tree of the calls"] --> C
 C["Work of one call on each level"] --> D
 D["Add the levels"] --> E
 E["Height times width tells the total"] --> F
 F["Check with a count"]
```

</details>

## The two numbers that matter

For every tree there are two numbers to find. The first is the height, the number of levels below the root, since each level adds its work to the total. The second is the work on each level. For LINEAR the height is n and each level has 1, so the total is n + 1 calls of work 1. For SPLIT the height is about log of n, and each level above the leaves has n in all, since the children share the input of the parent, so the total is about n times the log of n. For NESTED the levels have n, n - 1, n - 2 and so on, so the total is n times n plus 1, divided by 2.

The shape of the tree says more than the formula. In HALVING the width stays at 1, so only the height counts. In SPLIT the width doubles and the size halves, and the two changes cancel, so each level costs the same. In FIBONACCI the width grows by about a factor of 1.6 on each level while the size drops only by 1, so the last level is the largest and the sum is dominated by it. For n = 30 the class counts 2692537 calls, and the closed form 2 F(31) - 1 gives the same number.

## Height is also the stack

The height of the tree is also the deepest chain of waiting calls. LINEAR with n = 2000 has a height of 2000, which Java handles on the ordinary stack, but the time is small and the stack is the limit. SPLIT with n = 100000 has the height 17 and the work 1668928, so the stack is shallow and the time is the cost. The class therefore refuses sizes above 2000 for LINEAR and NESTED, 100000 for HALVING and SPLIT, and 30 for FIBONACCI.

## Three questions to ask a recursion

1. How many children does a call make, and how large are they?
2. How much work does one call do apart from its children?
3. What is the work on each level, and how many levels are there?

## Where the tree is used

In problem 101 the tree of calls has a call for each pair of mirror nodes, so the work is linear in the nodes. In problem 222 each call walks two spines and then makes one more call that matters, so the cost has a height factor on each level and a height of calls. In problem 761 the calls follow the nesting of the string and each level sorts parts of its own, so the sum over levels gives the cost. The practice page says what fits well and what does not.

## Mistakes worth naming

- Adding up the work of one path instead of the work of every call.
- Counting the height and forgetting the width, or the reverse.
- Treating n / 2 as exact for odd n: the children are n / 2 and n - n / 2 in the lesson.
- Counting the work of a leaf as the work of an inner call, since the leaves in SPLIT do no pass.
- Mixing up the cost in time with the depth of the stack.

## Habits that keep it correct

- Write the recurrence and its base case before drawing.
- Compute a small tree by hand and compare it with a count made by running the code.
- Put the work of each level in a row and add the row.
- State the claim as a bound that was checked and say what it assumes.

## Questions to answer before moving on

- What is the work on each level of SPLIT for n = 8?
- Why is the stack of LINEAR deeper than the stack of SPLIT for the same n?
