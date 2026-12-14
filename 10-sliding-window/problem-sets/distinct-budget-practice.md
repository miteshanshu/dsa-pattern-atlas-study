# Spend the right budget before choosing a window

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified route and scope

Current official statements, all examples, constraints, difficulties and Java starters were read for these three free problems. No online execution or personal solve history is claimed. The direct paid 340 identity was verified but its official statement and starter were unavailable; no full current contract is claimed for it. No unrelated Easy problem is added.

Medium [904 Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) is a direct at-most-two-types reduction. Medium [2958 Length of Longest Subarray With at Most K Frequency](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/) changes the budget to copies per type. Hard [992 Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) changes the objective to exact-counting through nested at-most sets. Earlier 992 implementations remain unchanged, and later source 10.10 is still unfinished.

## Increasing hints

<details>
<summary>What range is being selected?</summary>

Every problem here chooses a contiguous range. Fruit 904 spends basket types, 2958 spends a separate copy budget for each key, and 992 counts exact support.

</details>

<details>
<summary>What must the state know after one expiry?</summary>

A membership bit cannot tell whether another copy remains. Track positive multiplicities and erase a key only at zero.

</details>

<details>
<summary>Which condition can a new value break?</summary>

For a distinct budget, check support size. For 2958, only the incoming value can newly exceed its own cap. These are different loops.

</details>

<details>
<summary>When is the range safe to measure?</summary>

The authored implementations fully repair before measuring. One expired position is not always enough. For [1, 1, 2], distinct budget 1 needs both old 1 positions removed.

</details>

<details>
<summary>How many ranges end at one right boundary?</summary>

If left is the earliest valid at-most start, all right-left+1 suffixes are valid. Add that number using long.

</details>

<details>
<summary>How does exact support become a difference?</summary>

Count all ranges with at most K types and subtract all with at most K-1 types. Use separate passes here; the earlier simultaneous-frontier solution stays unchanged.

</details>

## Separate original solutions

Read [904 type budget](../solutions/distinct-budget-fruit-904.md), [2958 multiplicity cap](../solutions/distinct-budget-frequency-2958.md) and [992 two at-most passes](../solutions/distinct-budget-two-pass-992.md) only after attempting the reductions. Each solution has its own diagram, proof, costs, native source and exact packaged adapter. See the [state comparison](../comparisons/distinct-budget-state-contracts.md) before sharing a loop between them.

## Revision

Explain the counted set before writing code. Are repeats free? Is the limit on types or copies? Does the result need an actual valid witness or only a number? Is zero budget allowed by the reusable API or this specific official problem? What keeps the returned count within the native signature's bounds?

## Visual explanation

![Diagram: Spend the right budget before choosing a window](../diagrams/distinct-budget-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fruit limits distinct fruit types to two"] --> B
 B["Frequency cap limits each key multiplicity"] --> C
 C["Exact distinct asks for a count not a length"] --> D
 D["Read hints before separate solutions"] --> E
 E["Verify all official examples locally"] --> F
 F["Do not complete later source occurrences"]
```

</details>

[Editable diagram source](../diagrams/distinct-budget-practice.mmd).
