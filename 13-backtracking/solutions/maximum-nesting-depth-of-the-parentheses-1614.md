[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1614. Maximum Nesting Depth of the Parentheses

Easy. A valid bracket expression is given, with digits and the four arithmetic signs between the brackets. The depth of the expression is the largest number of brackets that are open at the same time. The question is that number.

## The solution

One pass with one counter. An opening bracket raises the counter, a closing bracket lowers it, and the answer is the largest value the counter ever held. Every other character is ignored, which is why the digits and the signs cost nothing.

The counter is the first of the row's two numbers, read alone. The row refuses an opening bracket when the counter has reached the number of pairs; here nothing is refused, because the expression is promised to be valid, and the counter is only watched.

## What it costs

One pass over the text, so the work is linear in its length and the memory is one counter and one maximum. The published limit is one hundred characters.

## How it relates to the row

This is the row's first counter read as a maximum instead of as a limit. The row asks what may be placed next; this asks how deep the placing ever went.

![Diagram: Maximum nesting depth](../diagrams/balanced-solution-1614.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One counter of open brackets"] --> B["Raise it on an opening"]
 B --> C["Lower it on a closing"]
 C --> D["Keep the highest value seen"]
```

</details>

## The accepted source

```java
class Solution {
    public int maxDepth(String s) {
        int open = 0;
        int deepest = 0;
        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            if (letter == '(') {
                open++;
                deepest = Math.max(deepest, open);
            } else if (letter == ')') {
                open--;
            }
        }
        return deepest;
    }
}
```
