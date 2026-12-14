[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1707. Maximum XOR With an Element From Array

## What the problem asks

An array and a list of queries are given, each query holding a value and a limit, and the answer to a query is the largest XOR with an array value no larger than the limit, or minus one when every value is larger.

The official contract is at https://leetcode.com/problems/maximum-xor-with-an-element-from-array/ and its examples answer `[3,3,7]` and `[15,-1,5]`.

## Three hints, in order

- A query only cares about the values at or below its limit.
- Sorting the values and the queries by the limit turns every query into "insert a few more values, then ask".
- A binary trie answers the ask in thirty-one steps.

## The solution

```java
    public static int[] maximizeXor(int[] nums, int[][] queries) {
        if (nums == null || queries == null) {
            throw new IllegalArgumentException("missing values or queries");
        }
        if (nums.length == 0 || queries.length == 0) {
            throw new IllegalArgumentException("empty values or queries");
        }
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int[][] order = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++) {
            if (queries[i] == null || queries[i].length != 2) {
                throw new IllegalArgumentException("bad query at " + i);
            }
            order[i][0] = queries[i][1];
            order[i][1] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(a[0], b[0]));
        int[][] child = new int[2][(sorted.length + 1) * 32];
        int nodes = 1;
        int[] answer = new int[queries.length];
        int added = 0;
        for (int[] entry : order) {
            int limit = entry[0];
            int index = entry[1];
            while (added < sorted.length && sorted[added] <= limit) {
                int node = 0;
                for (int bit = 30; bit >= 0; bit--) {
                    int side = (sorted[added] >>> bit) & 1;
                    if (child[side][node] == 0) {
                        child[side][node] = nodes++;
                    }
                    node = child[side][node];
                }
                added++;
            }
            if (added == 0) {
                answer[index] = -1;
                continue;
            }
            int value = queries[index][0];
            int node = 0;
            int found = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int side = (value >>> bit) & 1;
                int wanted = 1 - side;
                if (child[wanted][node] != 0) {
                    found |= 1 << bit;
                    node = child[wanted][node];
                } else {
                    node = child[side][node];
                }
            }
            answer[index] = found;
        }
        return answer;
    }
```

The values are sorted once, and the queries are answered in increasing order of limit while the trie grows. A query whose limit is below the smallest value finds the trie empty, which is exactly the minus-one case.

## What it costs

- One sort of the values and one of the queries.
- One trie of at most one node per prefix of a value.
- Linear in the values and the queries times the width, after the sorts.

## What the tests check

- Both official examples, a limit below every value, and a limit that matches a value exactly.
- The agreement with comparing every allowed value on five hundred random cases.
- Missing values or queries, an empty query list and a malformed query, all refused.

![Diagram: sort by limit, insert, ask](../diagrams/mx-solution-1707.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort values and queries by limit] --> B[Insert values up to the limit]
  B --> C[Ask the trie for the best XOR]
  C --> D[Nothing inserted means minus one]
```

</details>
