[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1569. Number of Ways to Reorder Array to Get Same BST

## The statement

Given a permutation, insert its values in order into an empty search tree. Count how many other orders build the same tree, modulo one billion and seven.

## Hints

1. The first value of any order that builds the same tree must be the same root.
2. The values smaller than the root must appear in their original relative order among themselves, and the same holds for the larger values.
3. The two sequences can interleave in any way, so multiply by the number of ways to choose the places of the left sequence, then subtract the original order.

## The solution

```java
public final class Q1569 {

    private static final long MOD = 1_000_000_007;

    private Q1569() {
    }

    public static int numOfWays(int[] nums) {
        long[][] choose = new long[nums.length + 1][nums.length + 1];
        for (int n = 0; n <= nums.length; n++) {
            choose[n][0] = 1;
            for (int k = 1; k <= n; k++) {
                choose[n][k] = (choose[n - 1][k - 1] + choose[n - 1][k]) % MOD;
            }
        }
        List<Integer> values = new ArrayList<>();
        for (int value : nums) {
            values.add(value);
        }
        return (int) ((ways(values, choose) - 1 + MOD) % MOD);
    }

    private static long ways(List<Integer> values, long[][] choose) {
        if (values.size() <= 1) {
            return 1;
        }
        int root = values.get(0);
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        for (int i = 1; i < values.size(); i++) {
            if (values.get(i) < root) {
                left.add(values.get(i));
            } else {
                right.add(values.get(i));
            }
        }
        long inner = ways(left, choose) * ways(right, choose) % MOD;
        return inner * choose[values.size() - 1][left.size()] % MOD;
    }
}
```

## What it costs

One pass per level of the recursion to split the values, so the time is the size times the depth in the worst case, and the space is the table of binomial counts plus the depth. The table is filled once, before the recursion.

## On the official examples

- `[2, 1, 3]` gives one, because only the order `[2, 3, 1]` builds the same tree besides the original.
- `[3, 4, 5, 1, 2]` gives five.
- `[1, 2, 3]` gives zero, because a chain has exactly one order that builds it.

## What to watch

- Forgetting to subtract the original order, which is one of the counted ones.
- Taking the modulo only at the end, which overflows before the answer is reached.
- Assuming the two sides can be reordered internally, when each side keeps its own relative order.

![Diagram: the root splits the rest](../diagrams/ins-solution-1569.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The first value is the root] --> B[Split the rest by it]
  B --> C[Left and right keep their order]
  C --> D[Interleave both sides]
  D --> E[Multiply by the choice count]
  E --> F[Subtract the original order]
```

</details>

## Where to read next

[The practice route](../problem-sets/ins-practice.md) lists both problems in the order this row recommends.
