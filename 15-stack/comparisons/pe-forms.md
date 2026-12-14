[Stack](../README.md) | [Repository root](../../README.md)

# Two ways to evaluate, and the one that needs the right end

## The stack pass

One walk from the right end, one stack of numbers. Every token is read once and the work is the length of the string. It needs no recursion, so the depth of the expression costs heap space instead of call frames.

## The recursive descent

One walk from the left end: the first token is the operator, the next complete subtree is the left side, and the one after it is the right side. It reads the string once but uses the call stack for the shape of the expression, so a deep chain can exhaust it.

## The span reference

A third way, used here only as a check: count the size of the subtree that starts at each position, split the string at those boundaries, and evaluate each side on its own. It shares no code with either route, which is what makes it a fair witness when they disagree.

## Choosing between them

- Take the stack pass when the input arrives as a string and the expression may be deep.
- Take the descent when the code also has to build or inspect the tree of the expression.
- Take neither when the input is infix: that form needs an operator stack first, which the two rows before this one covered.

![Diagram: two routes to one value](../diagrams/pe-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One pass from the right"]
 A --> B["A descent from the left"]
 B --> C["Both give one value"]
```

</details>

