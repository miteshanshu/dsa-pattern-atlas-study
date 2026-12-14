[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The sorted array beside them

## One array in order answers the same question

A single array kept in sorted order also gives the median: it is the middle place when the count is odd and the mean of the two middle places when it is even. The difference is where the work goes. An add has to find the value's place and shift every larger value one place right, and a median is a read with nothing to do.

## Where the work goes

| Reading | An add | A median |
| --- | --- | --- |
| sorted array | a search and the shifts | a read |
| two heaps | a constant number of heap steps | a read of one or two fronts |

The shifts are what decide it. A value that arrives at the front of the order shifts every value already stored, so a thousand random adds shifted 247703 places, while the heaps made 2002 pushes and 1002 moves for the same stream.

## The case where the array wins

On values that arrive already in ascending order the array shifts nothing at all, because each value belongs at the end. The lesson run of 1 to 5 costs the array no shift and the heaps eleven pushes. That is the honest exception: an array is the cheaper structure when the order of arrival is already known to be friendly, and it is the dearer one as soon as the arrival order is arbitrary.

![Diagram: the array pays on the add and not on the read](../diagrams/ms-sorted-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep one array in order] --> B[An add finds its place and shifts the larger values]
  B --> C[A thousand adds shift 247703 places]
  C --> D[A median is a read of the middle]
  D --> E[So the add is dear and the read is free]
```

</details>

## Where to read next

- [Why two heaps face each other](ms-two-heaps.md)
- [Two heaps, a sorted array or a tree](../comparisons/ms-forms.md)
- [The ledger of this row](../worked-examples/ms-ledger.md)
