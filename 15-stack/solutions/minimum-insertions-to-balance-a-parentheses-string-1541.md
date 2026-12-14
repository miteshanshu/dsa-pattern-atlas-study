[Stack](../README.md) | [Repository root](../../README.md)

# 1541 Minimum Insertions to Balance a Parentheses String

## What the problem asks

A string of round brackets where every opener has to be closed by two consecutive closers, and the answer is the fewest characters to insert anywhere to reach that. The official statement is at https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The rule makes a pair of closers the unit, so a closer is never read on its own.

</details>

<details>
<summary>Hint two</summary>

An opener followed by one closer is one insertion short, and an opener with nothing after it is two short, so the count of openers left at the end is doubled.

</details>

<details>
<summary>Hint three</summary>

A closer with no opener open needs an opener before it, which can be paid for as it happens, exactly as the plain counter pays for a dip.

</details>

## The solution

The pass walks the string with an open count. An opener adds one. A closer is read with the character after it: if that character is also a closer, the index steps over it, and otherwise one insertion pays for the missing partner. Then the closer closes an opener, and if there is none open, one insertion pays for an opener and the count returns to zero. What is left open at the end needs two closers each.

```java
    public static int minInsertions(String s) {
        int open = 0;
        int additions = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                if (i + 1 < s.length() && s.charAt(i + 1) == ')') {
                    i++;
                } else {
                    additions++;
                }
                open--;
                if (open < 0) {
                    additions++;
                    open = 0;
                }
            }
        }
        return additions + 2 * open;
    }
```

The doubling at the end is the only place the two closer grammar shows up in the arithmetic. Everything else is the plain counter with a two character step.

## Complexity

One pass, and the index moves twice when a pair of closers is read, so the time is the length of the string and the space is constant.

## Where it goes wrong

- Reading each closer on its own, which charges two insertions for a pair that needs none.
- Forgetting to step over the second closer of a pair, which then reads it again as a lone closer.
- Not returning the open count to zero after paying for a closer, which makes a later opener repay an old debt.
- Charging one insertion for an opener left at the end instead of two.
- Charging two for a closer with no opener, which needs one opener and not a pair.

![Diagram: A closer is read with its pair](../diagrams/bc-solution-1541.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read a closer with its pair"]
 A --> B["A lone closer costs one"]
 B --> C["A pair needs an opener"]
 C --> D["Sum additions and open"]
```

</details>
