# Solution: Largest Number After Digit Swaps by Parity (2231)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2231](../diagrams/generate-permutations-solution-2231.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Turn the number into digits"] --> B
 B["A call fixes one position"] --> C
 C["Swap in a digit of the same parity"] --> D
 D["Call for the next position, swap back"] --> E
 E["At the end read the number"]
```

</details>

## Problem and contract

[Problem 2231](https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/) gives a positive integer `num`. You may swap any two digits of `num` that have the same parity. Return the largest possible value of `num` after any number of swaps. Official examples: `num = 1234` gives 3412 and `num = 65875` gives 87655. Official constraint: `1 <= num <= 10^9`.

## Approach

The digits are in one array. A call fixes one position. It swaps into the position each digit from there on that has the same parity as the digit now in the position, which refuses a swap between different parities, calls for the next position, and swaps back. At the end the digits are read as a number, and the call returns the largest. Every number the allowed swaps can reach is a leaf. This is the swapping form of the lesson. It is a weak fit: sorting the odd digits and the even digits apart and writing them back is simpler and faster, and the tests use that as the oracle. The search is kept to show the swapping form with a refusal, and it makes up to 986411 calls for the largest inputs.

## Native code

```java
/** Standalone solution: one call fixes one digit position by swapping in each later digit of the same parity, and swaps back. A leaf reads the digits as a number, and the call returns the largest. A swap between digits of different parity is refused. */
public final class ParitySwaps {
    public int largestInteger(int num) {
        return (int) best(Integer.toString(num).toCharArray(), 0, new int[1]);
    }

    /** The calls made for this number, counted by running the search. */
    public int calls(int num) {
        int[] calls = new int[1];
        best(Integer.toString(num).toCharArray(), 0, calls);
        return calls[0];
    }

    private long best(char[] d, int index, int[] calls) {
        calls[0]++;
        if (index == d.length) {
            long value = 0;
            for (char c : d) value = value * 10 + (c - '0');
            return value;
        }
        long top = -1;
        for (int j = index; j < d.length; j++) {
            if ((d[j] - d[index]) % 2 != 0) continue;
            char t = d[index];
            d[index] = d[j];
            d[j] = t;
            top = Math.max(top, best(d, index + 1, calls));
            t = d[index];
            d[index] = d[j];
            d[j] = t;
        }
        return top;
    }
}
```

## Complexity

Time: at most the sum of `d! / (d - k)!` calls for `d` digits of one parity, which is 986410 for nine even digits, and 986411 for 1000000000. Each leaf reads up to 10 digits. A sort does it in about `d log d`. Space O(d).

## What was tested

The official examples above, 1, 1000000000, and 2000 random numbers of up to 9 digits against sorting the digits by parity, in the module tests, plus 10000 random cases from a separate harness (seed 1050). The sort is a different method from the search.

## Mistakes to avoid

- Swapping digits of different parity.
- Forgetting to swap back before the next choice.
- Reading the digits as an int when a larger value could overflow, which a long avoids.
- Using this search where a sort is enough.
