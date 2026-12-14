# Two marks and a running total

## The rule

Each update writes two cells: plus its delta where the range starts, and minus the same delta one past where it ends. A running total over the marks is then the value at every position.

```java
    /** The values after every inclusive update {@code [left, right, delta]}. */
    public static long[] applyUpdates(int n, int[][] updates) {
        long[] marks = new long[n + 1];
        for (int[] update : updates) {
            marks[update[0]] += update[2];
            marks[update[1] + 1] -= update[2];
        }
        long[] values = new long[n];
        long running = 0;
        for (int i = 0; i < n; i++) {
            running += marks[i];
            values[i] = running;
        }
        return values;
    }
```

## Why the two marks are enough

Between its two marks an update is in force, so its delta sits in the running total; before the first mark and after the second it contributes nothing, because the two writes cancel. No cell inside the range is ever touched, which is why the cost does not grow with the range.

## Why the end mark sits one past the end

The range is inclusive, so the update is still in force on its right end and stops only on the next position. Writing the end mark on the right end itself would end the update one cell early, which is the mistake that shows up as a value one short at the end of every range.

## Why the marks are wider than the array

An update that reaches the last position writes its end mark one cell past it, so the marks array needs one more cell than the values. Without it that update either overflows or silently loses its end.

## Why long, not int

The running total is a sum of many deltas, so it can leave the range of an int even when every delta and every value would fit. Keeping the marks and the totals in long removes that ceiling.

## Where to read next

- [The readings the marks give](../explanations/rng-readings.md)
- [Range update with a final prefix](../../patterns/range-update-final-prefix.md)
- [The ledger](../worked-examples/rng-ledger.md)

![Diagram: two marks and a running total](../diagrams/rng-marks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Two cells per update] --> B[Start cell plus delta]
    B[Start cell plus delta] --> C[Cell after the end minus delta]
    C[Cell after the end minus delta] --> D[The running total is the value]
```

</details>
