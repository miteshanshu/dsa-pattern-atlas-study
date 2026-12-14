[Stack](../README.md) | [Repository root](../../README.md)

# 1598 Crawler Log Folder

## What the problem asks

A list of folder operations, each one either a child folder, a stay, or a step to the parent, and the answer is the depth the log ends at. The official statement is at https://leetcode.com/problems/crawler-log-folder/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The answer is a count of how many folders are open, not a list of their names, so the state is one integer.

</details>

<details>
<summary>Hint two</summary>

A child folder adds one, a stay changes nothing, and a step to the parent takes one away, but only if something is open.

</details>

<details>
<summary>Hint three</summary>

So one pass with a depth that never goes below zero is the whole solution, and the stack the problem suggests is the depth written as a list.

</details>

## The solution

One pass, one counter, clamped at zero.

```java
    public static int minOperations(String[] logs) {
        int depth = 0;
        for (String log : logs) {
            if (log.equals("../")) {
                if (depth > 0) {
                    depth--;
                }
            } else if (!log.equals("./")) {
                depth++;
            }
        }
        return depth;
    }
```

The clamp is the part that matters: a step to the parent at the root leaves the depth at zero rather than making it negative.

## Complexity

One pass over the operations with constant work each, so the time is the number of operations and the space is one integer.

## Where it goes wrong

- Letting the depth go negative at the root, which reports a folder that does not exist.
- Counting a stay as a step, which overcounts every log that uses one.
- Comparing the operation with the child form instead of the two special forms, which breaks on a folder named like a command.
- Keeping the folder names in a list and returning the list's length without handling the parent step, which never shrinks.
- Treating an empty log as a special case, which the loop already handles.

![Diagram: Move the depth](../diagrams/ac-solution-1598.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the log"]
 A --> B["Move the depth"]
 B --> C["Clamp at the root"]
```

</details>

