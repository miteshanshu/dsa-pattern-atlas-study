# Geometric expansion pays for occasional large copies

## Central idea

Keep spare capacity so every append does not copy the whole array. A full buffer doubles before the next item is stored.

## Why it works

Across m successful appends from capacity one, copied old sizes form 1+2+4+...<2m. Adding m writes still gives O(m) aggregate work. New-array zeroing follows another geometric sum of the same order.

## Recognition clues

Most appends are cheap but some allocate and copy, so a worst-case bound for one append is too pessimistic for the complete sequence.

## Preconditions

The proof starts from this empty vector and counts successful appends. Growth doubles while supported; the implementation rejects a doubling that would overflow int capacity. Allocation may also fail before that theoretical limit.

## Typical problem types

Append-only buffers, dynamic arrays and understanding the distinction between size and reserved capacity.

## Template implementation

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

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/AmortisedPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

Appending 10,11,12,13,14 gives capacities 1,2,4,4,8. Resize-copy totals are 0,1,3,3,7. The fifth append is expensive, but the five appends do not each copy five elements.

## Step-by-step dry run

When size equals capacity, allocate twice the old length and copy the current values. Then write the new element and increment size. A snapshot makes its own copy and is not hidden inside append.

## Pattern-specific diagram

![Diagram: dynamic array expansion](diagrams/dynamic-array-expansion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["size 1, capacity 1"] --> B["append: copy 1, capacity 2"]
 B --> C["append: copy 2, capacity 4"]
 C --> D["append without copy, size 4"]
 D --> E["append: copy 4, capacity 8"]
```

</details>

[Editable source](diagrams/dynamic-array-expansion.mmd).

## Complexity

One resizing append takes Theta(m) near size m, but amortised append cost is O(1). The vector retains O(m) storage. During a resize both old and new arrays may be live, still O(m). get is O(1); snapshot is Theta(m).

## Common variants

A fixed growth factor above one keeps geometric aggregate copies. Growing by one each time copies 1+2+...+(m-1), producing quadratic aggregate work.

## Common mistakes

Calling every append worst-case O(1), confusing reserved capacity with current size, or ignoring a fresh snapshot allocation when claiming constant workspace.

## Failure conditions

The amortised guarantee is not a per-operation latency guarantee. Failed allocations and unsupported capacity growth are explicit failures, not successful appends covered by the count.

## Alternative patterns

Preallocate when a reliable size is known. Use a linked or chunked structure when avoiding a large contiguous resize is more important than direct indexed storage.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/implement-queue-using-stacks.md).

## Related patterns

[Related reasoning guide](stack-sequence-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
