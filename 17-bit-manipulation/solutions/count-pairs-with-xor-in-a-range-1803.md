[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1803. Count Pairs With XOR in a Range

## What the problem asks

A list of values and two limits are given, and the question is how many pairs have an xor between the limits, inclusive.

The official contract is at https://leetcode.com/problems/count-pairs-with-xor-in-a-range/ and its examples answer `6` and `8`.

## Three hints, in order

- A range is two counts and a subtraction: below the upper limit plus one, minus below the lower limit.
- A trie of bits answers one count in a pass over the bits.
- Count a value against what is already inserted, then insert it, so each pair is counted once.

## The solution

```java
    public static int countPairs(int[] values, int low, int high) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("no values");
        }
        if (low < 0 || high < low) {
            throw new IllegalArgumentException("bad range " + low + " " + high);
        }
        BitTrieWalk trie = new BitTrieWalk();
        long counted = 0;
        for (int value : values) {
            counted += trie.countBelow(value, (long) high + 1) - trie.countBelow(value, low);
            trie.insert(value);
        }
        return (int) counted;
    }
```

Each value is counted against the values before it, which is exactly the pairs whose second index is this one, and only then inserted. The two counts are the range split into a difference, and the long arithmetic keeps the sum inside range until the cast.

## What it costs

- Two walks per value, each one step per bit, plus one insert per value.
- A tree of at most one node per bit per value.
- No pair comparison at all, against the square of the list for the obvious route.

## What the tests check

- Both official examples, a single value, equal values and three equal values.
- A reversed range and an empty list, both refused.
- The agreement with comparing every pair on three hundred random arrays in the walk's own test and two hundred more here.

![Diagram: count below, subtract, insert](../diagrams/bt-solution-1803.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each value] --> B[Count below high plus one]
  B --> C[Count below low]
  C --> D[Subtract, then insert]
```

</details>
