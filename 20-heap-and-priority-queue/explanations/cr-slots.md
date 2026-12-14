[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The reading without a heap

## Lay the characters out by count

If the characters are placed in order of how often they appear, the most frequent ones land in the even places and the next in the odd places. Two neighbours are then always one even place and one odd place, so they are different characters as long as no count is larger than the number of even places.

That reading needs no heap and no hold: it is a sort by count followed by one pass over the places. The condition it checks is the same one, that no character appears more often than the ceiling of half the length.

## The two passes

| Pass | Places | Which characters |
| --- | --- | --- |
| first | 0, 2, 4 and so on | the most frequent first |
| second | 1, 3, 5 and so on | the rest, in the same order |

When the even places run out, the pass wraps to the first odd place, which is what the code does by starting again at one.

## Where the two readings agree

On every lesson input both readings give the same text, and on a thousand characters over twenty-six letters both give a text with no two neighbours equal and the input's counts. The slot reading is the cheaper one when the whole string is in hand; the heap reading is the one that also works when the characters arrive one at a time.

![Diagram: even places then odd places](../diagrams/cr-slots.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Order the characters by count] --> B[Fill the even places first]
  B --> C[Then fill the odd places]
  C --> D[A count above half the ceiling cannot fit]
```

</details>

## Where to read next

- [Why the frequent character is held](cr-hold.md)
- [Heap, slots or a sort](../comparisons/cr-forms.md)
- [The ledger of this row](../worked-examples/cr-ledger.md)
