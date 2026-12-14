# Accumulator Passing

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

A call is given a position and the answer so far. It folds what it reads at that position into the answer and calls for the next position, and at the end the answer so far is the answer. The answer is built on the way down, and not on the way back, so nothing is left to do after the call. Correctness follows by induction on the number of items that are left: a call returns the answer so far combined with all that is left, so the first call, started with the identity of the step, returns the whole answer.

## Recognition clues, uses and preconditions

Choose this when the answer is a fold of a sequence from the start to the end, such as a sum, a product, a number read from digits, or a count. Clues are words such as running total, so far, carry and build up. The preconditions are that the step takes the answer so far and one item and gives a new answer, that the order is clear, and that the first value is the identity of the step. When the answer needs the answers of two calls, as in a tree with two children, the accumulator can still go down, but the call is not a tail call. Java does not remove the frames of a tail call, so a large input needs a loop or a larger stack.

## Implementation contract

The template folds an array of ints from the first item to the last, starting from a given value and using a step that takes the answer so far and one item. An empty array gives the start value. It throws `IllegalArgumentException` for a missing array or step. The recursive form `reduce` uses one frame for each item plus one. The loop form `reduceLoop` is the same function with the arguments turned into assignments, and does not depend on the size of the stack.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.function.LongBinaryOperator;

/** Template: accumulator passing. A call is given a position and the answer so far. It folds the item at that position into the answer and makes the last call for the next position. At the end the answer so far is the answer. The loop form is the same function with the arguments turned into assignments. */
public final class AccumulatorPassingTemplate {
    private AccumulatorPassingTemplate() { }

    /** Folds the items from the first to the last, starting from the given value. An empty array gives the start value. */
    public static long reduce(int[] items, long start, LongBinaryOperator step) {
        if (items == null || step == null) throw new IllegalArgumentException("items and step are required");
        return go(items, 0, start, step);
    }

    private static long go(int[] items, int i, long acc, LongBinaryOperator step) {
        if (i == items.length) return acc;
        return go(items, i + 1, step.applyAsLong(acc, items[i]), step);
    }

    /** The same fold as a loop, which does not depend on the size of the stack. */
    public static long reduceLoop(int[] items, long start, LongBinaryOperator step) {
        if (items == null || step == null) throw new IllegalArgumentException("items and step are required");
        int i = 0;
        long acc = start;
        while (true) {
            if (i == items.length) return acc;
            acc = step.applyAsLong(acc, items[i]);
            i = i + 1;
        }
    }
}
```

## Cost and limits

The fold does one step for each item, so the time is `O(n)` for `n` items, plus the cost of each step. The recursive form needs space `O(n)` for the frames, and the loop form needs `O(1)`. Because the step is applied from the start to the end, an operation that depends on the order, such as subtraction, must be written with the answer so far as its first operand. The accumulator is shared by every call, so a list or a map as accumulator must be changed with care.

![Diagram: the pattern](../12-recursion/diagrams/accumulator-passing-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call has a position and acc"] --> B
 B["Fold the item into acc"] --> C
 C["Call for the next position"] --> D
 D["End: return acc"] --> E
 E["Loop form: no stack"]
```

</details>

## Where it is used

The lesson [Tail Recursion](../12-recursion/notes/17-tail-recursion.md) walks the proof, the contract and the mistakes. Problems 1290, 129 and 726 of the practice set use the value of the bits so far, the number that the digits above a node make, and a map of atom counts.
