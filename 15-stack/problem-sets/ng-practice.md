[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the next greater element row

## What the row already holds

The row's own question is the next greater position for every position, and both routes for it are compiled here, so no practice slot is spent on the plain version. The two picks are the same stack asked for a count instead of a position.

## Pick one: 2289 Steps to Make Array Non-decreasing, Medium

An array, and one step removes every value that is smaller than the value immediately before it. The answer is how many steps run before nothing is left to remove.

The official examples are an eleven value array that needs three steps and a five value array that is already non-decreasing and needs none.

The lesson is that a position's removal time is one more than the largest removal time among the values it beats to its right, which is exactly what a decreasing stack can carry: walk from the right, pop every waiter the current value beats, and take one more round than each of them needed.

The official statement is at https://leetcode.com/problems/steps-to-make-array-non-decreasing/ and the method name totalSteps follows the official template.

## Pick two: 1944 Number of Visible People in a Queue, Hard

A queue of distinct heights, and the answer per person is how many people to their right they can see, where a taller person blocks everyone behind them.

The official examples are six people with answers three, one, two, one, one and none, and five people with answers four, one, one, one and none.

The lesson is the same stack read differently: walking from the right, each person sees every shorter waiter the stack holds and then the first taller one, because that taller person is the one who blocks the view past them. So each pop is a person seen, plus one if anyone is left on the stack.

The official statement is at https://leetcode.com/problems/number-of-visible-people-in-a-queue/ and the method name canSeePersonsCount follows the official template.

![Diagram: Two problems, one stack](../diagrams/ng-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2289 counts the rounds"]
 A --> B["1944 counts who is visible"]
 B --> C["Both pop what a value beats"]
```

</details>

## How the two fit the row

Both walk the array from the right instead of the left, because both need to know what is greater later rather than earlier. Both pop exactly the waiters the current value beats, which is the same pop rule as the row's own pass.

The difference is what each does with a pop. 2289 takes one more round than the popped position needed and keeps the largest; 1944 counts the popped position as one person seen and adds one more if the stack is not empty.

## What to do

1. Write 2289 by walking from the right with a stack and a per position count, and check both official examples by hand before running anything.
2. Write 1944 by counting the pops and adding one when the stack still holds someone, and check that the taller person is counted once and not twice.
3. Change 2289 to simulate the removals with a list, and compare how many passes the simulation needs on the eleven value example.
4. Change 1944 to check every pair of people against the formal visibility rule, and say why that is quadratic.

