# 1053. Previous Permutation With One Swap

## The statement

Given an array of positive integers, return the lexicographically largest arrangement smaller than the array that exactly one swap of two entries can reach, or the array itself when no swap makes it smaller.

## Hints

1. Scan from the right for the first position that has a smaller value somewhere after it.
2. Swap in the largest value that is still smaller than the one there.
3. Take the leftmost copy of that value, so the result stays as large as possible.

## The solution

```java
    /** The largest array below the input reachable with exactly one swap. */
    public static int[] prevPermOpt1(int[] arr) {
        int n = arr.length;
        for (int i = n - 2; i >= 0; i--) {
            int best = -1;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[i] && (best < 0 || arr[j] > arr[best])) {
                    best = j;
                }
            }
            if (best >= 0) {
                int j = best;
                while (j - 1 > i && arr[j - 1] == arr[best]) {
                    j--;
                }
                int[] out = arr.clone();
                int swap = out[i];
                out[i] = out[j];
                out[j] = swap;
                return out;
            }
        }
        return arr.clone();
    }
```

## What it costs

The outer scan and the inner search make the time quadratic in the length, and the extra space is one copy of the array. A single pass from the right can find the same pair in linear time by tracking the best candidate as it goes.

## On the official examples

- `3, 2, 1` gives `3, 1, 2`: the input is the largest arrangement of its values, so the answer is the one just below it.
- `1, 1, 1` gives `1, 1, 1`: no swap makes it smaller.
- `3, 1, 1, 3` gives `1, 3, 1, 3`: the first value drops to the 1 beside it, which is the largest value below 3 in the array.

The demo prints these as `q1053 first [3, 1, 2] brute [3, 1, 2]`, `q1053 second [1, 1, 1] brute [1, 1, 1]` and `q1053 third [1, 3, 1, 3] brute [1, 3, 1, 3]`.

## Why the leftmost copy

If the value being swapped in appears more than once, taking the leftmost copy keeps the larger values to its right where they are, so the result is larger than it would be with a later copy. That is the same "stay as large as possible" rule as the row's own problem, applied to the arrangement instead of the alphabet.

## Where to read next

- [Practice](../problem-sets/lxc-practice.md)
- [The ledger](../worked-examples/lxc-ledger.md)
- [Lexicographical greedy with a feasible prefix](../../patterns/lexicographical-feasible-prefix.md)
- [Chapter 21](../README.md)

![Diagram: previous permutation with one swap](../diagrams/lxc-solution-1053.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Scan from the right] --> B[Find a position with a smaller value after it]
    B --> C[Pick the largest value below it]
    C --> D[Take its leftmost copy]
    D --> E[Swap and return]
```

</details>
