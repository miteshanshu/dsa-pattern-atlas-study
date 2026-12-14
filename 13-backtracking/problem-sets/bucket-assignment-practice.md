[Backtracking](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one pattern

The row's pattern is bucket assignment with pruning. The three problems below are all about splitting or packing a list into groups, and each one is free and has not been used in either repository before this row.

## Easy: 2206, Divide Array Into Equal Pairs

The list has twice as many numbers as pairs wanted, and the pairs have to be equal numbers. It is the smallest form of the question: the groups are of fixed size two, and a value can only pair with itself. No search is needed, because every value has to appear an even number of times, and counting is enough.

It fits the pattern weakly, and the page says so: there is no bucket and no undo, only the same question asked in its smallest form. It is here as the entry point, and it is a useful check that the three preconditions of the row are not the whole idea.

## Medium: 1986, Minimum Number of Work Sessions to Finish the Tasks

Tasks have to be packed into work sessions of a fixed length, and the number of sessions is what gets minimised. This is the row's walk with the bucket count unknown: the walk tries each task in an open session and in one new session, sorts the tasks from largest to smallest, skips a session whose load was already tried at the same call, and stops a branch as soon as it has as many sessions as the best answer so far.

It fits the pattern closely. The only change from the lesson is that the answer is the number of buckets rather than a yes or no, which is why the walk has to keep the best answer instead of stopping at the first one.

## Hard: 1815, Maximum Number of Groups Getting Fresh Donuts

Groups arrive at a counter that bakes in fixed batches, and a group is happy when the batch counter is empty as it arrives. The question is the largest number of happy groups over every order of the groups. It is bucket assignment over remainders: a group whose size is a multiple of the batch size is always happy, two groups whose remainders add to the batch size make one happy group between them, and the rest are searched by trying one group of each remaining remainder and remembering the state.

It fits the pattern closely and it is the hardest of the three. The pruning is not a sort but a memory: two orders that leave the same counts of each remainder lead to the same future, so the walk remembers what each state is worth.

## What the three do not do

None of the three needs the lesson's exact question, and none of them is solved by copying the lesson's code. The session problem changes the answer from a yes to a count, and the donut problem changes the state from bucket sums to counts of remainders.

The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which the pages describe.

![Diagram: The practice route](../diagrams/bucket-assignment-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2206: count the pairs"] --> B["1986: fewest sessions"]
 B --> C["1815: remainders and memory"]
 C --> D["Same walk, different answer"]
```

</details>

## How to work through them

Read 2206 first and note that it needs no search. Then write the session problem by hand on the three official examples before reading the solution, and check the count of sessions against the lower bound of the total divided by the session length, rounded up. Leave 1815 until the first two are clear, because its pruning is a memory rather than a rule.
