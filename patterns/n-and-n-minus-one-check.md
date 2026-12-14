[Patterns](../README.md) | [Repository root](../README.md)

# n & (n-1) Check

## Central idea and why it works

One less than a value turns its lowest set bit into a zero and every bit below it into ones. The and of the value with one less than itself therefore keeps every bit above the lowest set bit and clears the lowest set bit. Two facts follow, and both are used constantly: the step removes exactly one one, so repeating it counts the ones; and a power of two is the value that a single step empties, so the same step is the check.

The rules:

- Write the step as the value and-ed with one less than itself.
- Guard the check with a positive value, because zero passes the and test.
- Repeat the step to count ones, and stop when the value is empty.
- Use the value without its lowest one as an index when filling a table.

## Complexity and when to choose it

One step per set bit, so a power costs one step and a sparse value is cheap. The check itself is one subtraction and one and, which is constant time. Choose it over a shift loop whenever the question is about ones rather than bits.

## Template implementation

The row's engine: the clearing loop, which removes one one per step.

```java
    /** And-ing with one less clears the lowest set bit, so one step is all a power takes. */
    public static PowStats byClearing(int n) {
        require(n);
        int steps = 0;
        int value = n;
        while (value != 0) {
            value = value & (value - 1);
            steps++;
        }
        return new PowStats(steps, steps, steps == 1);
    }
```

## Where it goes wrong

- Testing the and without the positive guard, which calls zero a power.
- Writing the subtraction as a negation, which is a different number.
- Clearing the highest set bit, which changes what is counted.
- Reading a shift loop's steps as the number of ones, when its steps are the width.

![Diagram: one step clears one one](diagrams/n-and-n-minus-one-check.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Value n] --> B[n minus one]
  B --> C[And the two]
  C --> D[Lowest set bit cleared]
  D --> E[Repeat until zero]
  E --> F[Zero means one one]
  F --> G[Power of two]
```

</details>
