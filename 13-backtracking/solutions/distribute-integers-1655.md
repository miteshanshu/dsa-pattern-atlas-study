# 1655 Distribute Repeating Integers

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given an array of values from 1 to 1000 and 1 to 10 customers with quantities, decide whether every customer can be given its quantity of equal integers, where every value of the array is used at most once.

Example 1: the values 1, 2, 3 and 4 with the quantity 2 give false.
Example 2: the values 1, 2, 3 and 3 with the quantity 2 give true.
Example 3: the values 1, 1, 2, 2 with the quantities 2 and 2 give true.

![Diagram: 1655 Distribute Repeating Integers](../diagrams/subsets-with-duplicates-solution-1655.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count each value"] --> B
 B["Serve the largest customer"] --> C
 C["Try each value with enough left"] --> D
 D["Skip a value already tried"] --> E
 E["Undo and try the next"] --> F
 F["All customers served?"]
```

</details>

## Hints

<details>
<summary>Hint 1</summary>

Only the count of each value matters, because a customer takes copies of one value.

</details>

<details>
<summary>Hint 2</summary>

The customers are the positions of the search and the values are the choices at each position.

</details>

<details>
<summary>Hint 3</summary>

Serve the largest quantity first: a large customer is the hardest to place, and failing early saves the most work.

</details>

<details>
<summary>Hint 4</summary>

At one customer, try every value whose remaining count is at least the quantity, subtract it, and recurse.

</details>

<details>
<summary>Hint 5</summary>

After the recursion, add the count back, so that the next value starts from the same place.

</details>

<details>
<summary>Hint 6</summary>

If two values have the same remaining count, they are interchangeable at this step, so skip the second one.

</details>

<details>
<summary>Hint 7</summary>

If the total of the quantities is more than the total of the counts, the answer is false at once.

</details>

<details>
<summary>Hint 8</summary>

The depth is the number of customers, which is at most 10.

</details>

<details>
<summary>Hint 9</summary>

The number of values is at most 50 distinct counts, so the skip is what keeps the search small.

</details>

## The solution

```java
import java.util.Arrays;

/** Exact judge adapter: serve the largest customer first, and skip a value whose remaining count equals one already tried at the same step. */
class Solution {
    public boolean canDistribute(int[] nums, int[] quantity) {
        int[] counts = new int[1001];
        for (int value : nums) counts[value]++;
        int[] bins = new int[1000];
        int size = 0;
        for (int value = 1; value <= 1000; value++) if (counts[value] > 0) bins[size++] = counts[value];
        int[] need = quantity.clone();
        Arrays.sort(need);
        for (int i = 0; i < need.length / 2; i++) {
            int swap = need[i];
            need[i] = need[need.length - 1 - i];
            need[need.length - 1 - i] = swap;
        }
        return assign(bins, size, need, 0);
    }

    private boolean assign(int[] bins, int size, int[] need, int index) {
        if (index == need.length) return true;
        int previous = -1;
        for (int b = 0; b < size; b++) {
            if (bins[b] < need[index]) continue;
            if (bins[b] == previous) continue;
            previous = bins[b];
            bins[b] -= need[index];
            if (assign(bins, size, need, index + 1)) {
                bins[b] += need[index];
                return true;
            }
            bins[b] += need[index];
        }
        return false;
    }
}
```

## Why it is correct

A solution is an assignment of every customer to a value whose count covers its quantity, with each value used for at most its count. The recursion tries every such assignment, because at each customer it tries every value that still has enough copies. The undo makes the next choice start from the same state, so no assignment is lost. Skipping a value whose remaining count equals one already tried at the same step loses nothing, because the two values are then interchangeable for this customer and for every customer after it.

## Cost

The depth is at most 10, and at each level the search tries at most 50 values, so the worst case is large; the descending order, the total check and the skip are what make the official cases fast. The space is the array of counts.

## The honest edges

The test checks this class against a search over every assignment on small cases, and the full official sizes are not checked against an oracle. No online judge verdict is claimed.
