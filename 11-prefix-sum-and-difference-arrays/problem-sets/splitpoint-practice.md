# Split-Point Optimisation Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records; every problem is free, and no online verdict is claimed. The saved records carry no Java method templates, so the method names are our own.

- [1013 Partition Array Into Three Parts With Equal Sum](https://leetcode.com/problems/partition-array-into-three-parts-with-equal-sum/) (Easy): two cuts where the prefix sum reaches a third and then two thirds of the total.
- [2100 Find Good Days to Rob the Bank](https://leetcode.com/problems/find-good-days-to-rob-the-bank/) (Medium): a prefix run array and a suffix run array, combined at every day.
- [2163 Minimum Difference in Sums After Removal of Elements](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/) (Hard): the smallest first sum and the largest second sum at every cut, kept by two heaps.

Honest edges. Problem 1013 has two cuts, so it is the plainest case of a prefix sum meeting a target. Problem 2100 combines two arrays of counts, not sums. Problem 2163 needs a heap on each side, which the chapter has not taught before, so it adds a heap pattern to the combination; the heap is used as a tool and not explained beyond what the page states. The standalone solutions do not call the module class, so the class methods are exercised by the module tests rather than by the natives.

![Diagram: the practice set](../diagrams/splitpoint-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1013: two cuts at a third and two thirds"] --> B
 B["2100: run arrays from both ends"] --> C
 C["2163: heaps keep each side best"] --> D
 D["Hints below, solutions at the end"]
```

</details>


## Hints

### 1013 Partition Array Into Three Parts With Equal Sum (Easy)

<details>
<summary>Hint 1</summary>
If the three parts have equal sums, what must the total be, and what must each part sum to?
</details>

<details>
<summary>Hint 2</summary>
The prefix sum must equal a third of the total where the first part ends and two thirds where the second part ends.
</details>

<details>
<summary>Hint 3</summary>
Scan once. Take the earliest place the prefix sum reaches a third, then look for a later place that reaches two thirds before the last element, so the third part is not empty.
</details>

### 2100 Find Good Days to Rob the Bank (Medium)

<details>
<summary>Hint 1</summary>
A day needs enough non-increasing days before it and enough non-decreasing days after it. Can each be counted for every day at once?
</details>

<details>
<summary>Hint 2</summary>
Scan from the left and count how many unbroken non-increasing steps end at each day. Scan from the right and count how many unbroken non-decreasing steps start at each day.
</details>

<details>
<summary>Hint 3</summary>
A day is good when both counts are at least time. A count cannot reach past the ends of the array, so no separate bounds check is needed.
</details>

### 2163 Minimum Difference in Sums After Removal of Elements (Hard)

<details>
<summary>Hint 1</summary>
After removal, the first part comes from some prefix and the second from the rest. Which cuts are possible?
</details>

<details>
<summary>Hint 2</summary>
At a given cut, take the n smallest elements of the left side for the first sum and the n largest of the right side for the second sum. The two choices do not affect each other.
</details>

<details>
<summary>Hint 3</summary>
Keep the n smallest of a growing prefix with a max-heap that drops its largest, store the sum at each cut, then sweep from the right with a min-heap that drops its smallest and take the least difference.
</details>

## Order

Do 1013 first to see a prefix sum find two cuts, then 2100 to see two arrays combined at every day, then 2163 to see the same combination when each side must keep the best chosen set. The [ledger](../worked-examples/splitpoint-ledger.md) traces the arrays by hand, and the three solutions ([1013](../solutions/three-part-split-1013.md), [2100](../solutions/good-days-2100.md), [2163](../solutions/removal-difference-2163.md)) embed the byte-for-byte sources each harness checks.
