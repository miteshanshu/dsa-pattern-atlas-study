# Two-anchor practice and order-sensitive contrasts

I use Medium 18 as the direct source-pattern exercise. The Easy and Hard problems ask what happens when original order becomes part of validity. They train the contract check that must happen before sorting. Calling all three sorted Four Sum problems would teach the wrong recognition rule.

![Diagram: Two-anchor practice and order-sensitive contrasts](../diagrams/two-anchor-quadruples-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the answer and order contract"] --> B["Easy1995: ordered sum relation"]
 A --> C["Medium18: unique four-value output"]
 A --> D["Hard2552: ordered crossing inequality"]
 B --> E["Temporal suffix differences"]
 C --> F["Sort; two anchors; pair frontier"]
 D --> G["Waiting triple states; no sorting"]
```

</details>

[Editable source](../diagrams/two-anchor-quadruples-practice.mmd).

## Easy, Count Special Quadruplets,1995

[Official problem](https://leetcode.com/problems/count-special-quadruplets/) requires a<b<c<d and nums [a]+nums [b]+nums [c]=nums [d], with length 4..50 and values 1..100. It is free Easy. A four-loop baseline is feasible at that limit. The optimized route keeps suffix differences as the second index moves left. It practises temporal separation and multiplicity, not value sorting. [Separate solution](../solutions/special-1995.md).

<details><summary>Hint 1, preserve the question</summary>

Try [6,1,2,3]. Sorting changes its answer, so keep original order.

</details>

<details><summary>Hint 2, split the equation</summary>

Rewrite the sum as nums [a]+nums [b]=nums [d]-nums [c]. Which side must end before the other begins?

</details>

<details><summary>Hint 3, grow a legal suffix</summary>

Walk b leftward. Add every pair with c=b+1 and d>c to a frequency table before querying a<b. Older pairs already have larger c and remain valid.

</details>

## Medium,4 Sum,18

[Official problem](https://leetcode.com/problems/4sum/) asks for unique value quadruplets from four distinct positions. It is free Medium, length 1..200, values and target within plus/minus 1000000000. Sorting and two fixed elements fit directly. The existing [original solution](../../problem-sets/four-sum-unique-values.md) and [complete Arrays teaching](../../04-arrays/notes/17-four-sum.md) stay unchanged, not counted as new native work. Contrast their unique output with the new occurrence library on five zeros.

<details><summary>Hint 1, define uniqueness</summary>

Five zeros give one value answer but five selections of positions. Which does the official problem want?

</details>

<details><summary>Hint 2, choose owners</summary>

Fix the first two values in a sorted copy. Search only the suffix after the second anchor.

</details>

<details><summary>Hint 3, skip within the current owner</summary>

Skip a repeated second anchor only when second>first+1. After equality skip used endpoint values. Compute the complete sum in long before comparing.

</details>

## Hard, Count Increasing Quadruplets,2552

[Official problem](https://leetcode.com/problems/count-increasing-quadruplets/) requires i<j<k<l and nums [i]<nums [k]<nums [j]<nums [l]. It is free Hard and the input is a permutation 1.. n with 4<=n<=4000. Sorting destroys the crossing middle inequality. Keep a count of earlier triples waiting for a later closing value. This is a deliberate state-counting transfer, not a sorted sum algorithm or completion of a later DP source row. [Separate solution](../solutions/increasing-2552.md).

<details><summary>Hint 1, reject the tempting sort</summary>

A sorted permutation has nums [j]<nums [k], opposite the required middle comparison. Keep positions fixed.

</details>

<details><summary>Hint 2, retain partial answers</summary>

For each possible j, count earlier i, j, k states that already satisfy nums [i]<nums [k]<nums [j]. A later l can close them when its value exceeds nums [j].

</details>

<details><summary>Hint 3, give the new position one role per comparison</summary>

Sweep a new position x. For each earlier j, values below nums [x] close waiting triples and increase the count of possible earlier i. Values above nums [x] let x act as k and add that earlier-i count to the state for j.

</details>

## Another Medium comparison

[454,4 Sum II](https://leetcode.com/problems/4sum-ii/) chooses one position from each independent input role. Reuse the [existing hashing solution](../../08-hashing/solutions/four-sum-count-454.md) and [role-count guide](../../problem-sets/four-array-zero-counts.md) unchanged. It illustrates pair frequencies without the shared-array overlap issue. It does not replace 18 or this source row.

## Local evidence and revision

Both new native classes compile separately with their official Java signatures. Packaged adapters have identical method bodies.1995 passes 30000 independent four-loop queries and all three official examples.2552 passes 76224 four-loop checks, including every permutation of lengths 4..8 and 30000 seeded permutations, plus both official examples and a 4000-element block construction with exact count 1000000000000. Repeated calls have no retained state. These are local validations, not online verdicts or personal solved claims.

The full isolated Java 17 project passes 1471 tests in 195 suites across 35 modules twice. Nine new JUnit methods cover the core and two native transfers. Before coding, state why sorting is permitted or forbidden, what counts as a different answer, what makes selected positions disjoint, and which numeric type holds the final count.

[Chapter](../README.md) | [Repository](../../README.md)
