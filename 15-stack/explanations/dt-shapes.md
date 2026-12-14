[Stack](../README.md) | [Repository root](../../README.md)

# The three temperature shapes

## Why the shapes matter

The stack costs one push per day and at most one pop per day, and the shape of the temperatures decides when the pops fall and how tall the stack gets. Reading the shape is how the linear claim becomes something you can see on a short array.

## A rising run

Fifty, fifty five, sixty. Every day is warmer than the top, so every waiting day is popped and answered.

- Two pops over three days.
- The waits are one, one and zero, because the last day has nothing warmer after it.
- One day is left waiting at the end.
- The stack never holds more than one day.

## A falling run

Sixty, fifty five, fifty. Every day is cooler than the top, so nothing is popped.

- No pops at all.
- Every wait is zero, because nothing after any day is warmer.
- All three days are left waiting at the end.
- The stack grows to the length of the array, which is the worst case for space.

## A run of equal temperatures

Seventy, seventy, seventy. Each day equals the one before it, and an equal day is not warmer, so nothing is popped.

- No pops at all.
- Every wait is zero, which is the opposite of what the span row does with equal prices.
- All three days are left waiting.

![Diagram: Rising days pop all](../diagrams/dt-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rising days pop all"]
 A --> B["Falling days pop none"]
 B --> C["Equal days wait"]
```

</details>

