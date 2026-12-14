[Queue](../README.md) | [Repository root](../../README.md)

# 91. Decode Ways

## What the problem asks

A string of digits is read as letters, where `1` to `26` stand for `A` to `Z`, one digit or two at a time. The question is how many readings the string has.

The official contract is at https://leetcode.com/problems/decode-ways/ and its examples answer `2` for `12`, `3` for `226`, and `0` for `06`.

## Three hints, in order

- A reading starts at an index and consumes one digit, or two when the pair is between 10 and 26, so the count from an index depends only on later indexes.
- A zero cannot start a reading, and the end of the string counts as one finished reading.
- Remember the count for each index, or the same suffix is counted again and again from both branches.

## The solution

```java
    public int numDecodings(String s) {
        Integer[] memo = new Integer[s.length() + 1];
        return count(s, 0, memo);
    }

    private int count(String s, int index, Integer[] memo) {
        if (index == s.length()) {
            return 1;
        }
        if (s.charAt(index) == '0') {
            return 0;
        }
        if (memo[index] != null) {
            return memo[index];
        }
        int total = count(s, index + 1, memo);
        if (index + 1 < s.length()) {
            int pair = (s.charAt(index) - '0') * 10 + (s.charAt(index + 1) - '0');
            if (pair >= 10 && pair <= 26) {
                total += count(s, index + 2, memo);
            }
        }
        memo[index] = total;
        return total;
    }
```

The end of the string returns one, because a reading that consumed the whole string is a finished reading. A zero returns zero, because no letter starts with zero and a pair like `06` is not a letter either.

## What it costs

- One entry per index, so linear space in the length of the string.
- Each index is counted once, so linear time.
- Without the memo the two branches reach the same indexes, which is exponential.

## What the tests check

- All three official examples, a single digit and `10`.
- Three hundred random digit strings of up to eight digits, each compared against a plain count with no memo.


![Diagram: read one digit or two](../diagrams/rv-solution-91.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read one digit"]
 A --> B["Or read two digits"]
 B --> C["Remember the index"]
```

</details>
