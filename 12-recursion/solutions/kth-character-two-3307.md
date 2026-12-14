# Solution: Find the K-th Character in String Game II (3307)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 3307](../diagrams/tower-of-hanoi-solution-3307.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start from k and the operations"] --> B
 B["Find m: 2 to the m is at least k"] --> C
 C["k is 1: the letter a"] --> D
 D["Else it came from k minus half"] --> E
 E["Add one if operation m has type 1"]
```

</details>

## Problem and contract

[Problem 3307](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/) starts with `word = "a"` and gives a positive integer `k` and an array `operations`. If `operations[i] == 0`, append a copy of the word to itself. If `operations[i] == 1`, change every letter to the next letter of the alphabet and append that to the word, with `z` going to `a`. Return the k-th character of the word after all the operations. Official examples: `k = 5, operations = [0,0,0]` gives `a` and `k = 10, operations = [0,1,0,1]` gives `b`. Official constraints: `1 <= k <= 10^14`, `1 <= operations.length <= 100`, each operation is 0 or 1, and the word has at least `k` characters after all the operations.

## Approach

After `m` operations the word has `2^m` characters, whatever the types. Find the smallest `m` with `2^m` at least `k`. If `k` is 1 the letter is `a`. Otherwise position `k` is in the second half, which operation `m` made, and it equals the letter at position `k - 2^(m - 1)` moved on by one when `operations[m - 1]` is 1, and unchanged when it is 0. The call asks the same question for the smaller position, and the operations after `m` do not matter. Each call removes the highest bit of `k - 1`, so the calls are the number of one bits in `k - 1` plus one, at most 48 for 10^14, and the depth is the same, which is safe for Java. The count of a letter is kept below 26 by the remainder. The call reads `operations[m - 1]`, which the official guarantee makes a valid index.

## Native code

```java
/** Standalone solution for the second game: the word after m operations has 2^m characters, so a k in the second half is a copy of position k minus half, with one added letter when that operation was type 1. */
public final class KthCharacterTwo {
    public char kthCharacter(long k, int[] operations) {
        return (char) ('a' + shift(k, operations, new int[1]));
    }

    /** The calls made for this k, counted by running the search. */
    public int calls(long k, int[] operations) {
        int[] calls = new int[1];
        shift(k, operations, calls);
        return calls[0];
    }

    private int shift(long k, int[] ops, int[] calls) {
        calls[0]++;
        if (k == 1) return 0;
        int m = 0;
        long len = 1;
        while (len < k) {
            len *= 2;
            m++;
        }
        int inner = shift(k - len / 2, ops, calls);
        return ops[m - 1] == 1 ? (inner + 1) % 26 : inner;
    }
}
```

## Complexity

Time O(log k) calls, each with a loop to find `m`, so O(log^2 k) steps. Space O(log k). The largest input, `k = 10^14`, makes 31 calls when 100 operations are all of type 1 or all of type 0.

## What was tested

The official examples above, every position of 400 random operation lists of up to 10 operations against the word built by running them, and `k = 10^14` and its neighbor against the reading of the bits of `k - 1` with 100 operations, in the module tests, plus 10000 random cases from a separate harness (seed 1051): 10000 small ones against the building oracle and 2000 with 100 operations and `k` up to 10^14 against the bits. The two oracles are different methods from the recursion.

## Mistakes to avoid

- Reading `operations[m]` and not `operations[m - 1]`.
- Building the word, which has up to 10^14 characters.
- Using an int for `k`, which overflows at 2 billion.
- Forgetting the remainder, so a letter passes `z`.
- Counting the operation that made the first half instead of the one that made the second.
