[Stack](../README.md) | [Repository root](../../README.md)

# 2116. Check if a Parentheses String Can Be Valid

## What the problem asks

A bracket string comes with a lock string. Where the lock is `1` the bracket cannot change, and where it is `0` the bracket may become either an opening or a closing one. The question is whether the string can be made valid.

The official contract is at https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid/ and the four example pairs answer `true`, `true`, `false` and `true`.

## Three hints, in order

- An odd length can never be valid, so it is refused before any pass.
- Two numbers are enough: the lowest and the highest balance still reachable at the current position.
- The left to right pass makes sure no prefix is forced negative, and the right to left pass makes sure no suffix is forced negative, which is this row's direction.

## The solution

Each pass keeps a range. An unlocked bracket widens the range by one on the high side and lowers the low side by one, never below zero. A locked opening bracket raises both ends, and a locked closing bracket lowers both, which fails the pass as soon as the high end drops below zero. The string is valid when the left pass ends with a low end of zero and the right pass also ends at zero.

```java
    public static boolean canBeValid(String s, String locked) {
        int n = s.length();
        if (n % 2 == 1) {
            return false;
        }
        int low = 0;
        int high = 0;
        for (int i = 0; i < n; i++) {
            boolean free = locked.charAt(i) == '0';
            boolean open = s.charAt(i) == '(';
            if (free) {
                low = Math.max(0, low - 1);
                high++;
            } else if (open) {
                low++;
                high++;
            } else {
                low--;
                high--;
                if (high < 0) {
                    return false;
                }
                low = Math.max(low, 0);
            }
        }
        if (low != 0) {
            return false;
        }
        low = 0;
        high = 0;
        for (int i = n - 1; i >= 0; i--) {
            boolean free = locked.charAt(i) == '0';
            boolean close = s.charAt(i) == ')';
            if (free) {
                low = Math.max(0, low - 1);
                high++;
            } else if (close) {
                low++;
                high++;
            } else {
                low--;
                high--;
                if (high < 0) {
                    return false;
                }
                low = Math.max(low, 0);
            }
        }
        return low == 0;
    }
```

## Complexity

Two passes over the string and two counters, so the time is the length of the string and the space is constant.

## Where it goes wrong

- Running only the left to right pass, which accepts strings whose suffix cannot be closed.
- Letting the low end go below zero, which claims a balance that cannot exist.
- Forgetting the odd length check, which lets a single bracket through one pass.
- Treating a locked bracket as free, which accepts a string the locks forbid.

![Diagram: two passes, one range](../diagrams/pe-solution-2116.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Locked or free"]
 A --> B["Two passes"]
 B --> C["Lowest and highest balance"]
 C --> D["Must end at zero"]
```

</details>

