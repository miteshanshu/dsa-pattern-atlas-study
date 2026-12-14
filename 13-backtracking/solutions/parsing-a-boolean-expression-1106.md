[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1106. Parsing A Boolean Expression

Hard. An expression is written with the operators and, or and not, the values true and false as single letters, and brackets that hold the operands of an operator. The question is the value of the expression.

## The solution

Read one value at a time. A letter is its own value. A not reads one inner value and answers its opposite. An and or an or reads the values inside its own brackets, separated by commas, until the closing bracket, and answers from them: an and is true only while every value is true, and an or is true as soon as one value is true.

The reader keeps one number besides its position, and that number is how deep inside the brackets it stands, which is the row's first counter read as a call stack rather than as a limit. The nesting is the recursion, so no array of counters is needed.

## What it costs

Every character is read once, so the work is linear in the length of the expression. The memory is the recursion, whose depth is the nesting of the brackets, which is the one place this problem strains: at the published limit of twenty thousand characters an expression of nested nots reaches a depth of about six thousand six hundred, which is at the edge of a default Java stack. The recursive reader is kept because it mirrors the row, and a reader that keeps its own stack of brackets is the safe form at the full size.

## How it relates to the row

This is the row's brackets read as the shape of a tree. The row places a bracket only when the counters allow it; this reads a bracket as the start of an operator's operands and answers each operator from its own values.

![Diagram: Parsing a boolean expression](../diagrams/balanced-solution-1106.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read one value"] --> B["A letter is its own value"]
 B --> C["Not reads one inner value"]
 C --> D["And and or read until the closing"]
 D --> E["Each operator decides from its values"]
```

</details>

## The accepted source

```java
class Solution {
    private String text;
    private int position;

    public boolean parseBoolExpr(String expression) {
        text = expression;
        position = 0;
        return read();
    }

    private boolean read() {
        char letter = text.charAt(position++);
        if (letter == 't') {
            return true;
        }
        if (letter == 'f') {
            return false;
        }
        if (letter == '!') {
            position++;
            boolean inner = read();
            position++;
            return !inner;
        }
        position++;
        boolean answer = letter == '&';
        while (true) {
            boolean inner = read();
            if (letter == '&') {
                answer = answer && inner;
            } else {
                answer = answer || inner;
            }
            char next = text.charAt(position++);
            if (next == ')') {
                return answer;
            }
        }
    }
}
```
