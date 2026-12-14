# Amortised Complexity

## Central idea

Amortised analysis bounds the cost of a whole operation sequence. Some individual operations can be expensive while the average cost per operation over every allowed sequence stays small.

## Why this concept exists

A dynamic array occasionally copies many items, and a two-stack queue occasionally transfers many items. Describing every operation by its single worst case hides how rarely those large costs can occur.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Dynamic Array Expansion

Start with capacity one and double only when full. Across m successful appends, old arrays copied at resizes have lengths 1,2,4,... below 2m in total. Adding m final writes yields O(m) aggregate work. Initialising newly allocated arrays also has a geometric total, so including that does not change the order.

For the model counting only copied elements plus the final append write, a potential Phi=2*size-capacity+1 starts at zero and is nonnegative on reachable states. A non-resizing append increases it by two. A resizing append from size k has actual cost k+1 and potential change 2-k, giving amortised cost three. Potential is allowed to decrease; its lower-bound condition and telescoping sum are what matter.

### Stack Operations

A two-stack queue transfers incoming items to outgoing only when outgoing is empty. Each inserted item crosses at most once. Its incoming push, transfer pop/push and final outgoing pop can be charged to that item across the sequence.

ArrayDeque stack operations are themselves amortised O(1), not necessarily worst-case constant on every resize. Combining their aggregate expansion cost with the queue transfer count still gives O(m) total work for m queue operations from empty state. This is not a random-input average.

## Visual explanation

![Diagram: 13 amortised complexity](../diagrams/13-amortised-complexity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["m appends from empty vector"] --> B["resize copies: 1,2,4,..."]
 B --> C["geometric total below 2m"]
 C --> D["plus m writes: linear sequence<br/>work"]
 D --> E["one resize may still be linear"]
```

</details>

[Editable source](../diagrams/13-amortised-complexity.mmd).

## Brute-force and improved approaches

Growing capacity by one on every full append repeatedly copies almost the whole prefix and gives quadratic aggregate work. Geometric capacity leaves spare storage in exchange for linear aggregate copies. For a queue, transferring on every peek would likewise repeat avoidable work.

## Step-by-step working

Append 10,11,12,13,14. Capacities become 1,2,4,4,8 and tracked resize copies become 0,1,3,3,7. The fifth append copies four old values, but earlier appends have not each paid that cost.

## Java implementation

```java
  public static final class IntVector {
    private int[] values = new int[1];
    private int size;
    private long copiedElements;

    public void append(int value) {
      if (size == values.length) {
        if (values.length > Integer.MAX_VALUE / 2)
          throw new IllegalStateException("doubling would overflow capacity");
        values = Arrays.copyOf(values, values.length * 2);
        copiedElements += size;
      }
      values[size++] = value;
    }

    public int get(int index) {
      if (index < 0 || index >= size) throw new IndexOutOfBoundsException(index);
      return values[index];
    }

    public int size() {
      return size;
    }

    public int capacity() {
      return values.length;
    }

    public long copiedElements() {
      return copiedElements;
    }

    public int[] snapshot() {
      return Arrays.copyOf(values, size);
    }
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/AmortisedPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| size after append | capacity | total copied elements |
|---|---|---|
| 1 | 1 | 0 |
| 2 | 2 | 1 |
| 3 | 4 | 3 |
| 4 | 4 | 3 |
| 5 | 8 | 7 |

## Complexity analysis

A single resizing append may take Theta(m), but append is O(1) amortised and the vector retains O(m) space. snapshot takes Theta(m) and returns a copy; it is not included in append. A queue transfer may be linear in pending items, with amortised O(1) queue operations and O(q_peak) retained capacity.

## Problem-solving patterns

### Dynamic Array Expansion

Dynamic Array Expansion uses geometric capacity to bound repeated copy work over the entire sequence. [Detailed guide](../../patterns/dynamic-array-expansion.md).

### Stack Operations

Stack Operations use lifecycle charging: an item cannot cross the incoming/outgoing boundary twice without violating the design. [Detailed guide](../../patterns/stack-sequence-analysis.md).

## Edge cases

The vector starts empty with capacity one. Index checks use logical size, not spare capacity. Unsupported capacity doubling throws before integer overflow; real allocation can fail earlier. Empty queue peek/remove throw explicitly.

## Common mistakes

Do not promise strict latency from an amortised bound. Do not require potential to increase monotonically. Do not confuse the instrumented resize-copy count with all JVM operations or hidden snapshot calls.

## Practice problems

### Easy

- [Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/). Use the [increasing hints and original solution](../../problem-sets/implement-queue-using-stacks.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

State the allowed initial state and sequence. Show why expensive work cannot repeat too often. Keep per-operation worst case separate from aggregate cost.

## Interview questions

Why does growth by one give quadratic copies? Can potential decrease? Why do repeated peeks avoid repeated queue transfers?

## Related concepts

[Recursive Complexity](12-recursive-complexity.md) | [Space Complexity](14-space-complexity.md)

[Topic index](../README.md) | [Repository root](../../README.md)
