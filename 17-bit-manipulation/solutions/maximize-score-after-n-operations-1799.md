[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1799. Maximize Score After N Operations

## What the problem asks

An array of an even length is given, and pairs are removed one at a time; the i-th pair scores i times its gcd, and the question is the largest total.

The official contract is at https://leetcode.com/problems/maximize-score-after-n-operations/ and its examples answer `1`, `11` and `14`.

## Three hints, in order

- The state is which values are already used, so a mask of the values is enough.
- The step number is the number of pairs already taken plus one, which is the mask's bit count divided by two plus one.
- For each mask, try every pair of unused values and keep the best score.

## The solution

```java
    public static int maxScore(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (nums.length == 0 || nums.length % 2 != 0) {
            throw new IllegalArgumentException("odd number of values: " + nums.length);
        }
        int n = nums.length;
        int[] best = new int[1 << n];
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (best[mask] < 0) {
                continue;
            }
            int step = Integer.bitCount(mask) / 2 + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    continue;
                }
                for (int j = i + 1; j < n; j++) {
                    if ((mask & (1 << j)) != 0) {
                        continue;
                    }
                    int next = mask | (1 << i) | (1 << j);
                    int score = best[mask] + step * gcd(nums[i], nums[j]);
                    if (score > best[next]) {
                        best[next] = score;
                    }
                }
            }
        }
        return best[(1 << n) - 1];
    }
```

The table is indexed by the mask of used values, and the step is read from the mask rather than carried as a parameter, which is what lets the same table answer every ordering of the pairs. The table is filled from the empty mask upward, so every state it reads is already final.

## What it costs

- Two to the n masks, each trying every pair of unused values.
- One number per mask.
- No recursion, and no repeated work across orderings.

## What the tests check

- All three official examples.
- Two equal values, and the refusals of a missing array, an empty array and an odd length.
- The agreement with an independent search over every pairing and every order on five hundred random arrays.

![Diagram: mask of used values, pair, score](../diagrams/ss-solution-1799.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Mask of used values]
  B --> C[Take a pair]
  C --> D[Score step times gcd]
  D --> E[Keep the best per mask]
```

</details>
