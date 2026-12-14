# The window reading

## The idea

The first digit of the answer has to come from somewhere in the first k+1 positions, because skipping more than k digits would use up more removals than there are. So the first digit is the smallest digit in that window, and everything before it inside the window is removed.

Then the same argument repeats on what is left, with the removals that are still unused: the next digit is the smallest in the new window, and so on until the answer has the length the removals leave.

## Why it agrees with the stack

Both readings are choosing the same sequence. The stack reading makes the decision when a smaller digit arrives; the window reading makes it by looking ahead. The stack is cheaper because it never looks back over more than the digits it has kept, and the window reading is easier to prove because the window size is explicit.

## Where the window reading is worth having

It is the version to reach for when the question adds a constraint on how far ahead the choice may look, because the window is a parameter rather than an accident of the stack. It is also the version that makes the bound on removals visible: a window of k+1 positions is exactly the freedom the k removals buy.

## The cost

The window reading scans each position at most twice, so it is still linear in practice for the sizes this row uses, but it can revisit positions and is slower than the stack by a constant factor.

![Diagram: the window reading](../diagrams/rkd-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The first digit lies in the first k plus one positions] --> B[Take the smallest of them]
    B --> C[Remove what came before it]
    C --> D[Repeat with the removals left]
    D --> E[Until the length is reached]
```

</details>
