[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 389. Find the Difference

## What the problem asks

Two strings are given, the second being the first shuffled with one extra letter, and the question is that letter.

The official contract is at https://leetcode.com/problems/find-the-difference/ and its examples answer `e` and `y`.

## Three hints, in order

- XOR every character of the shorter string into a running value.
- XOR every character of the longer string into the same value, which cancels the pairs.
- Answer the character that is left, and refuse a missing string or a length that is not one more.

## The solution

```java
    public static char findTheDifference(String s, String t) {
        if (s == null || t == null) {
            throw new IllegalArgumentException("both strings are required");
        }
        if (t.length() != s.length() + 1) {
            throw new IllegalArgumentException("the second string carries exactly one more letter");
        }
        int seen = 0;
        for (int index = 0; index < s.length(); index++) {
            seen ^= s.charAt(index);
        }
        for (int index = 0; index < t.length(); index++) {
            seen ^= t.charAt(index);
        }
        return (char) seen;
    }
}
```

Every character that appears in both strings is XOR-ed twice and cancels, so what is left is the one character that appears once. The shuffle does not matter, which is why the order of the characters is never looked at.

## What it costs

- One pass over each string, so linear time.
- One number of memory, so constant space.
- No map and no sorting, which the problem's follow-up asks for.

## What the tests check

- Both official examples, which answer e and y.
- A repeated letter, a doubled letter and the whole alphabet, which answer a, e and z.
- A missing string and two extra letters, refused.
- The agreement with a counted answer on five hundred random pairs.

![Diagram: xor every character, the odd one is left](../diagrams/tg-solution-389.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Xor every character"]
 A --> B["The odd one is left"]
 B --> C["That letter is the answer"]
```

</details>
