[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 817. Linked List Components

Medium. A chain of unique integer values and an array that is a subset of those values are given. The answer is the number of maximal runs of consecutive nodes whose values all appear in the array. The chain holds at most ten thousand nodes, the values are distinct and each is smaller than the number of nodes, and the array holds at least one value and no duplicates.

## The examples

- The chain zero, one, two, three with zero, one and three wanted answers two, because zero and one are one run and three is another.
- The chain zero to four with zero, three, one and four wanted answers two, because zero and one are one run and three and four are another.

## The solution

A set is built from the array, and then one walk carries a single boolean that says whether the node before the current one was wanted. When the current node is wanted and the previous one was not, a run starts and the answer grows by one. When it is not wanted, the boolean goes false. Nothing else is remembered, because the answer only needs to know where runs begin.

The walk reads every node once and stops nowhere, which is the shape of this row's count: the answer depends on the whole chain, so no early stop is possible.

## What it costs

One pass over the array to build the set, one pass over the chain, and constant extra space beyond the set. The set is what turns the question about a value into a constant time lookup, and it is the only thing the walk needs to carry besides the boolean.

![Diagram: One walk with a set](../diagrams/sel-solution-817.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Mark the wanted values"] --> B["Walk the chain once"] --> C["A wanted node after an unwanted one starts a run"] --> D["Count the starts"] --> E["Answer the count"]
```

</details>

## How it relates to the row

This is the row's presence search applied to every node in turn, with the answer accumulated instead of returned. The boolean is the smallest piece of state that carries the previous answer forward, which is the same idea as the previous row's saved successor.

## Three hints

<details><summary>Hint 1</summary>

A run starts where a wanted node follows an unwanted one, or where a wanted node is first. Ask what single fact about the previous node is enough to tell those cases apart.

</details>

<details><summary>Hint 2</summary>

The values are distinct, so the set from the array needs no counting. Ask what the lookup costs per node and what that makes the whole walk.

</details>

<details><summary>Hint 3</summary>

The walk may not stop early, because the last node can start a run. Ask why a search that answers a count cannot stop at the first match.

</details>

## The accepted source

The class is kept in the chapter at native/linked-list-components/LinkedComponents.java, and the judge adapter is judge/linked-list-components/Solution.java.

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int numComponents(ListNode head, int[] nums) {
        Set<Integer> wanted = new HashSet<>();
        for (int value : nums) {
            wanted.add(value);
        }
        int components = 0;
        boolean inside = false;
        for (ListNode node = head; node != null; node = node.next) {
            boolean here = wanted.contains(node.val);
            if (here && !inside) {
                components++;
            }
            inside = here;
        }
        return components;
    }
}
```
