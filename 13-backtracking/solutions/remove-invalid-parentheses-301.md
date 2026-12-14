# 301 Remove Invalid Parentheses

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Given a text of lower case letters and brackets, delete the fewest brackets that leave a valid text, and return every distinct valid text that can be reached with that many deletions. The text holds at most 25 characters and at most 20 brackets.

![Diagram: Repairing the brackets](../diagrams/combination-sum-iii-solution-301.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the removals"] --> B
 B["Keep or delete"] --> C
 C["Budget runs out"] --> D
 D["Balance must end at zero"] --> E
 E["Collect distinct texts"]
```

</details>

## Approach

One pass counts the brackets that have to go: every closing bracket that arrives with nothing open is one, and every opening bracket still open at the end is another. That count is the budget of deletions, and it is the smallest possible, because a bracket that cannot be matched has to go.

The search then walks the text once. At an opening bracket it may delete it while the opening budget lasts, or keep it and raise the balance. At a closing bracket it may delete it while the closing budget lasts, or keep it only when the balance is positive, because a closing bracket with nothing open can never be valid. A letter is always kept. A branch that reaches the end with a balance of zero is an answer, and the answers are collected in a set, because two different deletions can leave the same text.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/** Exact judge adapter for LeetCode 301. */
class Solution {
    public List<String> removeInvalidParentheses(String s) {
        int openLeft = 0;
        int closeLeft = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                openLeft++;
            } else if (c == ')') {
                if (openLeft > 0) {
                    openLeft--;
                } else {
                    closeLeft++;
                }
            }
        }
        TreeSet<String> out = new TreeSet<>();
        walk(s, 0, openLeft, closeLeft, 0, new StringBuilder(), out);
        return new ArrayList<>(out);
    }

    private void walk(String s, int index, int openLeft, int closeLeft, int balance, StringBuilder current, TreeSet<String> out) {
        if (index == s.length()) {
            if (balance == 0) {
                out.add(current.toString());
            }
            return;
        }
        char c = s.charAt(index);
        if (c == '(') {
            if (openLeft > 0) {
                walk(s, index + 1, openLeft - 1, closeLeft, balance, current, out);
            }
            current.append(c);
            walk(s, index + 1, openLeft, closeLeft, balance + 1, current, out);
            current.setLength(current.length() - 1);
        } else if (c == ')') {
            if (closeLeft > 0) {
                walk(s, index + 1, openLeft, closeLeft - 1, balance, current, out);
            }
            if (balance > 0) {
                current.append(c);
                walk(s, index + 1, openLeft, closeLeft, balance - 1, current, out);
                current.setLength(current.length() - 1);
            }
        } else {
            current.append(c);
            walk(s, index + 1, openLeft, closeLeft, balance, current, out);
            current.setLength(current.length() - 1);
        }
    }
}
```

## Cost

The search visits at most two branches per bracket, so the work is bounded by two to the number of brackets, which is at most two to the 20. The budget of deletions cuts that down a great deal, because a branch is entered only while its budget lasts, and the running balance cuts it again.

## What the tests check

The three official examples, the rejected inputs, 150 random short texts against a search over every set of removals, and one full size text with twenty brackets in twenty five characters. That last case is checked for validity, for the length after the fewest deletions, and for the count the search reports, and not against the oracle, because the oracle is exponential.
