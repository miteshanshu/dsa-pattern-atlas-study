# 392. Is Subsequence

## The statement

Two strings, and whether the first is a subsequence of the second.

## Hints

1. Walk the longer string once, keeping a position in the shorter one.
2. A character that matches advances the shorter pointer, and one that does not advances nothing.
3. The answer is yes when the shorter pointer has passed its last character.

## The solution

```java
    /** Whether s is a subsequence of t. */
    public static boolean isSubsequence(String s, String t) {
        int wanted = 0;
        for (int i = 0; i < t.length() && wanted < s.length(); i++) {
            if (t.charAt(i) == s.charAt(wanted)) {
                wanted++;
```

## Why one pass is enough

Every character of the longer string is read once, and the shorter pointer only moves forward when it matches. Reading further can never un-match an earlier character, so stopping as soon as the shorter pointer passes its end is safe.

## What it costs

One pass over the longer string and constant extra space.

## On the official examples

abc is a subsequence of ahbgdc, and axc is not, because the c has no position after the b that was matched.

## Where to read next

- [Practice](../problem-sets/int-practice.md)
- [Two pointers for order-preserving subsequence matching](../../patterns/subsequence-two-pointers.md)

![Diagram: Is Subsequence](../diagrams/int-solution-392.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Walk the longer string] --> B[Match advances the shorter]
    B[Match advances the shorter] --> C[No match advances nothing]
    C[No match advances nothing] --> D[Yes when it passes the end]
```

</details>
