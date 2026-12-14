# 315. Count of Smaller Numbers After Self

## The statement

An array of integers. For each position, return how many values after it are smaller.

## Hints

1. Walk from the right so the values already seen are the ones after the current position.
2. A Fenwick tree over the ranks of the values answers how many seen values are below a rank in one query.
3. After the query, add the current value's rank so later positions can count it.

## The solution

```java
    /** The count of smaller values after each position. */
    public static List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = lowerBound(sorted, nums[i]) + 1;
        }
        int[] tree = new int[sorted.length + 2];
        List<Integer> counts = new ArrayList<>();
        for (int i = n - 1; i >= 0; i--) {
            counts.add(0, query(tree, rank[i] - 1));
            update(tree, rank[i]);
        }
        return counts;
    }
```

## Why ranks are enough

Only the order of the values matters, so each value is replaced by its rank among the sorted distinct values. Duplicates share a rank, and the query asks for ranks strictly below, which is what makes equal values count as not smaller.

## What it costs

One sort for the ranks, then one query and one update per position, each at the logarithm of the distinct values.

## The empty and single cases

An empty array returns an empty list, and a single value has nothing after it, so its count is zero without a special case.

![Diagram: smaller counts after each position](../diagrams/bk-solution-315.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Rank the values] --> B[Walk from the right]
    B[Walk from the right] --> C[Ask how many lower ranks were seen]
    C[Ask how many lower ranks were seen] --> D[Then add this rank]
```

</details>
