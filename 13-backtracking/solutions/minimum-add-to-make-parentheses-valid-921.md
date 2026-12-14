[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 921. Minimum Add to Make Parentheses Valid

Medium. A text of opening and closing brackets is given. A move adds one bracket anywhere, and the question is the fewest moves that make every prefix close no more than it opens and leave the whole text balanced.

## The solution

One pass with one counter. An opening bracket raises it. A closing bracket with something open lowers it, and a closing bracket with nothing open is one of the brackets that has to be added. Whatever is still open at the end is the other part of the answer, so the answer is the two counts added together.

The counter is the row's first number, and the count of stuck closings is the row's second number read the other way round. The row refuses a closing bracket that has nothing to close; here the refusal is not an option, so the bracket is counted as work to do instead.

## What it costs

One pass over the text, so the work is linear in its length and the memory is two counters. The published limit is one thousand characters.

## How it relates to the row

This is the row's counters read as a repair cost. The row never builds a text it would have to fix; this measures how far a given text is from being fixed.

![Diagram: Minimum add to make valid](../diagrams/balanced-solution-921.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One counter of open brackets"] --> B["A closing with none open must be added"]
 B --> C["A bracket left open must be added"]
 C --> D["Add the two counts"]
```

</details>

## The accepted source

```java
class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;
        int missing = 0;
        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            if (letter == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                missing++;
            }
        }
        return missing + open;
    }
}
```
