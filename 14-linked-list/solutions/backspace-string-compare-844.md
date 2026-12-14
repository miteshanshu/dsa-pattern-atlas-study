[Linked List](../README.md) | [Repository root](../../README.md)

# 844 Backspace String Compare

## What the problem asks

Two strings are typed into empty text editors where a hash means backspace. Return whether the two finished texts are equal. The follow-up asks for linear time and constant space. The official statement is at https://leetcode.com/problems/backspace-string-compare/ and the method name backspaceCompare is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Building both strings is the easy answer and it costs linear space. The follow-up asks for constant space, so the characters must be compared where they are.

</details>

<details>
<summary>Hint two</summary>

Read from the end. A backspace deletes the character before it, so scanning backwards lets a pointer skip the characters it has already deleted.

</details>

<details>
<summary>Hint three</summary>

Keep a count of backspaces seen while scanning backwards. A character is real only when that count is zero; otherwise it is skipped and the count drops by one.

</details>

## The approach

One pointer per string, both starting on the last character. Each pointer first skips its own backspaces, which puts it on the last character that survives. The two surviving characters are compared, and the walk continues until one string runs out; both running out together means equal.

![Diagram: Comparing from the end](../diagrams/fi-solution-844.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pointers at both last characters"]
 A --> B["Skip backspaces backwards"]
 B --> C["Compare the two characters"]
 C --> D["Both empty means equal"]
```

</details>

## The code

```java
class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;
        while (true) {
            i = next(s, i);
            j = next(t, j);
            if (i < 0 || j < 0) {
                return i < 0 && j < 0;
            }
            if (s.charAt(i) != t.charAt(j)) {
                return false;
            }
            i--;
            j--;
        }
    }

    private int next(String text, int at) {
        int skips = 0;
        while (at >= 0) {
            if (text.charAt(at) == '#') {
                skips++;
            } else if (skips > 0) {
                skips--;
            } else {
                return at;
            }
            at--;
        }
        return -1;
    }
}
```

## Cost

Each pointer visits each character of its own string once, so the time is linear in the total length and the extra space is constant, which meets the follow-up.

## What the tests check

All three official examples, a backspace on an empty text, a string of only backspaces, and two hundred random pairs against a reference that builds both strings with a stack.

## Where it fits the row

The two effective lengths differ, and the difference is discovered while walking rather than counted first, which is the switching idea applied to characters. The comparison of two positions that do not line up is the same move the row makes when it advances the longer chain.
