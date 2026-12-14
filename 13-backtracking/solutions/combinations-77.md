# 77 Combinations

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given two integers n and k, return every combination of k numbers chosen from the range 1 to n. The limits are 1 to 20 for n, and k between 1 and n.

![Diagram: Combinations](../diagrams/combination-sum-solution-77.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Loop from a start"] --> B
 B["Take one number"] --> C
 C["Next start is one more"] --> D
 D["Stop at k numbers"] --> E
 E["Copy the answer"] --> F
 F["Undo and continue the loop"]
```

</details>

## Approach

The search takes the numbers in increasing order. A call holds the next number it may take, adds one number to the answer, and calls itself with the next start as one more than the number it took. That is the no reuse rule of this row in its loop form: the start index moves forward, so a number is taken at most once and the same set is never built in two orders.

```java
import java.util.ArrayList;
import java.util.List;

/** Exact judge adapter for LeetCode 77. */
class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> out = new ArrayList<>();
        walk(n, k, 1, new ArrayList<>(), out);
        return out;
    }

    private void walk(int n, int k, int start, List<Integer> current, List<List<Integer>> out) {
        if (current.size() == k) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int value = start; value <= n; value++) {
            current.add(value);
            walk(n, k, value + 1, current, out);
            current.remove(current.size() - 1);
        }
    }
}
```

## Why it is correct

Every answer holds k numbers in increasing order, and any such list is reachable by taking its numbers one at a time, each from the numbers after the previous one. So every combination is built. Two different paths take different numbers at some position, so they give different lists, and the increasing order means no list is built twice. The call stops exactly when the answer holds k numbers, which is why no answer is longer or shorter than k.

## Cost

The number of answers is the number of ways to choose k numbers from n. The search does one call per node of its tree, and the tree has about twice as many nodes as answers in the worst case, so the time is the number of answers times k for the copying. The space is the depth of the recursion, which is k, plus the answers themselves.

## Edges

n equal to 1 with k equal to 1 gives the single answer 1. k equal to n gives the single answer that holds every number from 1 to n. n equal to 20 with k equal to 10 has 184756 answers, which is the largest case of the official limits and the reason the answers are copied into new lists.

## What is checked

The tests run the two official examples with their exact lists and compare the class against an enumeration over the bit masks of the numbers from 1 to n on 200 random cases with n up to 10. No online judge verdict is claimed.
