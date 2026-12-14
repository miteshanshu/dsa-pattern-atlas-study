[Patterns](../README.md) | [Repository root](../README.md)

# Brian Kernighan's Algorithm

## Central idea and why it works

One less than a value turns its lowest set bit into a zero and every bit below it into ones. The and of the value with one less than itself therefore keeps every bit above the lowest set bit and clears the lowest set bit, so each step removes exactly one one. Counting the steps until the value is empty counts the ones, and the cost is the number of ones rather than the width.

The rules:

- Write the step as the value and-ed with one less than itself, not as a subtraction.
- Count one per step, because each step removes exactly one one.
- Stop when the value is empty, which is when there is no one left.
- Refuse a negative value, whose high bits would be counted as ones.

## Complexity and when to choose it

One step per set bit, so a sparse value is cheap: a single high bit costs one step where a shift loop costs the width. A value of all ones costs as many steps as the width, so the saving is exactly the number of zeros the value has.

## Template implementation

The row's engine: the clearing loop, which removes one one per step.

```java
        while (held != 0) {
            held = held & (held - 1);
            count++;
            stats.recordStep();
        }
        stats.recordOnes(count);
        return count;
    }
```

## Where it goes wrong

- Writing the subtraction as a negation, which is a different number.
- Clearing the highest set bit, which changes what is counted.
- Looping while the value is not zero without clearing anything, which never ends.
- Reporting the steps as the width when they are the number of ones.

![Diagram: clear the lowest one until empty](diagrams/brian-kernighan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value with ones"]
 A --> B["Clear the lowest one"]
 B --> C["The value loses one bit"]
 C --> D["Count until empty"]
```

</details>
