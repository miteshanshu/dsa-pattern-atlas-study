# The real half

## Why the loop cannot compare exactly

A real root is almost never exact. The square root of two has no last digit, so a walk that waits for the test to turn over waits forever, and a test written as an equality between doubles would be false at almost every step.

The real form therefore stops on the width of the range rather than on the value of the test. Each halving cuts the range in two, so after a fixed number of halvings the range is narrower than any precision asked for, and the low end is the answer to that precision.

## The walk

The test still decides the side, and the side still keeps the passing end. A middle whose power is at or below the number moves the low end up to it, and a middle whose power passes the number moves the high end down to it. The answer is the low end, which is the last candidate known to pass.

Two details are easy to get wrong. The middle is the average of the ends rather than the average rounded up, because a real walk has no neighbours to step between. And the high end starts at the larger of one and the number, so a number below one still has a range that contains its root.

## How many halvings

The width of the range starts as the high end, and each halving divides it by two. Sixty halvings leave a range narrower than one part in a quintillion of the start, which is far beyond any precision an answer here needs, and the cost is sixty tests of one power each.

The number of halvings is a parameter rather than a constant, which is what makes the method testable: the same input with more halvings gives an answer no further from the true root, and a test can assert that without depending on the machine.

## What changes against the integer form

Nothing in the walk changes. What changes is the stopping rule: the integer form stops when the two ends meet, and the real form stops after a fixed number of halvings. The integer form also has an exact answer to find, and the real form has a precision to reach, which is why one keeps a floor and the other keeps an approximation.

![Diagram: the real half](../diagrams/nr-real.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Range zero to the number] --> B[Halve the range]
    B --> C[Test the middle]
    C --> D{Power within the number?}
    D -->|yes| E[Keep the low end]
    D -->|no| F[Lower the high end]
    E --> G[Repeat for fixed halvings]
    F --> G
    G --> H[The low end to that precision]
```

</details>

## Where to read next

- [Nth root](../notes/13-nth-root.md)
- [The integer half](nr-integer.md)
- [Two forms of one walk](../comparisons/nr-forms.md)
- [Chapter 23](../README.md)
